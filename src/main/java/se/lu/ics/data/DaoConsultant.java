package se.lu.ics.data;

import se.lu.ics.models.*;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class DaoConsultant {

    private ConnectionHandler connectionHandler;

    public DaoConsultant() throws IOException {
        this.connectionHandler = new ConnectionHandler();
    }
 

    /**
     *  Hur fungerar EmployeeNo egentligen? Är det en löpande lista på alla som någonsin varit anställda?
     **/
    public void registerConsultant(Consultant consultant) {
        try (Connection conn = connectionHandler.getConnection()) {
            String query = "INSERT INTO Consultant (EmployeeId, FirstName, LastName, Title, Division) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement statement = conn.prepareStatement(query);

            //Man inkkluderar alltså inte EmployeeNo här?

            statement.setInt(1, consultant.getEmployeeId());
            statement.setString(2, consultant.getFirstName());
            statement.setString(3, consultant.getLastName());
            statement.setString(4, consultant.getTitle());
            statement.setString(5, consultant.getDivision());

            statement.executeUpdate();
        }
        
        catch (SQLException e) {
            throw new DaoException("Failed to register consultant " + consultant.getEmployeeId(), e);
        }
    }

    public void removeConsultant(Consultant consultant) {
        try (Connection conn = connectionHandler.getConnection()) {
            String query = "DELETE FROM Consultant WHERE EmployeeId = ?";
            PreparedStatement statement = conn.prepareStatement(query);
            statement.setInt(1, consultant.getEmployeeId());
            statement.executeUpdate();

        } 
        
        catch (SQLException e) {
            throw new DaoException("Failed to remove consultant " + consultant.getEmployeeId(), e);
        }
    }

    /**
     * 
     *  @param consultant
     **/
    public void updateConsultant(Consultant consultant) {
        String query = "UPDATE Consultant SET FirstName = ?, LastName = ?, Title = ?, Division = ? WHERE EmployeeId = ?";
        try (Connection connection = connectionHandler.getConnection();
                PreparedStatement statement = connection.prepareStatement(query)) {

            // Set updated employee data into the prepared statement
            statement.setString(1, consultant.getFirstName());
            statement.setString(2, consultant.getLastName());
            statement.setString(3, consultant.getTitle());
            statement.setString(4, consultant.getDivision());
            statement.setInt(5, consultant.getEmployeeId());

            statement.executeUpdate();
        } 
        
        catch (SQLException e) {
            throw new DaoException("Failed to update consultant " + consultant.getEmployeeId(), e);
        }

    }


    /**
     *  Denna metoden bör kanske ändras till ObservableList i framtiden.
     **/
    public ObservableList<Consultant> getAllConsultants() { 
        ObservableList<Consultant> temp = FXCollections.observableArrayList();
        String query = "SELECT * FROM Consultant";

        try (Connection connection = connectionHandler.getConnection();
        PreparedStatement statement = connection.prepareStatement(query);
        ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                temp.add(mapToConsultant(resultSet));
                
            }
        }

        catch (SQLException e) {
            throw new DaoException("Failed to retrive all consultants from database", e);
        }

        return temp;

    }

    /**
     *  Räkna hur många konsulter det finns i tabellen.
     *  @return antal
     */
    public int getNumberOfConsultants() {
        int a = 0;
        String query = "SELECT COUNT(*) AS EmployeeCount FROM Consultant";

        try (Connection connection = connectionHandler.getConnection();
        PreparedStatement statement = connection.prepareStatement(query);
        ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                a = Integer.parseInt(resultSet.getString("EmployeeCount"));
            }
        }

        catch (SQLException e) {
            throw new DaoException("Failed to get consultant count from database", e);
        }

        return a;
    }


    /**
     *  Få all information om en anställd genom att ange EmployeeID.
     *  Om det inte finns någon konsult med det ID kommer det inte upp någonting.
     *  @param id
     **/
    public Consultant findConsultantById(int id) {
        String query = "SELECT * FROM Consultant WHERE EmployeeID = " + id;

        Consultant temp = null;

        try (Connection connection = connectionHandler.getConnection();
        PreparedStatement statement = connection.prepareStatement(query);
        ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                temp = mapToConsultant(resultSet);
            }
        }

        catch (SQLException e) {
            throw new DaoException("Failed to find consultant with ID " + id + " in database", e);
        }

        return temp;
    }

    /**
     *  Hittar alla konsulter med en viss titel.
     **/
    public ObservableList<Consultant> findConsultantByTitle(String title) {
        String query = "SELECT * FROM Consultant WHERE Title = ?";

        ObservableList<Consultant> temp = FXCollections.observableArrayList();

        try (Connection connection = connectionHandler.getConnection();
        PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, title);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                temp.add(mapToConsultant(resultSet));
            }

        }

        catch (SQLException e) {
            throw new DaoException("Failed to filter consultant titles in database", e);
        }


        return temp;
    }


    /**
     *  Få alla timmar som en viss konsult har arbetat.
     *  @param consultant
     *  @return
     **/
    public int getTotalHoursWorked(Consultant consultant) {
        String query = "SELECT c.EmployeeID, SUM(w.HoursWorked) AS TotalHoursWorked FROM Consultant c JOIN Work w ON c.EmployeeNo = w.EmployeeNo WHERE c.EmployeeId = ? GROUP BY c.EmployeeId";
        int b = 0;
        try (Connection connection = connectionHandler.getConnection();
        PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, consultant.getEmployeeId());
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                b = resultSet.getInt("TotalHoursWorked");
               
            }

        }

        catch (SQLException e) {
            throw new DaoException("Failed to get the total hours worked from database", e);
        }


        return b;
    }



    /**
     *  @return den konsult med flest totalt arbetade timmar över alla projekt.
     **/
    public Consultant getHardestWorkingConsultant() {

        String query = "SELECT TOP 1 C.EmployeeId, SUM(W.HoursWorked) AS TotalHoursWorked FROM Consultant C JOIN Work W ON C.EmployeeNo = W.EmployeeNo GROUP BY C.EmployeeId ORDER BY TotalHoursWorked DESC";

        try (Connection connection = connectionHandler.getConnection();
        PreparedStatement statement = connection.prepareStatement(query);
        ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                return findConsultantById(resultSet.getInt("EmployeeId"));
            }
        }

        catch (SQLException e) {
            throw new DaoException("Failed to retrive the hardest working consultant from database", e);
        }

        return null;
    }


    public ObservableList<Consultant> getConsultantsWorkingOnThreeProjectsOrLess() throws Exception {
        ObservableList<Consultant> consultants = FXCollections.observableArrayList();

        try (Connection conn = connectionHandler.getConnection()) {
            String query = "SELECT Consultant.*, " +
                           "COUNT(Work.ProjectNo) AS ProjectCount " +
                           "FROM Consultant " +
                           "JOIN Work ON Consultant.EmployeeNo = Work.EmployeeNo " +
                           "GROUP BY Consultant.EmployeeId, " +
                           "Consultant.EmployeeNo, " +
                           "Consultant.FirstName, " +
                           "Consultant.LastName, " +
                           "Consultant.Title, " +
                           "Consultant.Division " +
                           "HAVING COUNT(Work.ProjectNo) <= 3 " +
                           "ORDER BY Consultant.EmployeeId;";
    
            PreparedStatement statement = conn.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                consultants.add(mapToConsultant(resultSet));

            }
        } 
        
        catch (SQLException e) {
            throw new DaoException("Failed to get consultants from database", e);
        }

        return consultants;
    }

    /** 
     *  Få alla divisioner som finns tillgänliga. 
     **/

    public ObservableList<String> getUniqueTitles() {
        ObservableList<String> temp = FXCollections.observableArrayList();

        String query = "SELECT DISTINCT Title FROM Consultant";

        try (Connection connection = connectionHandler.getConnection();
        PreparedStatement statement = connection.prepareStatement(query);
        ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                temp.add(resultSet.getString("Title"));
                
            }
        }

        catch (SQLException e) {
            throw new DaoException("Could not retrive unqiue titles from database", e);
        }

        return temp;
    }

    public int getLatestEmpoyeeId() {
        String query = "SELECT MAX(EmployeeId) AS LatestId FROM Consultant";
        int c = 0;
        try (Connection connection = connectionHandler.getConnection();
        PreparedStatement statement = connection.prepareStatement(query);
        ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                c = resultSet.getInt("LatestId");
                
            }
        }

        catch (SQLException e) {
            throw new DaoException("Failed to get the latest EmployeeId from database", e);
        }
        
        return c;
    }

    public int getCombinedTotalHours() {
        String query = "SELECT SUM(w.HoursWorked) AS TotalHoursWorked FROM Work w ";
        int hours = 0;
        try (Connection connection = connectionHandler.getConnection();
        PreparedStatement statement = connection.prepareStatement(query);
        ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                hours = resultSet.getInt("TotalHoursWorked");
                
            }
        }

        catch (SQLException e) {
            throw new DaoException("Failed to get the total hours worked from database", e);
        }

        return hours;
    }

 

    public int getEmployeeNumber(Consultant consultant) {
        String query = "SELECT Consultant.EmployeeNo FROM Consultant WHERE Consultant.EmployeeId = ?";
        int number = 0;
        try (Connection connection = connectionHandler.getConnection();
        PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, consultant.getEmployeeId());
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                number = resultSet.getInt("EmployeeNo");
               
            }
        }

        catch (SQLException e) {
            throw new DaoException("Failed to retrive the amount of consultants in database", e);
        }


        return number;
        
    }



    /**
     *  Tar ett ResultSet och gör om all information i det till en Consultant.
     **/
    public Consultant mapToConsultant(ResultSet resultSet) throws SQLException {
        return new Consultant(resultSet.getString("FirstName"), resultSet.getString("LastName"), 
        resultSet.getInt("EmployeeId"), resultSet.getString("Title"), resultSet.getString("Division"), null);
        
    }



}
