package se.lu.ics.data;

import java.sql.SQLException;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.MalformedURLException;
import java.net.SocketException;
import java.nio.file.AccessDeniedException;
import java.nio.file.NoSuchFileException;

public class ExceptionHandler {

    public static String handleSQLException(SQLException e, String context) {
        int errorCode = e.getErrorCode();
        String errorMessage = "SQL Error: " + e.getMessage();

        switch (errorCode) {
            case 1049:
                errorMessage = "Database not found: " + e.getMessage();
                break;
            case 1064:
                errorMessage = "Syntax error in SQL statement: " + e.getMessage();
                break;
            case 1045:
                errorMessage = "Access denied for user: " + e.getMessage();
                break;
            case 1146:
                errorMessage = "Table does not exist: " + e.getMessage();
                break;
            case 1062:
                errorMessage = "Duplicate entry error: " + e.getMessage();
                break;
            case 1216:
                errorMessage = "Foreign key constraint violation: " + e.getMessage();
                break;
            case 2002:
                errorMessage = "Unable to connect to the database server: " + e.getMessage();
                break;
            case 1451:
                errorMessage = "Cannot delete or update the parent row due to foreign key constraint: " + e.getMessage();
                break;
            case 2013:
                errorMessage = "Lost connection to the database server during query: " + e.getMessage();
                break;
            case 3819:
                errorMessage = "Check constraint violation: " + e.getMessage();
                break;
            default:
                errorMessage = "Unexpected SQL error occurred: " + e.getMessage();
                break;
        }

        return "SQL Error Code: " + errorCode + "\n" + errorMessage;
    }

    public static String handleIOException(IOException e) {
        String errorMessage;

        if (e instanceof FileNotFoundException) {
            errorMessage = "File not found: " + e.getMessage();
        } else if (e instanceof EOFException) {
            errorMessage = "Unexpected end of file reached: " + e.getMessage();
        } else if (e instanceof MalformedURLException) {
            errorMessage = "Malformed URL: " + e.getMessage();
        } else if (e instanceof SocketException) {
            errorMessage = "Network error: " + e.getMessage();
        } else if (e instanceof AccessDeniedException) {
            errorMessage = "Access denied: " + e.getMessage();
        } else if (e instanceof NoSuchFileException) {
            errorMessage = "No such file exists: " + e.getMessage();
        } else if (e instanceof InterruptedIOException) {
            errorMessage = "I/O operation was interrupted: " + e.getMessage();
        } else {
            errorMessage = "An unexpected I/O error occurred: " + e.getMessage();
        }

        return "I/O Error Message: " + errorMessage;
    }
}
