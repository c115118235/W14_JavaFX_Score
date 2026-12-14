module com.example.w14_javafx_score {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.w14_javafx_score to javafx.fxml;
    exports com.example.w14_javafx_score;
}