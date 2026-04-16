package bsTree;
import java.util.Random;

public class AvlTest {
	public static void main(String args[]) {	
		Random r = new Random();
		
		AVL avl = new AVL(1);
		//  for (int i = 2; i < 8; i++) {
		//  	avl.insert(i);
		//  }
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
		avl.remocao(18);
		avl.remocao(17);
		avl.mostrar();
//		avl.insert(456);
//		avl.insert(391);
//		 System.out.println(avl.root());
//		avl.actualParenthic(avl.root());
//		avl.mostrar();
	}
}
