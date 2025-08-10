package ass2listview;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class Ass2listView extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        ListView<String> lv1 = new ListView<>();
        lv1.getItems().addAll("Black","Blue","Cyan","Dark Gray","Gray","Green","Gold","Yellow","Orang","White");
        lv1.setPrefSize(120, 100);
        lv1.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        Button copy = new Button("Copy >>>");
        ListView<String> lv2 = new ListView<>();
        lv2.setPrefSize(120, 100);
        copy.setOnAction(e->{
            if(lv1.getSelectionModel().getSelectedItems().isEmpty()){
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setHeaderText("Error");
                alert.setContentText("No item selections");
                alert.showAndWait();
            }
        lv2.getItems().addAll(lv1.getSelectionModel().getSelectedItems());
        });
        HBox hbox = new HBox(lv1,copy,lv2);
        Scene s = new Scene(hbox, 400, 300);
        s.getStylesheets().add(getClass().getResource("Ass2lv.css").toExternalForm());
        stage.setTitle("Multiple Selction Lists");
        stage.setScene(s);
        stage.show();
    }

}
