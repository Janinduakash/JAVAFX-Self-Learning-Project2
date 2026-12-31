package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableArray;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Student;

import java.util.ArrayList;

public class StudentController {
    public TextField txtStudentID;
    public TextField txtStudentName;
    public TextField txtAddress;
    public TextField txtNumber;
    public TableColumn colStudentId;
    public TableColumn colStudentName;
    public TableColumn colAddress;
    public TableColumn colContact;
    public TableView tblView;

    ArrayList <Student> studentArrayList = new ArrayList<>();

    public void btnAddOnAction(ActionEvent actionEvent) {
        String studentID = txtStudentID.getText();
        String studentName = txtStudentName.getText();
        String address = txtAddress.getText();
        String phone = txtNumber.getText();

        Student student = new Student(studentID,studentName,address, phone);
        studentArrayList.add(student);
        System.out.println("ArrayList : " + studentArrayList);
    }

    public void btnLoadOnAction(ActionEvent actionEvent) {
        loadTable();
    }

    private void loadTable() {
        colStudentId.setCellValueFactory(new PropertyValueFactory<>("studentID"));
        colStudentName.setCellValueFactory(new PropertyValueFactory<>("studentName"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));
        colContact.setCellValueFactory(new PropertyValueFactory<>("contactNo"));

        ObservableList<Object> studentObservableList= FXCollections.observableArrayList();

        studentArrayList.forEach(student -> {
            studentObservableList.add(student);
        });
        tblView.setItems(studentObservableList);
    }
}
