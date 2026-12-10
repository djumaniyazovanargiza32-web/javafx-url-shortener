module org.itproger.urlshortener {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens org.itproger.urlshortener to javafx.fxml;
    exports org.itproger.urlshortener;
}