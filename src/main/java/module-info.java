module mavenfxex {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.demo.mavenfxex to javafx.fxml;
    exports com.demo.mavenfxex;
}