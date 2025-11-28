package se.lu.ics.data;

import java.io.IOException;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.awt.Desktop;


public class DaoMetaData {

    private ConnectionHandler connectionHandler;

    public DaoMetaData() throws IOException {
        connectionHandler = new ConnectionHandler();
    }

    public void openExcelFile() {
        // Hämta filen från resources
       String filePath = "src/main/resources/Excel/arcticbyte.xlsx";


        try {
            // Konvertera URL till en fil
            File excelFile = new File (filePath);
            if (excelFile.exists()) {
              if  (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(excelFile);
            }   else {
                // Kontrollera om open-funktionen är tillgänglig
         
                    System.out.println("Öppning av filer stöds inte på denna plattform.");
                }
            }
        }
        
        catch (IOException e) {
            
        }
    }




    public String nameAndNumberOfRowsOfTableWithMostRows() throws Exception {

    try (Connection conn = connectionHandler.getConnection()) {
        String query = "USE ArcticByte_Consulting; " +
        "SELECT TOP 1 " +
        "    t.name AS TableName, " +
        "    SUM(p.row_count) AS TotalRows " +
        "FROM " +
        "    sys.tables AS t " +
        "JOIN " +
        "    sys.dm_db_partition_stats AS p ON t.object_id = p.object_id " +
        "WHERE " +
        "    p.index_id IN (0, 1) " + 
        "GROUP BY " +
        "    t.name " +
        "ORDER BY " +
        "    TotalRows DESC;";
    
        PreparedStatement statement = conn.prepareStatement(query);
        ResultSet resultSet = statement.executeQuery();
        resultSet.next();
        return resultSet.getString("TableName") + " (" + resultSet.getInt("TotalRows") + " rows)";
    } 
    
    catch (SQLException e) {
        throw new DaoException("Failed to numbers and rows from database", e);
    }

}


 // Method to get all columns and return as a list of strings
    public ObservableList<String> getAllColumns() throws Exception {
        ObservableList<String> columns = FXCollections.observableArrayList();
        String query = "USE ArcticByte_Consulting; " +
                       "SELECT " +
                       "    t.name AS TableName, " +
                       "    c.name AS ColumnName " +
                       "FROM " +
                       "    sys.tables AS t " +
                       "JOIN " +
                       "    sys.columns AS c ON t.object_id = c.object_id " +
                       "ORDER BY " +
                       "    t.name, c.column_id;";
    
        try (Connection conn = connectionHandler.getConnection();
             PreparedStatement statement = conn.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {

            // Loop through the result set and add table-column pairs to the list
            while (resultSet.next()) {
                String tableName = resultSet.getString("TableName");
                String columnName = resultSet.getString("ColumnName");
                columns.add(tableName + ": " + columnName);
            }
            
        } 
        
        catch (SQLException e) {
            throw new DaoException("Failed to get columns from database", e);
        } 
        
        return columns;

        
    }

    public ObservableList<String> getAllPrimaryKeyConstraints() throws Exception {
        ObservableList<String> constraints = FXCollections.observableArrayList();
        String query = 
            "SELECT " +
            "    t.name AS TableName, " +
            "    i.name AS ConstraintName " +
            "FROM " +
            "    sys.tables AS t " +
            "JOIN " +
            "    sys.indexes AS i ON t.object_id = i.object_id " +
            "WHERE " +
            "    i.is_primary_key = 1 " +
            "GROUP BY " +
            "    t.name, i.name " +
            "ORDER BY " +
            "    t.name;";
    
        try (Connection conn = connectionHandler.getConnection();
             PreparedStatement statement = conn.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {
    
            while (resultSet.next()) {
                String tableName = resultSet.getString("TableName");
                String constraintName = resultSet.getString("ConstraintName");
    
                constraints.add(tableName + ": " + constraintName);
            }
            
            return constraints;
        } 
        
        catch (SQLException e) {
            throw new DaoException("Failed to get primary key constraints from database", e);
        }

    }

        public ObservableList<String> getAllCheckConstraints() throws Exception {
            ObservableList<String> constraints = FXCollections.observableArrayList();
            String query = 
            "SELECT " +
            "    t.name AS TableName, " +
            "    cc.name AS ConstraintName " +
            "FROM " +
            "    sys.tables AS t " +
            "JOIN " +
            "    sys.check_constraints AS cc ON t.object_id = cc.parent_object_id " +
            "ORDER BY " +
            "    t.name, cc.name;";
            
            try (Connection conn = connectionHandler.getConnection();
                 PreparedStatement statement = conn.prepareStatement(query);
                 ResultSet resultSet = statement.executeQuery()) {
            
                while (resultSet.next()) {
                    String tableName = resultSet.getString("TableName");
                    String constraintName = resultSet.getString("ConstraintName");
            
                    constraints.add(tableName + ": " + constraintName);
                }
                
            } 
            
            catch (SQLException e) {
                throw new DaoException("Failed to retrive check constraints from database", e);
            }
            
            return constraints;
        }
        
    
    // metadata: retrieve the names of all columns in consultant table of the database that are not of type integer
    
    public ObservableList<String> getNonIntegerColumnsInConsultantTable() throws Exception {
        ObservableList<String> columns = FXCollections.observableArrayList();
        String query =  "SELECT " +
        "    name AS ColumnName " +
        "FROM " +
        "    sys.columns " +
        "WHERE " +
        "    object_id = OBJECT_ID('Consultant') " +
        "    AND system_type_id <> TYPE_ID('int');";


        try (Connection conn = connectionHandler.getConnection();
        PreparedStatement statement = conn.prepareStatement(query);
        ResultSet resultSet = statement.executeQuery()) {

       while (resultSet.next()) {
           columns.add(resultSet.getString("ColumnName"));
       }
      

        } 
        
        catch (SQLException e) {
            throw new DaoException("Failed to get non integer columns in database", e);
        } 
        
        return columns;

}
}


