import java.util.ArrayList;

public class Grafo {

    ArrayList<Vertice> vertices = new ArrayList<>();
    ArrayList<Aresta> arestas = new ArrayList<>();

    public void mostrarGrafo() {

        System.out.print("V = {");

        for (int i = 0; i < vertices.size(); i++) {
            System.out.print(vertices.get(i).nome);

            if (i < vertices.size() - 1) {
                System.out.print(",");
            }
        }

        System.out.println("}");

        System.out.print("A = {");

        for (int i = 0; i < arestas.size(); i++) {
            Aresta a = arestas.get(i);

            System.out.print("(" + a.v1.nome + "," + a.v2.nome + ")");

            if (i < arestas.size() - 1) {
                System.out.print(",");
            }
        }

        System.out.println("}");

        System.out.println("G = (V,A)");
    }

}

