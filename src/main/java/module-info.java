module sanguosha.gitfirst {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens sanguosha.gitfirst to javafx.fxml;
    exports sanguosha.gitfirst;


    opens sanguosha.gitfirst.login to javafx.fxml;
    exports sanguosha.gitfirst.login;
}