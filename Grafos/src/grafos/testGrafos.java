package grafos;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

public class testGrafos {

	@Test
	public void debeExtraerEnOrdenCreciente() {

		HeapBinario heap = new HeapBinario();

		Vertice merlo = new Vertice(0,"Merlo", TipoVertice.ESTACION);
		Vertice moreno = new Vertice(1,"Moreno", TipoVertice.ESTACION);
		Vertice pasoDelRey = new Vertice(2,"Paso del Rey", TipoVertice.ESTACION);
		Vertice ituzaingo = new Vertice(3,"Ituzaingo", TipoVertice.ESTACION);
		Vertice castelar = new Vertice(4,"Castelar", TipoVertice.ESTACION);

		heap.insertar(new NodoHeap(merlo, 7));
		heap.insertar(new NodoHeap(moreno, 4));
		heap.insertar(new NodoHeap(pasoDelRey, 2));
		heap.insertar(new NodoHeap(ituzaingo, 8));
		heap.insertar(new NodoHeap(castelar, 3));

		assertEquals(2, heap.extraerMinimo().getDistancia());
		assertEquals(3, heap.extraerMinimo().getDistancia());
		assertEquals(4, heap.extraerMinimo().getDistancia());
		assertEquals(7, heap.extraerMinimo().getDistancia());
		assertEquals(8, heap.extraerMinimo().getDistancia());
	}

	@Test
	public void insertarDebeSubirElMinimoALaRaiz() {

		HeapBinario heap = new HeapBinario();

		Vertice merlo = new Vertice(0,"Merlo", TipoVertice.ESTACION);
		Vertice moreno = new Vertice(1,"Moreno", TipoVertice.ESTACION);
		Vertice pasoDelRey = new Vertice(2,"Paso del Rey", TipoVertice.ESTACION);

		heap.insertar(new NodoHeap(merlo, 7));
		heap.insertar(new NodoHeap(moreno, 4));
		heap.insertar(new NodoHeap(pasoDelRey, 2));

		assertEquals(2, heap.getHeap().get(0).getDistancia());
	}

	@Test
	public void insertarDebeReordenarElHeap() {

		HeapBinario heap = new HeapBinario();

		Vertice merlo = new Vertice(0,"Merlo", TipoVertice.ESTACION);
		Vertice pasoDelRey = new Vertice(1,"Paso del rey", TipoVertice.ESTACION);
		Vertice moreno = new Vertice(2,"Moron", TipoVertice.ESTACION);
		Vertice haedo = new Vertice(3,"Haedo", TipoVertice.ESTACION);

		heap.insertar(new NodoHeap(merlo, 10));
		heap.insertar(new NodoHeap(pasoDelRey, 8));
		heap.insertar(new NodoHeap(moreno, 6));
		heap.insertar(new NodoHeap(haedo, 1));

		assertEquals(1, heap.getHeap().get(0).getDistancia());
	}

	@Test
	public void insertarYExtraerDebenMantenerOrden() {

		HeapBinario heap = new HeapBinario();

		heap.insertar(new NodoHeap(new Vertice(0, "Merlo", TipoVertice.ESTACION), 15));

		heap.insertar(new NodoHeap(new Vertice(1,"Moreno", TipoVertice.ESTACION), 3));

		heap.insertar(new NodoHeap(new Vertice(2,"Castelar", TipoVertice.ESTACION), 9));

		assertEquals(3, heap.extraerMinimo().getDistancia());
	}

	@Test
	public void heapDebeQuedarVacioLuegoDeExtraerTodo() {

		HeapBinario heap = new HeapBinario();

		heap.insertar(new NodoHeap(new Vertice(0,"Merlo", TipoVertice.ESTACION), 10));

		heap.insertar(new NodoHeap(new Vertice(1,"Moreno", TipoVertice.ESTACION), 5));

		heap.extraerMinimo();
		heap.extraerMinimo();

		assertTrue(heap.estaVacio());
	}
	
	@Test
	public void dijkstraDebeEncontrarElCaminoMasCorto() {

	    ListaDeAdyacencia grafo = new ListaDeAdyacencia(3);

	    Vertice merlo = new Vertice(0, "Merlo", TipoVertice.ESTACION);
	    Vertice moreno = new Vertice(1, "Moreno", TipoVertice.ESTACION);
	    Vertice castelar = new Vertice(2, "Castelar", TipoVertice.ESTACION);

	    grafo.agregarArista(new Arista(merlo, moreno, 4));

	    grafo.agregarArista(new Arista(merlo, castelar, 1));

	    grafo.agregarArista(new Arista(castelar, moreno, 2));

	    Dijkstra dijkstra = new Dijkstra();

	    dijkstra.aplicarDijkstra(grafo, merlo);

	    assertEquals(0, dijkstra.getCostos()[merlo.getId()]);

	    assertEquals(1, dijkstra.getCostos()[castelar.getId()]);

	    assertEquals(3, dijkstra.getCostos()[moreno.getId()]);
	}
	
	@Test
	public void verticesInalcanzablesDebenQuedarEnInfinito() {

	    ListaDeAdyacencia grafo = new ListaDeAdyacencia(3);

	    Vertice merlo = new Vertice(0, "Merlo", TipoVertice.ESTACION);
	    Vertice moreno = new Vertice(1, "Moreno", TipoVertice.ESTACION);
	    Vertice castelar = new Vertice(2, "Castelar", TipoVertice.ESTACION);

	    grafo.agregarArista(new Arista(merlo, moreno, 5));

	    Dijkstra dijkstra = new Dijkstra();

	    dijkstra.aplicarDijkstra(grafo, merlo);

	    assertEquals(0, dijkstra.getCostos()[merlo.getId()]);

	    assertEquals(5, dijkstra.getCostos()[moreno.getId()]);

	    assertEquals(Integer.MAX_VALUE,
	                 dijkstra.getCostos()[castelar.getId()]);
	}
	@Test
	public void dijkstraCalculaCostoMinimo() {

	    Vertice merlo = new Vertice(0, "Merlo", TipoVertice.ESTACION);
	    Vertice castelar = new Vertice(1, "Castelar", TipoVertice.ESTACION);
	    Vertice moreno = new Vertice(2, "Moreno", TipoVertice.ESTACION);

	    ListaDeAdyacencia grafo = new ListaDeAdyacencia(3);

	    grafo.agregarArista(new Arista(merlo, castelar, 2));
	    grafo.agregarArista(new Arista(castelar, moreno, 3));
	    grafo.agregarArista(new Arista(merlo, moreno, 10));

	    Dijkstra dijkstra = new Dijkstra();
	    dijkstra.aplicarDijkstra(grafo, merlo);

	    assertEquals(5, dijkstra.getCostos()[moreno.getId()]);/*de merlo a moreno el camino mas corto es 5, esta bien*/
	}
	@Test
	public void reconstruyeCaminoCorrecto() {

	    Vertice merlo = new Vertice(0, "Merlo", TipoVertice.ESTACION);
	    Vertice castelar = new Vertice(1, "Castelar", TipoVertice.ESTACION);
	    Vertice moreno = new Vertice(2, "Moreno", TipoVertice.ESTACION);

	    ListaDeAdyacencia grafo = new ListaDeAdyacencia(3);

	    grafo.agregarArista(new Arista(merlo, castelar, 2));
	    grafo.agregarArista(new Arista(castelar, moreno, 3));
	    grafo.agregarArista(new Arista(merlo, moreno, 10));

	    Dijkstra dijkstra = new Dijkstra();
	    dijkstra.aplicarDijkstra(grafo, merlo);

	    List<Vertice> camino = dijkstra.reconstruirCamino(merlo, moreno);

	    assertEquals(3, camino.size());/*el tamaño es 3*/
	    assertEquals(merlo, camino.get(0));/*el origen es merlo, queda en la posicion cero*/
	    assertEquals(castelar, camino.get(1));/*le sigue castelar con peso 2*/
	    assertEquals(moreno, camino.get(2));/*moreno queda en el indice 2*/
	}
	@Test
	public void dijkstraConMultipleRutasEntreEstaciones() {

	    Vertice merlo = new Vertice(0, "Merlo", TipoVertice.ESTACION);
	    Vertice castelar = new Vertice(1, "Castelar", TipoVertice.ESTACION);
	    Vertice moreno = new Vertice(2, "Moreno", TipoVertice.ESTACION);
	    Vertice haedo = new Vertice(3, "Haedo", TipoVertice.ESTACION);

	    ListaDeAdyacencia grafo = new ListaDeAdyacencia(4);

	    grafo.agregarArista(new Arista(merlo, castelar, 1));
	    grafo.agregarArista(new Arista(castelar, haedo, 5));
	    grafo.agregarArista(new Arista(merlo, moreno, 2));
	    grafo.agregarArista(new Arista(moreno, haedo, 1));

	    Dijkstra dijkstra = new Dijkstra();
	    dijkstra.aplicarDijkstra(grafo, merlo);

	    /*mejor camino: Merlo= id0 → Moreno = id2 → Haedo = id3*/
	    assertEquals(3, dijkstra.getCostos()[haedo.getId()]);
	    assertEquals(2, dijkstra.getCostos()[moreno.getId()]);
	}
	@Test
	public void nodoInalcanzableDaInfinito() {

	    Vertice a = new Vertice(0, "A", TipoVertice.ESTACION);
	    Vertice b = new Vertice(1, "B", TipoVertice.ESTACION);
	    Vertice c = new Vertice(2, "C", TipoVertice.ESTACION);

	    ListaDeAdyacencia grafo = new ListaDeAdyacencia(3);

	    grafo.agregarArista(new Arista(a, b, 1));
	    /*C queda desconectado, queda fuera del grafo*/

	    Dijkstra dijkstra = new Dijkstra();
	    dijkstra.aplicarDijkstra(grafo, a);

	    assertEquals(Integer.MAX_VALUE, dijkstra.getCostos()[c.getId()]); /*c queda con costo infinity en el arreglo*/
	}
	

}