package grafos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Dijkstra {

	private int[] costos;
	private boolean[] visitado;
	private Vertice[] desdeQueVerticeVengo;

	public Dijkstra() {
	}

	public int[] getCostos() {
		return costos;
	}

	public void setCostos(int[] costos) {
		this.costos = costos;
	}

	public boolean[] getVisitado() {
		return visitado;
	}

	public void setVisitado(boolean[] visitado) {
		this.visitado = visitado;
	}

	public Vertice[] getDesdeQueVerticeVengo() {
		return desdeQueVerticeVengo;
	}

	public void inicializarCostos(ListaDeAdyacencia grafo) {

		this.costos = new int[grafo.getCantidadDeVertices()];

		for (int i = 0; i < costos.length; i++) {
			this.costos[i] = Integer.MAX_VALUE;/*infinity ∞ */
		}
	}

	public void aplicarDijkstra(ListaDeAdyacencia grafo, Vertice origen) {

		HeapBinario heap = new HeapBinario();
		NodoHeap actual;
		Vertice verticeActual;
		Vertice verticeAdyacente;
		int peso;
		int nuevoCosto;

		int id;
		List<Arista> vecinos;

		this.inicializarCostos(grafo); /*inicializado en ∞ */
		this.desdeQueVerticeVengo = new Vertice[grafo
				.getCantidadDeVertices()];/*defino el tamaño del arreglo con los vertices guardados para reconstruir el camino*/

		this.visitado = new boolean[grafo.getCantidadDeVertices()];

		this.costos[origen.getId()] = 0;

		heap.insertar(new NodoHeap(origen, 0));/*inserto la raiz con costo 0*/

		while (!heap.estaVacio()) {

			actual = heap.extraerMinimo();/*extraigo el minimo, que ya esta en el tope de la cola de prioridad, heap binario*/
			verticeActual = actual.getVertice();/*del tipo nodoheap necesito el vertice para acceder al id en la lista de adyacencia*/

			if (!visitado[verticeActual.getId()]) {/*si no fue procesado*/

				visitado[verticeActual.getId()] = true;/*marco visitado*/

				vecinos = grafo.getListaDeListaDeAristas()
						.get(verticeActual.getId());/*le decis traeme la lista de adyacentes que esta en el indice quecorresponde al vertice actual*/

				for (Arista aristaActual : vecinos) {

					verticeAdyacente = aristaActual.getDestino();
					peso = aristaActual.getPeso();

					nuevoCosto = this.costos[verticeActual.getId()]
							+ peso;/*el costo de llegar al adyacente, es el costo del vertice actual + el peso de la arista q los une*/

					if (nuevoCosto < this.costos[verticeAdyacente
							.getId()]) {/*si el costo q encontré es menor al que ya tenia el vecino*/

						this.costos[verticeAdyacente.getId()] = nuevoCosto;/*asigno el nuevo costo*/

						desdeQueVerticeVengo[verticeAdyacente.getId()] = verticeActual;/*y guardo desde donde vine*/

						heap.insertar(new NodoHeap(verticeAdyacente, nuevoCosto));/*inserto el nuevo costo al heap*/
					}

				}
			} /*si ya fue visitado, nunca entra al if, y vuelve a iterar*/

		}

	}

	public List<Vertice> reconstruirCamino(Vertice origen, Vertice destino) {

		List<Vertice> camino = new ArrayList<>();

		Vertice actual = destino;

		while (actual != null) {

			camino.add(actual);

			actual = desdeQueVerticeVengo[actual.getId()];
		}

		Collections.reverse(camino);

		return camino;
	}

}
