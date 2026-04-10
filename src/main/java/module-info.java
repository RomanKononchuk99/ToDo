module com.project.todo {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    opens com.project.todo to javafx.fxml;
    exports com.project.todo;
}