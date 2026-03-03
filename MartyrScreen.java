import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import java.util.Collections;

//Date screen
    public class MartyrScreen {
        public Label LBLocation,lb5,lbUnderComboBox,lbprint;
        public TextField tf2,tf3;
        VBox root2;
        Stack stack4;
        TextArea a;


        public MartyrScreen() {
            try {
                lbprint=new Label();

                lbUnderComboBox = new Label();
                AVLTree avlTree = new AVLTree();
                avlTree.readMartyr();
                ComboBox<String> comboBox = new ComboBox<>();
                ObservableList<String> options = FXCollections.observableArrayList();
                inorderTraversal(avlTree.getRoot(), options);
                comboBox.setValue("Martyr");
                comboBox.setItems(options);


                //insert
                Label insert2 = new Label("please enter a new martyr ");
                Button insertButton = new Button("Insert");
                Label namelb = new Label("martyr");
                TextField nametf = new TextField();
                TextField nametf2 = new TextField();
                TextField nametf3 = new TextField();

                Label lb2 = new Label();
                LBLocation = new Label();
                insertButton.setOnAction(e -> {
                    String s = nametf.getText().trim();
                    String s1=nametf2.getText().trim();
                    String s2=nametf3.getText().trim();
                    avlTree.insertIfNotExists(s,s1,s2);
                    if (!s.isEmpty() && !comboBox.getItems().contains(s)) {
                        comboBox.getItems().add(s);
                        Collections.sort(options, String.CASE_INSENSITIVE_ORDER);
                        nametf.clear();
                        nametf2.clear();
                        nametf3.clear();
                    }

                    lb2.setText("you add new martyr " + " "+s+ " "+s1+ "  "+s2);
                    StringBuilder LocationText = new StringBuilder();
                    traverseInOrder(avlTree.getRoot(), LocationText);
                    LBLocation.setText(LocationText.toString());
                   
                });

                HBox hb = new HBox(10);
                hb.getChildren().addAll(insert2, namelb, nametf,nametf2,nametf3, insertButton, lb2, LBLocation); 
                hb.setAlignment(Pos.CENTER);

                ////////////////////////////////////////////////

                //update
                lb5 = new Label();
                Button updateButton = new Button("update");
                Label lb3 = new Label("please enter martyr you want to update it  ");
                tf2 = new TextField();

                Label lb4 = new Label("please enter martyr you want to update to   ");
                tf3 = new TextField();
                updateButton.setOnAction(e -> {
                    String oldElement1 = tf2.getText();
                    String newElement1 = tf3.getText();
                    if (avlTree.existsNode(oldElement1)) {
                        avlTree.updateNode(oldElement1, newElement1);
                        lb5.setText("you update frome " + tf2.getText() + " to " + tf3.getText());
                        avlTree.traverseInOrder();
                    } else
                        lb5.setText("the martyr you want to update is not exists");
                    ComboBoxUpdate(comboBox, tf2.getText(), tf3.getText());
                    Collections.sort(options, String.CASE_INSENSITIVE_ORDER);

                    StringBuilder LocationText = new StringBuilder();
                    traverseInOrder(avlTree.getRoot(), LocationText);
                    LBLocation.setText(LocationText.toString());
                    
                });
                HBox hbox2 = new HBox(5);
                hbox2.getChildren().addAll(lb3, tf2, lb4, tf3, updateButton, lb5);
                hbox2.setAlignment(Pos.CENTER);

                ////////////////////////////////

                Button deleteButton = new Button("Delete");
                Label lb6 = new Label("please enter Location you want to delete ");
                TextField tf4 = new TextField();
                Label lb7 = new Label();
                deleteButton.setOnAction(e -> {
                    String s = tf4.getText();
                    if (!s.isEmpty() && comboBox.getItems().contains(s)) {
                        deleteitemFromComboBox(comboBox, s);
                        avlTree.delete(s);
                        lb7.setText("you delete  " + s);
                        Collections.sort(options, String.CASE_INSENSITIVE_ORDER);

                    } else
                        lb7.setText("the district not found " + s);
                    tf4.clear();
                    StringBuilder LocationText = new StringBuilder();
                    traverseInOrder(avlTree.getRoot(), LocationText);
                    LBLocation.setText(LocationText.toString());
                  
                });
                HBox hbox3 = new HBox(5);
                hbox3.getChildren().addAll(lb6, tf4, deleteButton, lb7);
                hbox3.setAlignment(Pos.CENTER);

                Button btTreeToStack=new Button("TreeToStack");
                TNode node=null;
                btTreeToStack.setOnAction(e->{
                    stack4=avlTree.insertDToStack(LBLocation);
                });

                ////////////next and Previous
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
                hBox4.getChildren().addAll(btTreeToStack,btnNext,btPrevious);
                hBox4.setAlignment(Pos.CENTER);



                root2 = new VBox(50);
                root2.getChildren().addAll(comboBox, lbUnderComboBox, hb, hbox2, hbox3, LBLocation,lbprint,hBox4);

            } catch (Exception e) {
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
        private void traverseInOrder(TNode node, StringBuilder LocationText) { //method to print tree in label
            if (node == null)
                return;
            traverseInOrder(node.getLeft(), LocationText);
            LocationText.append(node.getData()).append(" ");
            traverseInOrder(node.getRight(), LocationText);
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
