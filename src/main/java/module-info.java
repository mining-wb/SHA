module sanguosha.gitfirst {
    requires javafx.controls;
    requires javafx.fxml;


    opens sanguosha.gitfirst to javafx.fxml;
    exports sanguosha.gitfirst;
}