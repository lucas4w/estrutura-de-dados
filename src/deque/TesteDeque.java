package deque;

public class TesteDeque {
	public static void main(String[] args) {
		Deque deque = new Deque();
		deque.inserirFim(1);
		System.out.println(deque.first());
		System.out.println(deque.last());
		deque.inserirInicio(2);
		System.out.println(deque.first());
		System.out.println(deque.last());
		deque.inserirFim(3);
		System.out.println(deque.first());
		System.out.println(deque.last());
//		deque.inserirInicio(5);
//		deque.inserirFim(3);
//		deque.listar();
	}
}
