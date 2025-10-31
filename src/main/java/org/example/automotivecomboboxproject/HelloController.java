package org.example.automotivecomboboxproject;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;

import java.sql.*;

public class HelloController {
    @FXML
    private String year;
    private String make;
    private String model;
    @FXML
    private ComboBox<String> yearCombo;
    @FXML
    private ComboBox<String> makeCombo;
    @FXML
    private ComboBox<String> modelCombo;

    @FXML
    private Label Acity;
    @FXML
    private Label AHighway;

    @FXML
    public void initialize() throws SQLException {
        // logic to query the years from the DB
        String yearsQ = "SELECT DISTINCT v.year FROM vehicles v ORDER BY v.year DESC";
        ObservableList<String> yearsList = executeQuery(yearsQ, "year");
        yearCombo.getItems().setAll(yearsList);
    }
    @FXML
    protected void onYearChange() throws SQLException {
        year = yearCombo.getValue();
        // add a filter for the year in the query
       String makeQ = String.format("SELECT DISTINCT v.make FROM vehicles v WHERE v.year = %s ORDER BY v.make", year);
       ObservableList<String> makeList = executeQuery(makeQ, "make");
       makeCombo.getItems().setAll(makeList);
    }

    @FXML
    protected void onMakeChange() throws SQLException {
        make = makeCombo.getValue();
        // add a filter for the model chosen in the query
        String modelQ = String.format("SELECT DISTINCT v.model FROM vehicles v WHERE v.make = '%s' AND v.year = %s ORDER BY v.model",  make, year);
        ObservableList<String> modelList = executeQuery(modelQ, "model");
        modelCombo.getItems().setAll(modelList);
    }

    @FXML
    protected void onModelChange() throws SQLException {
        model = modelCombo.getValue();
        getMPG();
    }

    // function that gets the mpg for the given car
    @FXML
    protected void getMPG() throws SQLException {
       String ampgQ = String.format("SELECT ROUND(AVG(v.UCity), 1), ROUND(AVG(v.UHighway), 1) FROM vehicles v WHERE v.make = '%s' AND v.model = '%s' AND v.year = %s", make, model, year);
       try (ResultSet rs = getConnection().createStatement().executeQuery(ampgQ)) {

           Acity.setText("City MPG: " + rs.getString(1));
           AHighway.setText("Highway MPG: " + rs.getString(2));

       }
    }

    // used to make querys takes in a query and the column name being returned
    private ObservableList<String> executeQuery(String query, String columnName) throws SQLException {
        try (Connection connection = getConnection();
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)
        ) {

            ObservableList<String> results = FXCollections.observableArrayList();
            while (rs.next()) {
                results.add(rs.getString(columnName));
            }
            return results;
        }
    }

    // inits the conncetion to the DB
    private Connection getConnection() throws SQLException {
        String dbURL = "jdbc:sqlite:/Users/evan/Documents/2025DatabseMngmnt/Automotive DB project/vehicles copy.db";
        Connection connection = DriverManager.getConnection(dbURL);
        System.out.println("Connected...");

        return connection;
    }
}

