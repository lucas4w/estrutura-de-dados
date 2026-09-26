package grafos;

public class Teste {
    public static void main(String[] args) {
        Grafo g = new Grafo();
        g.addVertice("A"); // 0
        g.addVertice("B"); // 1
        g.addVertice("C"); // 2
        g.addVertice("D"); // 3
        g.addVertice("E"); // 4

        g.addAresta(1, 0, 1, false); // A-B
        g.addAresta(2, 0, 1, false); // A-C
        g.addAresta(3, 1, 1, false); // B-D
        g.addAresta(4, 2, 1, false); // C-E

        Vertice inicio = g.getVertices().get(0); // A

        System.out.println("DFS:");
        for (Vertice v : g.dfs(inicio)) {
            System.out.println(v.getValor());
        }

        System.out.println("BFS:");
        for (Vertice v : g.bfs(inicio)) {
            System.out.println(v.getValor());
        }
    }
}
