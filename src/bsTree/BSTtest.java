package bsTree;
import java.util.Random;

public class BSTtest {
	public static void main(String[] args) {
		AVLtree tree = new AVLtree(1);
		Random r = new Random();
		// for (int i = 0; i < 15; i++) {
		// 	tree.inserirAVL(r.nextInt(10));
		// }

		tree.inserirAVL(0);
		tree.inserirAVL(5);
		tree.inserirAVL(4);
		tree.inserirAVL(2);
		// tree.inserirAVL(3);

		
		// tree.inserirAVL(14);
		// tree.inserirAVL(4);
		// tree.inserirAVL(5);
		// tree.inserirAVL(1);
		// tree.inserirAVL(13);

		// for (int i = -15; i < 0; i++) {
		// 	// tree.inserirAVL(i);
		// 	System.out.print(" " + i + " ");
		// }
		tree.actualParenthic(tree.root());
	}
}