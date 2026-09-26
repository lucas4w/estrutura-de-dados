package grafos;

import java.util.ArrayList;

public class Vertice {

    private Object valor;
    private ArrayList<Aresta> arestas;

    public Vertice(Object valor) {
        this.valor = valor;
        arestas = new ArrayList<>();
    }

    public Object getValor() {
        return valor;
    }

    public void setValor(Object valor) {
        this.valor = valor;
    }

    public void addAresta(Aresta a) {
        arestas.add(a);
    }

    public ArrayList<Aresta> getArestas() {
        return arestas;
    }
}
