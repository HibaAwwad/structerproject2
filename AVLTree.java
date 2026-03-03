import javafx.scene.control.Label;

import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;

public class AVLTree extends BaseBinaryTree {

	public TNode find(String data) {
		return find(data, this.getRoot());
	}

	private TNode find(String data, TNode node) {
		if (node == null) return null;
		int compareResult = data.compareTo(node.getData());
		if (compareResult == 0) return node;
		if (compareResult < 0) return find(data, node.getLeft());
		return find(data, node.getRight());
	}


	public void updateHeight(TNode node) {
		if (node == null) return;
		node.setHeight(getDepth(node) - 1);
	}

	public int getDepth(TNode node) {
		if (node == null) return 0;
		return Math.max(1 + getDepth(node.getLeft()), 1 + getDepth(node.getRight()));
	}

	private TNode rotateToRight(TNode node) {
		TNode leftChild = node.getLeft();
		if (leftChild != null) {
			node.setLeft(leftChild.getRight());
			leftChild.setRight(node);
		}
		updateHeight(node);
		updateHeight(leftChild);
		return leftChild;
	}

	private TNode rotateToLeft(TNode node) {
		TNode rightChild = node.getRight();
		if (rightChild != null) {
			node.setRight(rightChild.getLeft());
			rightChild.setLeft(node);
		}
		updateHeight(node);
		updateHeight(rightChild);
		return rightChild;
	}

	public int getHeight(TNode node) {
		return node == null ? -1 : node.getHeight();
	}

	public int Balance(TNode node) {
		if (node == null) return 0;
		return getHeight(node.getLeft()) - getHeight(node.getRight());
	}

	public int balance(TNode node) {
		if (node == null) return 0;
		return getHeight(node.getLeft()) - getHeight(node.getRight());
	}

	public void insert(String data) {
		this.setRoot(insert(this.getRoot(), data));
	}

	public TNode insert(TNode node, String data) {
		if (node == null) return new TNode(data);
		int compareResult = data.compareTo(node.getData());
		if (compareResult < 0) node.setLeft(insert(node.getLeft(), data));
		else if (compareResult > 0) node.setRight(insert(node.getRight(), data));
		else return node;
		updateHeight(node);
		int bf = balance(node);
		if (bf > 1) {
			if (balance(node.getLeft()) >= 0) return rotateToRight(node);
			else {
				node.setLeft(rotateToLeft(node.getLeft()));
				return rotateToRight(node);
			}
		} else if (bf < -1) {
			if (balance(node.getRight()) <= 0) {
				return rotateToLeft(node);
			} else {
				node.setRight(rotateToRight(node.getRight()));
				return rotateToLeft(node);
			}
		} else return node;
	}

	public void traverseInOrder() {
		traverseInOrder(this.getRoot());
	}

	private void traverseInOrder(TNode node) {
		if (node == null) return;
		traverseInOrder(node.getLeft());
		System.out.print(node.getData() + " ");
		traverseInOrder(node.getRight());
	}

	public void delete(String data) {
		this.setRoot(delete(data, this.getRoot()));
	}

	private TNode delete(String data, TNode node) {
		if (node == null) return null;
		int compareResult = data.compareTo(node.getData());
		if (compareResult < 0) node.setLeft(delete(data, node.getLeft()));
		else if (compareResult > 0) node.setRight(delete(data, node.getRight()));
		else if (node.getRight() == null && node.getLeft() == null) node = null;
		else if (node.getLeft() == null) node = node.getRight();
		else if (node.getRight() == null) node = node.getLeft();
		else deleteNodeWithTwoChildren(node);
		updateHeight(node);
		int bf = balance(node);
		if (bf > 1) {
			if (balance(node.getLeft()) >= 0) return rotateToRight(node);
			else {
				node.setLeft(rotateToLeft(node.getLeft()));
				return rotateToRight(node);
			}
		} else if (bf < -1) {
			if (balance(node.getRight()) <= 0) {
				return rotateToLeft(node);
			} else {
				node.setRight(rotateToRight(node.getRight()));
				return rotateToLeft(node);
			}
		} else return node;
	}

	private void deleteNodeWithTwoChildren(TNode node) {
		TNode suc = getMin(node.getRight());
		node.setData(suc.getData());
		delete(suc.getData(), node.getRight());
	}

	private TNode getMin(TNode node) {
		if (node.getLeft() == null) return node;
		return getMin(node.getLeft());
	}

	public void readMartyr() throws IOException {
		try (DataInputStream input = new DataInputStream(new FileInputStream("data.csv"))) {
			input.readLine();
			String line = input.readLine();
			while (line != null) {
				if (line.split(",") == null) {
					line = " ";
				} else {
					String[] martyrList = line.split(",");
					Martyr martyr = new Martyr(martyrList[0], martyrList[1], martyrList[2], martyrList[3], martyrList[4], martyrList[5]);
					this.insertIfNotExists(martyrList[0],martyrList[3],martyrList[4]);
					line = input.readLine();

				}
			}
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public void insertIfNotExists(String data1, String data2, String data3) {
		if (find(data1) == null && find(data2) == null && find(data3) == null) {
			insert(data1);
			insert(data2);
			insert(data3);
		}
	}
	public boolean existsNode(String value) {
		return find(value) != null;
	}
	public void updateNode(String oldValue, String newValue) {
		setRoot(updateNode(getRoot(), oldValue, newValue));
	}

	private TNode updateNode(TNode node, String oldValue, String newValue) {
		if (node == null) {
			return null;
		}
		int compareTo = oldValue.compareToIgnoreCase(node.getData());
		if (compareTo < 0) {
			node.setLeft(updateNode(node.getLeft(), oldValue, newValue));
		} else if (compareTo > 0) {
			node.setRight(updateNode(node.getRight(), oldValue, newValue));
		} else {

			node.setData(newValue);
		}


		updateHeight(node);


		int balanceFactor = balance(node);


		if (balanceFactor > 1) {
			if (balance(node.getLeft()) >= 0) {
				return rotateToRight(node);
			} else {
				node.setLeft(rotateToLeft(node.getLeft()));
				return rotateToRight(node);
			}
		} else if (balanceFactor < -1) {
			if (balance(node.getRight()) <= 0) {
				return rotateToLeft(node);
			} else {
				node.setRight(rotateToRight(node.getRight()));
				return rotateToLeft(node);
			}
		}

		return node;
	}

	public  Stack insertDToStack(Label node) {
		Stack stack = new Stack();
		if (node == null)
			return stack;
		traverseInOrder();
		return stack;
	}


	private void traverseInOrderRecursive(TNode node) {
		if (node == null) return;
		traverseInOrderRecursive(node.getLeft());
		System.out.println(node.getData());
		traverseInOrderRecursive(node.getRight());
	}
}
