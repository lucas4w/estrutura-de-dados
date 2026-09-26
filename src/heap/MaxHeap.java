package heap;

public class MaxHeap {
    private int[] heap;
    private int size;

    public MaxHeap(int capacidade) {
        heap = new int[capacidade];
        size = 0;
    }

    public void insert(int value) {
        if (heap.length == size) {
            System.out.println("Cheio");
            return;
        }
        heap[size] = value;
        upHeap(size);
        size++;
    }

    public int removeMax() { // Renomeado para removeMax
        if (isEmpty())
            return -1;
        int max = heap[0];
        size--;
        swapKeys(0, size);
        downHeap(0);
        return max;
    }

    private void downHeap(int index) {
        int left = get_LeftChild(index);
        int right = get_RightChild(index);
        int largest = index; // Renomeado para refletir o max-heap

        if (left < size && heap[left] > heap[largest]) // Alterado para >
            largest = left;

        if (right < size && heap[right] > heap[largest]) // Alterado para >
            largest = right;

        if (largest != index) {
            swapKeys(index, largest);
            downHeap(largest);
        }
    }
    
    public int[] HeapSort() {
    	int[]copy = heap.clone();
    	int[] aux = new int[heap.length];
    	int backup = size;
    	int i = backup-1;
    	while (!isEmpty()) {
    		aux[i] = removeMax();
    		i--;
    	}
    	heap = copy;
    	return aux;
    }

    private void upHeap(int index) {
        while (index > 0 && heap[getPai(index)] < heap[index]) { // Alterado para <
            swapKeys(index, getPai(index));
            index = getPai(index);
        }
    }

    private void swapKeys(int i, int k) {
        int aux = heap[k];
        heap[k] = heap[i];
        heap[i] = aux;
    }

    public int max() { // Renomeado para max
        if (isEmpty())
            return -1;
        return heap[0];
    }

    public void mostrar() {
        for (int i = 0; i < size; i++) {
            System.out.print(heap[i] + " ");
        }
        System.out.println();
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int getPai(int i) {
        return (i - 1) / 2;
    }

    public int get_LeftChild(int i) {
        return (2 * i) + 1;
    }

    public int get_RightChild(int i) {
        return (2 * i) + 2;
    }

    public int size() {
        return size;
    }
}