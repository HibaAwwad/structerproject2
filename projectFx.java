import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.io.File;



    public class projectFx extends Application {

       DistrictScreen districtScreen=new DistrictScreen();

        MartyrScreen martyrScreen=new MartyrScreen();
        HBox selectHB = new HBox(20);
        VBox vbox = new VBox(100);
        VBox vBox2 = new VBox();
        TextField tf1;

        @Override
        public void start(Stage stage) throws Exception {
            TabPane tabPane = new TabPane();
            Tab tab1 = new Tab("Main Tab");
            tab1.setContent(vbox);
            Tab tab2 = new Tab("Date Screen ");
            tab2.setContent(districtScreen.root);
            Tab tab3 = new Tab("Martyr Screen ");
            tab3.setContent(martyrScreen.root2);

            // File chooser
            Button bt1 = new Button("Select a File");
            Label lb1 = new Label();
            selectHB.getChildren().addAll(bt1, lb1);
            bt1.setOnAction(e -> {
                FileChooser fileChooser = new FileChooser();
                fileChooser.setTitle("My Files");
                fileChooser.setInitialDirectory(new File("C:\\"));
                fileChooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("Data file", "*.csv"));
                File selectedFile = fileChooser.showOpenDialog(stage);
                if (selectedFile != null) {
                    System.out.println(selectedFile.getPath());
                    lb1.setText(selectedFile.getPath());
                } else {
                    System.out.println("No file selected");
                }
            });

            // MenuBar
            MenuBar mB = new MenuBar();
            Menu m1 = new Menu("Choose");
            MenuItem saveAsItem = new MenuItem("Save As");
            MenuItem openItem = new MenuItem("Open");
            MenuItem newItem = new MenuItem("New");

            // Menu Item Actions
            openItem.setOnAction(e -> tabPane.getSelectionModel().select(tab3));
            newItem.setOnAction(e -> tabPane.getSelectionModel().select(tab3));

            m1.getItems().addAll(saveAsItem, openItem, newItem);
            mB.getMenus().add(m1);

            vbox.getChildren().addAll(selectHB, mB, vBox2);
            tabPane.getTabs().addAll(tab1, tab2, tab3);

            Scene scene = new Scene(tabPane, 900, 600);
            stage.setTitle("Project#3- Hiba Awwad 1220722");
            stage.setScene(scene);
            stage.show();
        }

        public static void main(String[] args) {
            launch(args);
        }
    }


