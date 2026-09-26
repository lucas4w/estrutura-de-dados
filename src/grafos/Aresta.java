package grafos;

public class Aresta {

    private Vertice origem;
    private Vertice destino;
    private Object custo;
    private Boolean direcionada;

    public Aresta(
        Object custo,
        Vertice origem,
        Vertice destino,
        Boolean direcionado
    ) {
        this.custo = custo;
        this.origem = origem;
        this.destino = destino;
        this.direcionada = direcionado;
    }

    public Aresta(Object custo, Vertice origem, Vertice destino) {
        this.custo = custo;
        this.origem = origem;
        this.destino = destino;
        this.direcionada = false;
    }

    public Object getCusto() {
        return custo;
    }

    public void setCusto(Object custo) {
        this.custo = custo;
    }

    public Vertice getOrigem() {
        return origem;
    }

    public void setOrigem(Vertice origem) {
        this.origem = origem;
    }

    public Vertice getDestino() {
        return destino;
    }

    public void setDestino(Vertice destino) {
        this.destino = destino;
    }

    public boolean isDirecionada() {
        return direcionada;
    }
}
