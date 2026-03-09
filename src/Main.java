import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Grafo g = new Grafo();

        System.out.print("Quantos vertices deseja criar? ");
        int qtdVertices = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < qtdVertices; i++) {

            System.out.print("Nome do vertice: ");
            String nome = sc.nextLine();

            Vertice v = new Vertice(nome);
            g.vertices.add(v);
        }

        String continuar = "s";

        while (continuar.equalsIgnoreCase("s")) {

            System.out.print("Nome da aresta: ");
            String nomeAresta = sc.nextLine();

            System.out.print("Indice do vertice 1: ");
            int v1 = sc.nextInt();

            System.out.print("Indice do vertice 2: ");
            int v2 = sc.nextInt();
            sc.nextLine();

            Aresta a = new Aresta(nomeAresta, g.vertices.get(v1), g.vertices.get(v2));
            g.arestas.add(a);

            System.out.print("Deseja adicionar outra aresta? (s/n): ");
            continuar = sc.nextLine();
        }

        System.out.println("\nRepresentacao matematica do grafo:");
        g.mostrarGrafo();

        sc.close();
    }
}