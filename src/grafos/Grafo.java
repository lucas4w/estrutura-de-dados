package grafos;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

public class Grafo {

    private ArrayList<Vertice> vertices;

    public Grafo() {
        vertices = new ArrayList<>();
    }

    public void addVertice(Object valor) {
        Vertice e = new Vertice(valor);
        vertices.add(e);
    }

    public ArrayList<Vertice> getVertices() {
        return vertices;
    }

    public List<Vertice> bfs(Vertice inicio) {
        List<Vertice> visitados = new ArrayList<>();
        Set<Vertice> marcados = new HashSet<>();
        Queue<Vertice> fila = new LinkedList<>();

        marcados.add(inicio);
        fila.add(inicio);

        while (!fila.isEmpty()) {
            Vertice v = fila.poll();
            visitados.add(v);

            for (Aresta a : v.getArestas()) {
                Vertice w = oposto(v, a);
                if (w != null && !marcados.contains(w)) {
                    marcados.add(w);
                    fila.add(w);
                }
            }
        }
        return visitados;
    }

    // DFS recursivo - retorna a ordem de visita
    public List<Vertice> dfs(Vertice inicio) {
        List<Vertice> visitados = new ArrayList<>();
        Set<Vertice> marcados = new HashSet<>();
        dfsAux(inicio, marcados, visitados);
        return visitados;
    }

    private void dfsAux(
        Vertice v,
        Set<Vertice> marcados,
        List<Vertice> visitados
    ) {
        marcados.add(v);
        visitados.add(v);

        for (Aresta a : v.getArestas()) {
            Vertice w = oposto(v, a);
            if (w != null && !marcados.contains(w)) {
                dfsAux(w, marcados, visitados);
            }
        }
    }

    public Vertice[] finalVertices(Aresta a) {
        return new Vertice[] { a.getOrigem(), a.getDestino() };
    }

    public boolean ehAdjacente(Vertice v, Vertice w) {
        for (Aresta a : v.getArestas()) {
            if (
                a.getDestino().equals(w) || a.getOrigem().equals(w)
            ) return true;
        }
        return false;
    }

    public void addAresta(
        int destino,
        int origem,
        Object valor,
        boolean ehDirecionada
    ) {
        Vertice verticeOrigem = vertices.get(origem);
        Vertice verticeDestino = vertices.get(destino);

        Aresta a = new Aresta(
            valor,
            verticeOrigem,
            verticeDestino,
            ehDirecionada
        );
        verticeOrigem.addAresta(a);

        if (!ehDirecionada) {
            Aresta b = new Aresta(valor, verticeDestino, verticeOrigem, false);
            verticeDestino.addAresta(b);
        }
    }

    public Vertice oposto(Vertice v, Aresta e) {
        if (e.getOrigem().equals(v)) return e.getDestino();
        else if (e.getDestino().equals(v)) return e.getOrigem();
        else return null;
    }

    public void substituirVertice(Vertice v, Object valor) {
        v.setValor(valor);
    }

    public void substituirAresta(Aresta v, Object valor) {
        v.setCusto(valor);
    }

    public Object removerVertice(Vertice v) {
        for (Vertice vertice : vertices) {
            ArrayList<Aresta> arestasParaRemover = new ArrayList<>();

            for (Aresta a : vertice.getArestas()) {
                if (a.getOrigem().equals(v) || a.getDestino().equals(v)) {
                    arestasParaRemover.add(a);
                }
            }
            vertice.getArestas().removeAll(arestasParaRemover);
        }
        vertices.remove(v);

        return v.getValor();
    }

    public Object removerAresta(Vertice origem, Vertice destino) {
        Aresta a = null;

        for (Aresta aresta : origem.getArestas()) {
            if (aresta.getDestino().equals(destino)) {
                a = aresta;
                break;
            }
        }
        if (a != null) {
            origem.getArestas().remove(a);
            destino.getArestas().remove(a);
            return a.getCusto();
        }
        return null;
    }
}
