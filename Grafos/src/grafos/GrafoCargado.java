package grafos;

public class GrafoCargado {

    private ListaDeAdyacencia grafo;
    private Vertice[] vertices;

    public GrafoCargado(ListaDeAdyacencia grafo, Vertice[] vertices) {/*necesito una clase que tenga como atributos una lista de adyacencia y un arreglo de vertices*/
        this.grafo = grafo;
        this.vertices = vertices;
    }

    public ListaDeAdyacencia getGrafo() {
        return grafo;
    }

    public Vertice[] getVertices() {
        return vertices;
    }

    public void setGrafo(ListaDeAdyacencia grafo) {
		this.grafo = grafo;
	}

    public void setVertices(Vertice[] vertices) {
		this.vertices = vertices;
	}
    

}