package com.example.oop_proj;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DashboardController {

    @FXML private TextField txtStudentId;
    @FXML private TextField txtFirstName;
    @FXML private TextField txtLastName;
    @FXML private TextField txtCourse;
    @FXML private TextField txtYearLevel;

    @FXML private TableView<Student> tblStudents;
    @FXML private TableColumn<Student, String> colId;
    @FXML private TableColumn<Student, String> colFirstName;
    @FXML private TableColumn<Student, String> colLastName;
    @FXML private TableColumn<Student, String> colCourse;
    @FXML private TableColumn<Student, Integer> colYear;

    private ObservableList<Student> studentList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Map the table columns to your Student.java properties
        colId.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        colFirstName.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        colLastName.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        colCourse.setCellValueFactory(new PropertyValueFactory<>("course"));
        colYear.setCellValueFactory(new PropertyValueFactory<>("yearLevel"));

        loadStudentsFromDatabase();
    }

    private void loadStudentsFromDatabase() {
        studentList.clear();
        String query = "SELECT * FROM students";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                studentList.add(new Student(
                        rs.getString("student_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("course"),
                        rs.getInt("year_level")
                ));
            }
            tblStudents.setItems(studentList);

        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Database Load Error", "Could not fetch data from Supabase: " + e.getMessage());
        }
    }

    @FXML
    private void handleAddStudent() {
        if (txtStudentId.getText().isEmpty() || txtFirstName.getText().isEmpty() || txtLastName.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Please fill up required name fields.");
            return;
        }

        String query = "INSERT INTO students (student_id, first_name, last_name, course, year_level) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, txtStudentId.getText().trim());
            stmt.setString(2, txtFirstName.getText().trim());
            stmt.setString(3, txtLastName.getText().trim());
            stmt.setString(4, txtCourse.getText().trim());
            stmt.setInt(5, Integer.parseInt(txtYearLevel.getText().trim()));

            stmt.executeUpdate();
            showAlert(Alert.AlertType.INFORMATION, "Success", "Student record inserted successfully!");

            // Clear fields and refresh the table contents
            txtStudentId.clear();
            txtFirstName.clear();
            txtLastName.clear();
            txtCourse.clear();
            txtYearLevel.clear();
            loadStudentsFromDatabase();

        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Year Level must be a valid integer number.");
        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Database Write Error", e.getMessage());
        }
    }

    @FXML
    private void handleDeleteStudent() {
        Student selectedStudent = tblStudents.getSelectionModel().getSelectedItem();
        if (selectedStudent == null) {
            showAlert(Alert.AlertType.WARNING, "Selection Error", "Please click on a row in the table to select a student first.");
            return;
        }

        String query = "DELETE FROM students WHERE student_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, selectedStudent.getStudentId());
            stmt.executeUpdate();

            showAlert(Alert.AlertType.INFORMATION, "Deleted", "Student record removed successfully.");
            loadStudentsFromDatabase();

        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Database Error", e.getMessage());
        }
    }

    @FXML
    private void handleLogout() throws IOException {
        MainApp.switchScene("login.fxml");
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}