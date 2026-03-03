public abstract class BinarySearchTree extends BaseBinaryTree implements BSTIF{

	public TNode find(String data) {
		return find(data, this.getRoot());
	}

	private TNode find(String data, TNode node) {
		if(node == null) return null;
		if(node.getData().equals(data)) return node;
		if(node.getData().compareTo(data) > 0) return find(data, node.getLeft());
		return find(data, node.getRight());
	}

	public void insert(String data) {
		insert(data, this.getRoot());
	}

	private void insert(String data, TNode node) {
		if(node == null) this.setRoot(new TNode(data));
		else if(node.getData().compareTo(data) > 0) {
			if(node.getLeft() == null) node.setLeft(new TNode(data));
			else insert(data, node.getLeft());
		}
		else {
			if(node.getRight() == null) node.setRight(new TNode(data));
			else insert(data, node.getRight());
		}
	}

	public void delete(String data) {
		this.setRoot(delete(data, this.getRoot()));
	}

	private TNode delete(String data, TNode node) {
		if(node == null) return null;
		if(node.getData().compareTo(data) < 0) node.setRight(delete(data, node.getRight()));
		else if(node.getData().compareTo(data) > 0) node.setLeft(delete(data, node.getLeft()));
		else if(node.getRight() == null && node.getLeft() == null) node = null;
		else if(node.getLeft() == null) node = node.getRight();
		else if(node.getRight() == null) node = node.getLeft();
		else deleteNodeWithTwoChildren(node);
		return node;
	}

	private void deleteNodeWithTwoChildren(TNode node) {
		TNode suc = getMin(node.getRight());
		node.setData(suc.getData());
		delete(suc.getData(), node.getRight());
	}

	private TNode getMin(TNode node) {
		if(node.getLeft() == null) return node;
		return getMin(node.getLeft());
	}

	public void traverseInOrder() {
		traverseInOrder(this.getRoot());
	}

	private void traverseInOrder(TNode node) {
		if(node == null) return;
		traverseInOrder(node.getLeft());
		System.out.println(node.getData());
		traverseInOrder(node.getRight());
	}

	public int getDepth(TNode node) {
		if(node == null) return 0;
		return Math.max(1 + getDepth(node.getLeft()), 1 + getDepth(node.getRight()));
	}

	public int size(TNode node) {
		if(node == null) return 0;
		return 1 + size(node.getLeft()) + size(node.getRight());
	}

	public boolean checkBalance(TNode node) {
		if(node == null) return true;
		int balance = getRightDepth(node.getRight()) - getLeftDepth(node.getLeft());
		if(balance < -1 || balance > 1) return false;
		return checkBalance(node.getLeft()) && checkBalance(node.getRight());
	}

	private int getRightDepth(TNode node) {
		if(node == null) return 0;
		return Math.max(1 + getDepth(node.getLeft()), 1 + getDepth(node.getRight()));
	}

	private int getLeftDepth(TNode node) {
		if(node == null) return 0;
		return Math.max(1 + getDepth(node.getLeft()), 1 + getDepth(node.getRight()));
	}

	public boolean checkFull() {
		return this.size(this.getRoot()) == Math.pow(2, this.getDepth(this.getRoot()));
	}

	public int countLeafs(TNode node) {
		if(node == null) return 0;
		if(node.getLeft() == null && node.getRight() == null) return 1;
		return countLeafs(node.getLeft()) + countLeafs(node.getRight());
	}
}
