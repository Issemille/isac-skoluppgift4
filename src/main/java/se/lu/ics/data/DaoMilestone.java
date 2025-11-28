package se.lu.ics.data;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import se.lu.ics.models.Milestone;
import se.lu.ics.models.Project;


public class DaoMilestone {

private ConnectionHandler connectionHandler;

    private DaoProject daoProject;

    


    public DaoMilestone() throws IOException {
        connectionHandler = new ConnectionHandler();
        daoProject = new DaoProject();

    }
     

    public void removeMilestoneFromProject(Milestone milestone, Project project) {
        String query = "DELETE FROM milestone WHERE MilestoneID = ?";
        if (milestone != null && project != null) {
            try (Connection conn = connectionHandler.getConnection()) {
            PreparedStatement statement = conn.prepareStatement(query);
            statement.setInt(1, milestone.getMilestoneId());
            statement.executeUpdate();
         } 
        
            catch (SQLException e) {
                throw new DaoException("Failed to remove project " + project.getProjectId(), e);
            }
        }

        else {

        }
    }

    public void registerMilestoneToProject(Milestone milestone, Project project) {
 
        String query = "INSERT INTO Milestone (MilestoneName, MilestoneDate, MilestoneDescription, ProjectNo, MilestoneId) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = connectionHandler.getConnection()) {
            PreparedStatement statement = conn.prepareStatement(query);

            statement.setString(1, milestone.getMilestoneName());
            statement.setDate(2, milestone.getMilestoneDate());
            statement.setString(3, milestone.getMilestoneDescription());
            statement.setInt(4, getDaoProject().getProjectNumber(project));
            statement.setInt(5, milestone.getMilestoneId());


            statement.executeUpdate();
        }
        
        catch (SQLException e) {
            throw new DaoException("Failed to register project", e);
        }
    }

    

    public ObservableList<Milestone> getAllMilestones() {
        String query = "SELECT * FROM Milestone";

        ObservableList<Milestone> temp = FXCollections.observableArrayList();
        try (Connection connection = connectionHandler.getConnection();
        PreparedStatement statement = connection.prepareStatement(query);
        ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Milestone milestone = new Milestone();
                milestone.setMilestoneName(resultSet.getString("milestoneName"));
                milestone.setMilestoneDescription(resultSet.getString("milestoneDescription"));
                milestone.setMilestoneId(resultSet.getInt("milestoneId"));
                milestone.setMilestoneDate(resultSet.getDate("milestoneDate"));
                
                temp.add(milestone);
            }
        }

        catch (SQLException e) {
            throw new DaoException("Failed to retrive all milestones from database", e);
        }

        return temp; 
    }

    public int getLatestMilestoneId() {
        String query = "SELECT MAX(MilestoneId) AS LatestId FROM Milestone";
        int c = 0;
        try (Connection connection = connectionHandler.getConnection();
        PreparedStatement statement = connection.prepareStatement(query);
        ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                c = resultSet.getInt("LatestId");
                
            }
        }

        catch (SQLException e) {
            throw new DaoException("Failed to get the latest milestone from database", e);
        }
        
        return c;
    }

    public ObservableList<Milestone> getMilestonesForProject(Project project) {
        String query = "SELECT * FROM Milestone WHERE ProjectNo = ?";

        ObservableList<Milestone> temp = FXCollections.observableArrayList();

        try (Connection connection = connectionHandler.getConnection();
        PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, getDaoProject().getProjectNumber(project));
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
            Milestone milestone = new Milestone();
            milestone.setMilestoneName(resultSet.getString("MilestoneName"));
            milestone.setMilestoneDate(resultSet.getDate("MilestoneDate"));
            milestone.setMilestoneDescription(resultSet.getString("MilestoneDescription"));
            milestone.setMilestoneId(resultSet.getInt("MilestoneId"));
            
            temp.add(milestone);

            }

        }

        catch (SQLException e) {
            throw new DaoException("Failed to retrive all milestones for project " + project.getProjectId(), e);
        }

        return temp;
    }

    public DaoProject getDaoProject() {
        return daoProject;
    }

    public void setDaoProject(DaoProject daoProject) {
        this.daoProject = daoProject;
    }

}






