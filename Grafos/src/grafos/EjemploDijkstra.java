package grafos;

import java.util.List;

public class EjemploDijkstra {

    private ListaDeAdyacencia grafo;
    private Vertice[] vertices;

    public EjemploDijkstra() {

        LectorGrafo lector = new LectorGrafo();
        GrafoCargado datos = lector.cargar("vertices.in", "aristas.in");

        this.grafo = datos.getGrafo();
        this.vertices = datos.getVertices();
    }

    public Vertice buscarVertice(String nombre) {

        for (Vertice vertice : vertices) {

            if (vertice.getNombreDeLaEstacion().equalsIgnoreCase(nombre)) {
                return vertice;
            }
        }

        return null;
    }

    public void mostrarCaso(String persona, String nombreOrigen, String nombreDestino) {

        Vertice origen = buscarVertice(nombreOrigen);
        Vertice destino = buscarVertice(nombreDestino);

        if (origen == null || destino == null) {
            System.out.println("No se encontró origen o destino para " + persona);
            return;
        }

        List<Vertice> camino = ejecutarCaso(origen, destino);

        mostrarRecorrido(persona + " CON DIJKSTRA", origen, destino, camino);
    }

    public int calcularCostoCamino(List<Vertice> camino) {

        int costoTotal = 0;

        for (int i = 0; i < camino.size() - 1; i++) {
            costoTotal += buscarCosto(camino.get(i), camino.get(i + 1));
        }

        return costoTotal;
    }
    
    public int buscarCosto(Vertice origen, Vertice destino) {

        List<Arista> aristas = grafo.getLista().get(origen.getId());

        for (Arista arista : aristas) {

            if (arista.getDestino().getId() == destino.getId()) {
                return arista.getPeso();
            }
        }

        return 0;
    }

    public List<Vertice> ejecutarCaso(Vertice origen, Vertice destino) {

        Dijkstra dijkstra = new Dijkstra();

        dijkstra.aplicarDijkstra(grafo, origen);

        return dijkstra.reconstruirCamino(origen, destino);
    }

    public void mostrarRecorrido(String titulo, Vertice origen, Vertice destino, List<Vertice> camino) {

        System.out.println();
        System.out.println("--------------------------------------");
        System.out.println(titulo);
        System.out.println("Origen: " + origen.getNombreDeLaEstacion());
        System.out.println("Destino: " + destino.getNombreDeLaEstacion());
        System.out.println("--------------------------------------");

        for (int i = 0; i < camino.size(); i++) {

            System.out.print(camino.get(i).getNombreDeLaEstacion());

            if (i < camino.size() - 1) {

                int costo = buscarCosto(camino.get(i), camino.get(i + 1));

                System.out.print(" --[" + costo + "]--> ");
            }
        }

        System.out.println();
        System.out.println("Costo total: " + calcularCostoCamino(camino));
    }


    public void mostrarPrim(String nombreInicio) {

        Vertice inicio = buscarVertice(nombreInicio);

        if (inicio == null) {
            System.out.println("No se encontró la estación inicial para Prim.");
            return;
        }

        ArbolRecubridorMinimo prim = new ArbolRecubridorMinimo();

        List<Arista> arbol = prim.aplicarPrim(this.grafo, inicio);

        int costoTotal = 0;

        System.out.println();
        System.out.println("ARBOL RECUBRIDOR MINIMO - PRIM");

        for (Arista actual : arbol) {
            System.out.println(actual.getOrigen().getNombreDeLaEstacion()
                    + " --[" + actual.getPeso() + "]--> "
                    + actual.getDestino().getNombreDeLaEstacion());

            costoTotal += actual.getPeso();
        }

        System.out.println("Costo total: " + costoTotal);
    }

    public static void main(String[] args) {

        EjemploDijkstra ejemploDijkstra = new EjemploDijkstra();

        ejemploDijkstra.mostrarCaso("Mario", "Casa Mario", "Trabajo Mario");
        ejemploDijkstra.mostrarCaso("Sofia", "Casa Sofia", "Box Crossfit");
        ejemploDijkstra.mostrarCaso("Marcelo", "Casa Marcelo", "Pena Folklorica");
        ejemploDijkstra.mostrarCaso("Gonzalo", "Casa Gonzalo", "Escuela Gonzalo");

        ejemploDijkstra.mostrarPrim("Moreno");
    }
}
