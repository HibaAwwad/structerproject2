import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import java.util.Collections;

    public class DistrictScreen  {
        public Label LBDistrict,lb5,lbUnderComboBox,lbprint;
        public TextField tf2,tf3;

        public VBox root;
        Stack stack4;
        public  DistrictScreen()  {

            try {
                lbUnderComboBox = new Label();
                lbprint=new Label();
                Hash hashObj = new Hash();
                hashObj.readdate();
                ComboBox<String> comboBox = new ComboBox<>();
                ObservableList<String> options = FXCollections.observableArrayList();
             
                comboBox.setValue("date");
                comboBox.setItems(options);


               // insert
                Label insert2 = new Label("please enter a new date ");
                Button insertButton = new Button("Insert");
                Label namelb = new Label("date");
                TextField nametf = new TextField();
                Label lb2 = new Label();
                LBDistrict = new Label();
                insertButton.setOnAction(e -> {
                    String s = nametf.getText().trim();
                    hashObj.insert(s);
                   
                    if (!s.isEmpty() && !comboBox.getItems().contains(s)) {
                        comboBox.getItems().add(s);
                        Collections.sort(options, String.CASE_INSENSITIVE_ORDER);
                        nametf.clear();

                    }



                    lb2.setText("you add new date " + s);
                    StringBuilder districtText = new StringBuilder();
                   
                    LBDistrict.setText(districtText.toString());

                });

                HBox hb = new HBox(10);
                hb.getChildren().addAll(insert2, namelb, nametf, insertButton, lb2, LBDistrict);
                hb.setAlignment(Pos.CENTER);

                ////////////////////////////////////////////


                Stack prev=new Stack();
                Button btnNext = new Button("Next");
                btnNext.setOnAction(e -> {
                    if (!stack4.isEmpty()) {
                        Object k = stack4.pop();

                        prev.push(k);
                       
                        Object current=  k;
                        System.out.println(current.toString());
                     
                    }else{
                        btnNext.setDisable(false);
                        System.out.println("stack is empty");
                    }
                });


                Button  btPrevious = new Button("Previous");
                btPrevious.setOnAction(ex -> {
                    if (!stack4.isEmpty()) {
                        Object k = prev.pop();
                        Object current= k;
                      
                    }else
                        System.out.println("stack is empty");
                });


                HBox  hBox4 = new HBox(10);
                hBox4.getChildren().addAll(btnNext,btPrevious);
                hBox4.setAlignment(Pos.CENTER);


                ////////////////////////////////////////////////

                //update
                lb5 = new Label();
                Button updateButton = new Button("update");
                Label lb3 = new Label("please enter date you want to update it  ");
                tf2 = new TextField();

                Label lb4 = new Label("please enter date you want to update to   ");
                tf3 = new TextField();
                updateButton.setOnAction(e -> {
                    String oldElement1 = tf2.getText();
                    String newElement1 = tf3.getText();

                        lb5.setText("the date you want to update is not exists");
                    ComboBoxUpdate(comboBox, tf2.getText(), tf3.getText());
                    Collections.sort(options, String.CASE_INSENSITIVE_ORDER);

                    StringBuilder districtText = new StringBuilder();
                
                    LBDistrict.setText(districtText.toString());
                });
                HBox hbox2 = new HBox(5);
                hbox2.getChildren().addAll(lb3, tf2, lb4, tf3, updateButton, lb5);
                hbox2.setAlignment(Pos.CENTER);

                ////////////////////////////////

                Button deleteButton = new Button("Delete");
                Label lb6 = new Label("please enter date you want to delete ");
                TextField tf4 = new TextField();
                Label lb7 = new Label();
                deleteButton.setOnAction(e -> {
                    String s = tf4.getText();
                    if (!s.isEmpty() && comboBox.getItems().contains(s)) {
                        deleteitemFromComboBox(comboBox, s);
                      
                        lb7.setText("you delete  " + s);
                        Collections.sort(options, String.CASE_INSENSITIVE_ORDER);

                    } else
                        lb7.setText("the date not found " + s);
                    tf4.clear();
                    StringBuilder districtText = new StringBuilder();
                
                    LBDistrict.setText(districtText.toString());
                });
                HBox hbox3 = new HBox(5);
                hbox3.getChildren().addAll(lb6, tf4, deleteButton, lb7);
                hbox3.setAlignment(Pos.CENTER);


                root = new VBox(50);
                root.getChildren().addAll(comboBox, lbUnderComboBox, hb, hbox2, hbox3, LBDistrict,hBox4,lbprint);

            }catch(Exception e){
                System.out.println(e);
            }
        }
        private void inorderTraversal(TNode node, ObservableList<String> options) { //print in combo box
            if (node != null) {
                inorderTraversal(node.getLeft(), options);
                options.add(node.getData());
                inorderTraversal(node.getRight(), options);
            }
        }
        private void traverseInOrder(TNode node, StringBuilder districtText) { //method to print tree in label
            if (node == null)
                return;
            traverseInOrder(node.getLeft(), districtText);
            districtText.append(node.getData()).append(" ");
            traverseInOrder(node.getRight(), districtText);
        }

        public  void ComboBoxUpdate(ComboBox<String> comboBox, String oldValue, String newValue) {
            ObservableList<String> options = comboBox.getItems();
            int index = options.indexOf(oldValue);
            if (index != -1) {
                options.set(index, newValue);
                comboBox.setValue(newValue);
            } else {
                lbUnderComboBox.setText("Value not found in ComboBox.");
            }
        }

        public  void deleteitemFromComboBox(ComboBox<String> comboBox, String item) {

            ObservableList<String> items = comboBox.getItems();
            boolean removed = items.remove(item);

            if (!removed) {
                lbUnderComboBox.setText("Value not found in ComboBox.");

            }
        }

    }



