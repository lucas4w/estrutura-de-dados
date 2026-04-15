package bsTree;

public class Node {
	private	Object element;
	private Node pai;
	private Node left_child;
	private Node right_child;
	private int height;
	private int bf;
	
	public Node(Object o, Node pai) {
		this.element = o;
		this.pai = pai;
		setLeft_child(null);
		setRight_child(null);
		this.height = 1;
		this.bf = 0;
	}
	
	public void removeRightChild() {
		right_child = null;
	}

	public int getHeight(){
		return this.height;
	}

	public void setHeight(int height){
		this.height = height;
	}
	
	public int getBf(){
		return this.bf;
	}

	public void setBf(int bf){
		this.bf = bf;
	}
	

	public int childCount() {
		int count = 0;
		if (this.getRight_child() != null)
			count ++;
		if (this.getLeft_child() != null)
			count++;
		return count;
	}
	
	public void removeLeftChild() {
		left_child = null;
	}

	public Node getLeft_child() {
		return left_child;
	}

	public void setLeft_child(Node left_child) {
		this.left_child = left_child;
	}

	public Node getPai() {
		return pai;
	}

	public boolean isExternal(Node v) {
		return v.getLeft_child() == null && v.getRight_child() == null;
	}
	
	public boolean isInternal(Node v) {
		return v.getLeft_child() != null || v.getRight_child() != null;
	}
	
	public void setPai(Node pai) {
		this.pai = pai;
	}

	public Object getElement() {
		return element;
	}

	public void setElement(Object element) {
		this.element = element;
	}

	public Node getRight_child() {
		return right_child;
	}

	public void setRight_child(Node right_child) {
		this.right_child = right_child;
	}
	
	@Override
	public String toString(){
		String valorPai = (pai != null) ? String.valueOf(pai.getElement()) : "null";
		String valorLeft = (left_child != null) ? String.valueOf(left_child.getElement()) : "null";
		String valorRight = (right_child != null) ? String.valueOf(right_child.getElement()) : "null";
		return "Nó com valor: "+ element+ " filho esquerdo: " + valorLeft + " filho direito: " + valorRight + " pai: " + valorPai + " BF: " +  bf;
	}
}