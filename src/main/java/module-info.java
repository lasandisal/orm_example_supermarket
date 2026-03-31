module lk.ijse.supermarketfx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires static lombok;
    requires net.sf.jasperreports.core;
    requires java.mail;
    requires org.hibernate.orm.core;
    requires jakarta.persistence;
    requires java.naming;
    requires mysql.connector.j;

    opens lk.ijse.supermarketfx.controller to javafx.fxml;
    opens lk.ijse.supermarketfx.dto.tm to javafx.base;
    opens lk.ijse.supermarketfx.entity to org.hibernate.orm.core;
    opens lk.ijse.supermarketfx.config to org.hibernate.orm.core;


    exports lk.ijse.supermarketfx;
}