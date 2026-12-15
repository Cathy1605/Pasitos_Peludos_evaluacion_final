
module com.example.pasitos_peludos {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;

    opens com.example.pasitos_peludos to javafx.fxml;
    exports com.example.pasitos_peludos;
}