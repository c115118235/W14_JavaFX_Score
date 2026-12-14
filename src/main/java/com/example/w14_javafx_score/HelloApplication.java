package com.example.w14_javafx_score;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    private final ObservableList<Student> students = FXCollections.observableArrayList();
    private final TableView<Student> table = new TableView<>();

    @Override
    public void start(Stage stage) {
        Label title = new Label("學生考試成績管理系統");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        TextField idField = new TextField();
        idField.setPromptText("學號");

        TextField nameField = new TextField();
        nameField.setPromptText("姓名");

        TextField scoreField = new TextField();
        scoreField.setPromptText("成績 (0~100)");

        Button addBtn = new Button("新增");
        Button delBtn = new Button("刪除選取");
        HBox inputBox = new HBox(8, idField, nameField, scoreField, addBtn, delBtn);

        TableColumn<Student, String> idCol = new TableColumn<>("學號");
        idCol.setCellValueFactory(data -> data.getValue().studentIdProperty());

        TableColumn<Student, String> nameCol = new TableColumn<>("姓名");
        nameCol.setCellValueFactory(data -> data.getValue().nameProperty());

        TableColumn<Student, Number> scoreCol = new TableColumn<>("成績");
        scoreCol.setCellValueFactory(data -> data.getValue().scoreProperty());

        TableColumn<Student, Number> avgCol = new TableColumn<>("平均");
        avgCol.setCellValueFactory(data -> data.getValue().averageProperty());

        TableColumn<Student, String> gradeCol = new TableColumn<>("等第");
        gradeCol.setCellValueFactory(data -> data.getValue().gradeProperty());

        table.getColumns().addAll(idCol, nameCol, scoreCol, avgCol, gradeCol);
        table.setItems(students);

        Label statusLabel = new Label("狀態：就緒");

        addBtn.setOnAction(e -> {
            try {
                String id = idField.getText().trim();
                String name = nameField.getText().trim();
                double score = Double.parseDouble(scoreField.getText().trim());

                if (id.isEmpty() || name.isEmpty() || score < 0 || score > 100) {
                    statusLabel.setText("狀態：請輸入完整資料且成績介於 0～100");
                    return;
                }

                students.add(new Student(id, name, score));
                idField.clear();
                nameField.clear();
                scoreField.clear();
                statusLabel.setText("狀態：已新增學生");
            } catch (NumberFormatException ex) {
                statusLabel.setText("狀態：成績請輸入數字");
            }
        });

        delBtn.setOnAction(e -> {
            Student selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                students.remove(selected);
                statusLabel.setText("狀態：已刪除選取資料");
            }
        });

        VBox root = new VBox(10, title, inputBox, table, statusLabel);
        root.setPadding(new Insets(16));

        stage.setTitle("W14 學生考試成績管理系統");
        stage.setScene(new Scene(root, 600, 420));
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
