package heap;
import java.util.Random;

public class TesteHeap {
	public static void main(String[] args) {
		Random r = new Random();
		HeapArray ha = new HeapArray(21);
		ha.insert(2);	
		ha.insert(23);
		ha.insert(45);
		ha.insert(231);
		ha.insert(1);
		ha.insert(34);
		ha.insert(77);
		ha.insert(85);
		ha.insert(13);
		ha.insert(7);
		int[] sorted = ha.HeapSort();
		for (int i = 0; i < sorted.length;i++) {
			System.out.print(sorted[i] + " ");
		}
	}	
	public static void print(Node no) {
		System.out.println(no.getKey() + " Tem como filhos:");
		System.out.println(no.getLeft_child().getKey() + " L   R " +no.getRight_child().getKey());
	}
	
	private static void downHeap(int index,int[] arr,int length) {
		int left = (2*index)+1;
		int right = (2*index)+2;
		int smallest = index;
		
		if (left < length && arr[left] < arr[smallest])
			smallest = left;
		
		if (right < length && arr[right] < arr[smallest])
			smallest = right;
		
		if (smallest != index) {
			swapKeys(index,smallest,arr);
			downHeap(smallest,arr,length);
		}
	}
	private static void heapify(int[] arr, int length) {
	    int i = (length / 2) - 1;
	    while (i >= 0) {
	        downHeap(i, arr, length);
	        i--;
	    }
	}
	
	private static void swapKeys(int i, int k,int[] arr) {
		 int aux = arr[k];
		 arr[k] = arr[i];
		 arr[i] = aux;
	 }
}
