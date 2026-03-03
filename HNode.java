import java.util.Date;

public class HNode {
    private Object data;
    private char state = 'E';
    private AVLTree aVLTree;
    public HNode() {
    }

    public HNode(Object data) {
        this.data = data;
    }

    public HNode(Object data, char state) {
        this.data = data;
        this.state = state;
        this.aVLTree = new AVLTree();
    }


    public char getState() {
        return state;
    }

    public void setState(char state) {
        if (state == 'D' || state == 'E' || state == 'F')
            this.state = state;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }
    public AVLTree getAVLTree() {
        return aVLTree;
    }
    public void setAVLTree(AVLTree aVLTree) {
        this.aVLTree = aVLTree;
    }

    public boolean isFull() {
            return state != 'D' && state != 'E';
        }

    @Override
    public String toString() {
            return data + "";
        }

    }


