package rubroNegra;
import java.util.Random;

public class RBTest {
    public static void main(String args[]){
        Random r = new Random();
        RB rb = new RB(250);
        int[] elements = new int[30];
        int[] test = {497, 3, 188, 200, 153, 438, 111, 121, 387, 0};
        for (int i = 0; i < 10; i++){
            elements[i] = r.nextInt(500);
        }
        for (int element : elements){
            rb.insert(element);
        }
        rb.mostrar();
        for (int i = 0; i < 5; i++){
            int removed =  elements[r.nextInt(0,8)];
            System.out.println("=========================== REMOVI O " + removed); 
            rb.remover(removed);
            rb.mostrar();
        }
        
        // for (int element : test){
        //     rb.insert(element);
        // }
        // rb.remover(188);
        // rb.remover(497); 
        // rb.mostrar();
        // rb.remover(121); 
        // // rb.mostrar();
        // rb.remover(438);
        // rb.mostrar();

        // rb.insert(35);
        // rb.insert(75);
        // rb.insert(25);
        // rb.insert(45);
        // rb.insert(65);
        // // rb.insert(85);
        // rb.insert(15);
        // rb.insert(60);
        // rb.mostrar();
        // rb.remover(255);

        // rb.mostrar();
        // rb.remover(287);
        // rb.remover(250);
        // rb.remover(65);
        // rb.mostrar();
    }
}

// 497, 3, 188, 200, 153, 438, 111, 121, 387, 0
// 188, 497, 121, 438