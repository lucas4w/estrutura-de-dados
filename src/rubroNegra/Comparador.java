package rubroNegra;

public class Comparador {
    
    Comparador(){}

    public int comparar(Object a, Object b){
        if ((int) a > (int) b){
            return -1;
        }
        else {
            return 1;
        }
    }
}