package bsTree;
import java.util.Random;

public class AvlTest {
	public static void main(String args[]) {	
		Random r = new Random();
		
		AVL avl = new AVL(250);
		int[] elements = new int[30];
		int[] test = {110, 102, 258, 275, 159, 361, 322, 132, 289, 222, 0};
        
		// for (int element : test){
		// 	avl.insert(element);
		// }
        for (int i = 0; i < 10; i++){
            elements[i] = r.nextInt(500);
        }
        for (int element : elements){
            avl.insert(element);
        }
            avl.mostrar();
		
        for (int i = 0; i < 5; i++){
            int removed =  elements[r.nextInt(0,8)];
            System.out.println("=========================== REMOVI O " + removed); 
            avl.remocao(removed);
            avl.mostrar();
        }
		// avl.mostrar();
		// avl.remocao(258);
        //     System.out.println("=========================== REMOVI O loalalao "); 

		// avl.mostrar();

	}
}
//                                    250[1]                                   
//                110[0]                                   322[1]               
//      102[1]               159[0]               275[-1]               361[0]     
//  0[0]               132[0]     222[0]               289[0]   