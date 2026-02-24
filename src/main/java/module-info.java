module org.example.oop_assignment {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.oop_assignment to javafx.fxml;
    exports org.example.oop_assignment;
}