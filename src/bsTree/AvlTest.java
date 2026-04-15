package bsTree;
import java.util.Random;

public class AvlTest {
	public static void main(String args[]) {	
		Random r = new Random();
		
		RealAVL avl = new RealAVL(10);
//		 for (int i = 0; i < 10; i++) {
//		 	avl.insert(r.nextInt(500));
//		 }
		avl.insert(8);
		avl.insert(9);
		avl.insert(15);
		avl.insert(18);
		avl.insert(21);
		avl.insert(3);
		avl.insert(2);
		avl.insert(16);
		avl.insert(17);
		avl.insert(22);
//		avl.insert(24);
		avl.mostrar();
		System.out.println("-----");
		avl.remocao(17);
		avl.mostrar();
		avl.actualParenthic(avl.root());
//		avl.insert(456);
//		avl.insert(391);
//		 System.out.println(avl.root());
//		avl.actualParenthic(avl.root());
//		avl.mostrar();
	}
}
