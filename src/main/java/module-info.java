module org.icesi.form {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens org.icesi.form to javafx.fxml;
    exports org.icesi.form;
}