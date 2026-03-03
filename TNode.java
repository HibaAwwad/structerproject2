public class TNode implements Comparable<TNode>{
	private TNode left, right;
	private String data;
	private int height;

	public TNode(String data) {
		this.data = data;
	}
	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}


	public TNode getLeft() {
		return left;
	}

	public void setLeft(TNode left) {
		this.left = left;
	}

	public TNode getRight() {
		return right;
	}

	public void setRight(TNode right) {
		this.right = right;
	}

	public int compareTo(TNode node) {
		return this.data.compareTo(node.getData());
	}
	public int getHeight() {
		return height;
	}

	public void setHeight(int height) {
		this.height = height;
	}

}