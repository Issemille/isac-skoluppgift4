package se.lu.ics.data;

import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import se.lu.ics.controllers.MainViewController;
import se.lu.ics.models.Consultant;
import se.lu.ics.models.Milestone;
import se.lu.ics.models.Project;
import se.lu.ics.models.Work;

public class DaoProject {

    private ConnectionHandler connectionHandler;
    DaoConsultant daoConsultant;

    public DaoProject() throws IOException {
        daoConsultant = new DaoConsultant();
        connectionHandler = new ConnectionHandler();
    }

    public void registerProject(Project project) {
        try (Connection conn = connectionHandler.getConnection()) {
            String query = "INSERT INTO Project (ProjectId, ProjectName, ProjectBudget, StartDate, ExpDuration) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement statement = conn.prepareStatement(query);

            statement.setInt(1, project.getProjectId());
            statement.setString(2, project.getProjectName());
            statement.setInt(3, project.getProjectBudget());
            statement.setDate(4, (Date) project.getStartDate());
            statement.setInt(5, project.getExpDuration());

            statement.executeUpdate();
        }
        
        catch (SQLException e) {
            throw new DaoException("Failed to register project", e);
        }
    }

    public void removeProject(Project project) {
        try (Connection conn = connectionHandler.getConnection()) {
            String query = "DELETE FROM Project WHERE ProjectId = ?";
            PreparedStatement statement = conn.prepareStatement(query);
            statement.setInt(1, project.getProjectId());
            statement.executeUpdate();
        } 
        
        catch (SQLException e) {
            throw new DaoException("Failed to remove project " + project.getProjectId(), e);
        }
    }

    public void updateProject(Project project) {
        String query = "UPDATE Project SET ProjectName = ?, ProjectBudget = ?, StartDate = ?, ExpDuration = ? WHERE ProjectId = ?";
        try (Connection connection = connectionHandler.getConnection();
                PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, project.getProjectName());
            statement.setInt(2, project.getProjectBudget());
            statement.setDate(3, project.getStartDate());
            statement.setInt(4, project.getExpDuration());
            statement.setInt(5, project.getProjectId());


            // Execute the update operation
            statement.executeUpdate();
        } 
        
        catch (SQLException e) {
            // Throw a DaoException for any SQL errors
            throw new DaoException("Failed to update project " + project.getProjectId(), e);
        }
    }

    public Project findProjectById(int id) {
        String query = "SELECT * FROM Project WHERE ProjectID = " + id;

        Project temp = null;

        try (Connection connection = connectionHandler.getConnection();
        PreparedStatement statement = connection.prepareStatement(query);
        ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                temp = mapToProject(resultSet);
            }
        }

        catch (SQLException e) {
            throw new DaoException("Failed to find project by id " + id, e);
        }

        return temp;

    }

    public ObservableList<Project> getAllProjects() {
        ObservableList<Project> temp = FXCollections.observableArrayList();
        String query = "SELECT * FROM Project";

        try (Connection connection = connectionHandler.getConnection();
        PreparedStatement statement = connection.prepareStatement(query);
        ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                temp.add(mapToProject(resultSet));
                
            }
        }

        catch (SQLException e) {
            throw new DaoException("Failed to retrive projects from database", e);
        }

        return temp;
    }


    public ObservableList<Milestone> getMilestones(Project project) {
        ObservableList<Milestone> temp = FXCollections.observableArrayList();
        String query = "SELECT m.MilestoneId, m.MilestoneName, m.MilestoneDescription, m.MilestoneDate FROM Project p JOIN Milestone m ON p.ProjectNo = m.ProjectNo WHERE p.ProjectId = '2001' ORDER BY m.MilestoneDate DESC";

        try (Connection connection = connectionHandler.getConnection();
        PreparedStatement statement = connection.prepareStatement(query);
        ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                temp.add(mapToMilestone(resultSet));
                
            }
        }

        catch (SQLException e) {
            throw new DaoException("Failed to retrive milestones from database", e);
        }

        return temp;
    }


    public int getNumberOfMilestones() {
        int a = 0;
        String query = "SELECT COUNT(*) AS MilestoneCount " + 
                "FROM Milestone " + 
                "WHERE ProjectNo = ?;";

        try (Connection connection = connectionHandler.getConnection();
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {
            resultSet.next();
            a = resultSet.getInt("MilestoneCount");
        } 
        
        catch (SQLException e) {
            throw new DaoException("Failed to get number of milestones database", e);
        }

        return a;
    }


    /**
     * @param milestone
     **/
    public void addMilestone(Project project, Milestone milestone) {
        String query = "INSERT INTO Milestone (MilestoneName, MilestoneDate, MilestoneDescription, ProjectNo, MilestoneId) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = connectionHandler.getConnection()) {
            PreparedStatement statement = conn.prepareStatement(query);

            statement.setString(1, milestone.getMilestoneName());
            statement.setDate(2, milestone.getMilestoneDate());
            statement.setString(3, milestone.getMilestoneDescription());
            /*
             *  I nuläget får en milestone sitt ProjectNo genom en metod som hittar ProjektNo baserat på projektet.
             */
            statement.setInt(4, getProjectNumber(project));
            statement.setInt(5, milestone.getMilestoneId());

            statement.executeUpdate();
        }
        
        catch (SQLException e) {
            throw new DaoException("Failed to add milestone", e);
        }
    }

    public void removeMilestone(Milestone milestone) {
        String query = "DELETE FROM Milestone WHERE MilestoneId = ?";
        try (Connection conn = connectionHandler.getConnection()) {
            PreparedStatement statement = conn.prepareStatement(query);
            statement.setInt(1, milestone.getMilestoneId());
            statement.executeUpdate();
        } 
        
        catch (SQLException e) {
            throw new DaoException("Failed to remove milestone " + milestone.getMilestoneId(), e);
        }
    }


    public void addConsultant(Project project, Consultant consultant) {
        /*
         * Lägger till en konsult i work. 
         */
        String query = "INSERT INTO Work (EmployeeNo, ProjectNo, HoursWorked) VALUES (?, ?, ?)";

        try (Connection conn = connectionHandler.getConnection()) {
            PreparedStatement statement = conn.prepareStatement(query);

            statement.setInt(1, getConsultantNumber(consultant));
            statement.setInt(2, getProjectNumber(project));
            statement.setInt(3, 0);

            statement.executeUpdate();
        }
        
        catch (SQLException e) {
            throw new DaoException("Failed to add consultant to project " + project.getProjectId(), e);
        }


    }



    public ObservableList<Project> getProjectsInvolvingAllConsultants() {
        String query = "WITH TotalConsultants AS ( SELECT COUNT(DISTINCT EmployeeNo) AS TotalConsultantCount FROM Work ), " +
         "ProjectsWithAllConsultants AS ( SELECT ProjectNo FROM Work GROUP BY ProjectNo HAVING COUNT(DISTINCT EmployeeNo) = " +
         "(SELECT TotalConsultantCount FROM TotalConsultants) ) SELECT ProjectNo FROM ProjectsWithAllConsultants ORDER BY ProjectNo;";

        ObservableList<Project> temp = FXCollections.observableArrayList();
        try (Connection connection = connectionHandler.getConnection();
         PreparedStatement statement = connection.prepareStatement(query);

         ResultSet resultSet = statement.executeQuery()) {
            resultSet.next();
            /*
             *  Detta måste vi fan testa asså ingen garanti att detta funkar what so ever 
             */
            temp.add(getProjectByProjectNumber(resultSet.getInt("ProjectNo")));
        
        } 
    
        catch (SQLException e) {
        }

        return temp;
    }

    
    public void updateWorkedHours(Work work) throws Exception {
        String query = "UPDATE Work SET HoursWorked = ? WHERE EmployeeNo = ? AND ProjectNo = ?";
    
        try (Connection conn = connectionHandler.getConnection();
             PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setInt(1, work.getHoursWorked()); // Sätter antal arbetade timmar
            statement.setInt(2, work.getConsultant().getEmployeeId()); // Hämta EmployeeId från Consultant
            statement.setInt(3, work.getProject().getProjectId()); // Hämta ProjectId från Project
            statement.executeUpdate(); // Utför uppdateringen
        } 
        
        catch (SQLException e) {
            throw new DaoException("Failed to update hours worked ", e);
        }
    }


    /**
     *  Få ProjectNo genom ett projekt.
     **/
    public int getProjectNumber(Project project)  {
        int a = 0;
        String query = "SELECT Project.ProjectNo FROM Project WHERE Project.ProjectId = ?";

        try (Connection conn = connectionHandler.getConnection();
             PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setInt(1, project.getProjectId());

            ResultSet resultSet = statement.executeQuery(); {
                resultSet.next();
                a = resultSet.getInt("ProjectNo");
            }
        }

        catch (SQLException e) {
            throw new DaoException("Failed to retrive projectNo for project " + project.getProjectId(), e);
        }

        return a;

    }

    /**
     *  Få EmployeeNo genom en konsult.
     * @param consultant
     * @return
     **/
    public int getConsultantNumber(Consultant consultant) {
        int a = 0;
        String query = "SELECT Consultant.EmployeeNo FROM Consultant WHERE Consultant.EmployeeId = ?";

        try (Connection conn = connectionHandler.getConnection();
             PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setInt(1, consultant.getEmployeeId());

            ResultSet resultSet = statement.executeQuery(); {
                resultSet.next();
                a = resultSet.getInt("EmployeeNo");
            }
        }

        catch (SQLException e) {
            throw new DaoException("Failed to retrive consultantNo for consultant " + consultant.getEmployeeId(), e);
        }

        return a;

    }

    public Project getProjectByProjectNumber(int number) {
        String query = "SELECT * FROM Project WHERE ProjectNo = ?";
        Project temp = null;
        try (Connection conn = connectionHandler.getConnection();
             PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setInt(1, number);

            ResultSet resultSet = statement.executeQuery(); {
                resultSet.next();
                temp = mapToProject(resultSet);
            }
        }

        catch (SQLException e) {
            throw new DaoException("Failed to get project from projectNo " + number, e);
        }

        return temp;

    }

    public int getLatestProjectId() {
        String query = "SELECT MAX(ProjectId) AS LatestId FROM Project";
        int c = 0;
        try (Connection connection = connectionHandler.getConnection();
        PreparedStatement statement = connection.prepareStatement(query);
        ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                c = resultSet.getInt("LatestId");
                
            }
        }

        catch (SQLException e) {
            throw new DaoException("Failed to retrive latest projectId from database", e);
        }
        
        return c;
    }
    
    /*
     *  Får alla konsulter som jobbar på ett visst projekt.
     */
    public ObservableList<Consultant> getConsultantsWorkingOnProject(Project project) {
        String query = "SELECT c.EmployeeId FROM Consultant c JOIN [Work] w ON c.EmployeeNo = w.EmployeeNo JOIN Project p ON w.ProjectNo = p.ProjectNo WHERE p.ProjectId = ?";
        ObservableList<Consultant> temp = FXCollections.observableArrayList();
        try (Connection conn = connectionHandler.getConnection();
             PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setInt(1, project.getProjectId());

            ResultSet resultSet = statement.executeQuery(); {
                while (resultSet.next()) {
                    temp.add(daoConsultant.findConsultantById(resultSet.getInt("EmployeeId")));
                }
            }
        }

        catch (SQLException e) {
            throw new DaoException("Failed to retrive consultants working on project " + project.getProjectId(), e);
        }

        return temp;
    }

    public void addConsultantToProject(Consultant consultant, Project project) {
        /*
         *  Get the employeeno for the Consultant
         *  Get the projectno for the Project
         *  New insert into Work (employeeno, projectno, hours=0)
         */
        if (consultant != null && project != null) {
            int employeeNo = daoConsultant.getEmployeeNumber(consultant);
            int projectNo = getProjectNumber(project);

            String query = "INSERT INTO Work (EmployeeNo, ProjectNo, HoursWorked) VALUES (?, ?, ?)";

            try (Connection conn = connectionHandler.getConnection()) {
                PreparedStatement statement = conn.prepareStatement(query);

                statement.setInt(1, employeeNo);
                statement.setInt(2, projectNo);
                statement.setInt(3, 0);

                statement.executeUpdate();
            }
            
            catch (SQLException e) {
                throw new DaoException("Failed to add consultant to project " + project.getProjectId(), e);
        
            }
        }

        else {

        }
    }

    public boolean isConsultantAlreadyInProject(Consultant consultant, Project project) {
        ObservableList<Consultant> consultantsInProject = getConsultantsWorkingOnProject(project);
        for (Consultant c : consultantsInProject) {
            if (c.getEmployeeId() == consultant.getEmployeeId()) {
                return true;
            }
        }

        return false;
    }

    public void removeConsultantFromProject(Consultant consultant, Project project) {
        if (consultant != null && project != null) {
            String query = "DELETE FROM Work WHERE ProjectNo = ? AND EmployeeNo = ?";
            try (Connection conn = connectionHandler.getConnection()) {
            PreparedStatement statement = conn.prepareStatement(query);
            statement.setInt(1, getProjectNumber(project));
            statement.setInt(2, daoConsultant.getEmployeeNumber(consultant));
            statement.executeUpdate();
         } 
        
            catch (SQLException e) {
                throw new DaoException("Failed to remove consultant from project " + project.getProjectId(), e);
        
            }
        }

        else {

        }
    }

    public int getHoursWorkedAtProjectByConsultant(Consultant consultant, Project project) {
        String query = "SELECT HoursWorked FROM Work WHERE EmployeeNo = ? AND ProjectNo = ?";
        int hours = 0;

        try (Connection conn = connectionHandler.getConnection();
            PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setInt(1, getConsultantNumber(consultant));
            statement.setInt(2, getProjectNumber(project));

            ResultSet resultSet = statement.executeQuery(); {
                while (resultSet.next()) {
                    hours = resultSet.getInt("HoursWorked");
                }
            }
        }

        catch (SQLException e) {
            throw new DaoException("Failed get hours worked by consultant from database", e);
        
        }

        return hours;
    }

    public void saveConsultantHoursWorkedStatus(Consultant consultant, Project project, int hours) {
        if (consultant != null && project != null) {
            String query = "UPDATE Work SET HoursWorked = ? WHERE ProjectNo = ? AND EmployeeNo = ?";
            try (Connection conn = connectionHandler.getConnection();
             PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setInt(1, hours);
            statement.setInt(2, getProjectNumber(project)); 
            statement.setInt(3, getConsultantNumber(consultant)); 
            statement.executeUpdate(); 

            } 
        
            catch (SQLException e) {
                throw new DaoException("Failed to update consultant status", e);
            }
        }

        else {

        }
    }



    public Project mapToProject(ResultSet resultSet) throws SQLException {
        return new Project(resultSet.getInt("ProjectId"), resultSet.getString("ProjectName"), resultSet.getDate("StartDate"),
        resultSet.getInt("ExpDuration"), resultSet.getInt("ProjectBudget"), null);
    }

    public Milestone mapToMilestone(ResultSet resultSet) throws SQLException {
        return new Milestone(resultSet.getString("MilestoneName"), resultSet.getDate("MilestoneDate"), 
        resultSet.getString("MilestoneDescription"), null, resultSet.getInt("MilestoneId"));
    }

    public ConnectionHandler getConnectionHandler() {
        return connectionHandler;
    }

    public void setConnectionHandler(ConnectionHandler connectionHandler) {
        this.connectionHandler = connectionHandler;
    }

    public DaoConsultant getDaoConsultant() {
        return daoConsultant;
    }

    public void setDaoConsultant(DaoConsultant daoConsultant) {
        this.daoConsultant = daoConsultant;
    }

}
