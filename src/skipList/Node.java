package skipList;

public class Node {
	int value;
	int key;
	Node up;
	Node down;
	Node next;
	Node prev;
	
	public Node(int v, int k) {
		this.value = v;
		this.key = k;
		up = null;
		down = null;
		next = null;
		prev = null;
	}
	
}
