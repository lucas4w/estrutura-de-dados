package bsTree;
import java.util.Random;

public class RBTest {
    public static void main(String args[]){
        Random r = new Random();
        RB rb = new RB(55);
        // for (int i = 1; i < 9; i++){
            // rb.insert(r.nextInt(25));
        // }
        rb.insert(35);
        rb.insert(75);
        rb.insert(25);
        rb.insert(45);
        // rb.insert(65);
        rb.insert(85);
        rb.insert(15);
        rb.insert(60);

        rb.insert(75);
        // rb.insert(56);
        rb.insert(558);
        rb.mostrar();
        rb.remocao(85);
        rb.mostrar();
    }
}

// se o no a ser removido tiver dois filhos e for negro nao precisa fazer nada.
// talvez, ao cair na situaçao 3, basta chega se o  z1