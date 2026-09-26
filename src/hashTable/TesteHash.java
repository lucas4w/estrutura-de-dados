package hashTable;

public class TesteHash {

	public static void main(String[] args) {
		HashTable hashtable = new HashTable(10);
		hashtable.insert(1,"a");
		hashtable.insert(7,"a");
		hashtable.insert(5,"a");
		hashtable.insert(23,"a");
		hashtable.display();
	}

}
