package grafos;

public class NodoHeap {
	
	private Vertice vertice;
	private int distancia;

	public NodoHeap(Vertice vertice, int distancia) {/*necesito esta estructura para meter en el heap*/
		this.vertice = vertice;
		this.distancia = distancia;
	}

	public Vertice getVertice() {
		return vertice;
	}

	public int getDistancia() {
		return distancia;
	}
}
