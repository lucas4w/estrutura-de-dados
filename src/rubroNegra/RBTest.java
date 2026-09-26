package rubroNegra;
import java.util.Random;

public class RBTest {
    public static void main(String args[]){
        Random r = new Random();
        RB rb = new RB(50);
        int[] elements = new int[30];
        int[] test = {497, 3, 188, 200, 153, 438, 111, 121, 387, 0};
        // for (int i = 0; i < 10; i++){
        //     elements[i] = r.nextInt(500);
        // }
        // for (int element : elements){
        //     rb.insert(element);
        // }
        // rb.mostrar();
        // for (int i = 0; i < 5; i++){
        //     int removed =  elements[r.nextInt(0,8)];
        //     System.out.println("=========================== REMOVI O " + removed); 
        //     rb.remover(removed);
        //     rb.mostrar();
        // }
        rb.insert(80);
        rb.mostrar();
        System.out.println("===============");
        rb.insert(30);
        rb.mostrar();
        System.out.println("===============");
        rb.insert(100);
        rb.mostrar();
        System.out.println("===============");
        rb.insert(130);
        rb.mostrar();
        System.out.println("===============");
        rb.insert(62);
        rb.mostrar();
        System.out.println("===============");
        rb.insert(20);
        rb.mostrar();
        System.out.println("===============");
        rb.insert(5);
        rb.mostrar();
        System.out.println("===============");
        rb.insert(7);
        rb.mostrar();
        System.out.println("===============");
        rb.insert(3);
        rb.mostrar();
        System.out.println("===============");
        rb.insert(25);
        rb.mostrar();
        System.out.println("===============");
        rb.insert(1);
        // rb.insert(2);
        
        rb.remover(62);
        rb.remover(130);
        rb.remover(25);
        rb.remover(80);
        rb.remover(30);

        rb.mostrar();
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