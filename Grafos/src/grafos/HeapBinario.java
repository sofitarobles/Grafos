package grafos;

import java.util.ArrayList;
import java.util.List;

public class HeapBinario {

	private List<NodoHeap> heap;

	public HeapBinario() {
		this.heap = new ArrayList<>();
	}

	public List<NodoHeap> getHeap() {
		return heap;
	}

	public void insertar(NodoHeap nodo) {
		NodoHeap aux;
		int i;
		int padre;
		
		heap.add(nodo);/* inserto el nodo, se va al final del arreglo */

		i = heap.size() - 1;/* i es el indice del nodo q inserto */
		
		padre = (i - 1) / 2;/* ubico al padre del que entró */

		while (i > 0) {/* mientras pueda seguir subiendo */
			
			if (heap.get(i).getDistancia() < heap.get(padre).getDistancia()) { /* si es mas chico que el padre */
				
				aux = heap.get(i);/* Intercambio: guardo el indice del hijo q agregué recien en una variable aux*/
				
				heap.set(i, heap.get(padre)); /* en la posicion i guardo la posición del padre */
				
				heap.set(padre, aux);/* en la posicion del padre guarda al hijo. PARA MANTENER CONDICION DE HEAP */

				i = padre; /* actualizo el indice del nodo recien ingresado */
				
				padre = (i - 1) / 2;/* vuelvo a calcular al padre */
			} else {
				break;
			}
		}
	}

	public NodoHeap extraerMinimo() {

		if (heap.isEmpty()) {
			return null;
		}

		NodoHeap aux;
		int padre = 0;
		int hijoIzquierdo = 2 * padre + 1;
		int hijoDerecho = 2 * padre + 2;
		int hijoMenor;

		NodoHeap minimo = heap.get(0); /* guardo la raiz */
		heap.set(0, heap.get(heap.size() - 1));/* muevo el ultimo elemento, a la raiz */
		heap.remove(heap.size() - 1); /* elimino el ultimo q me quedó duplicado */

		while (hijoIzquierdo < heap.size()) { /*
												 * mientras exista un hijo izquierdo para seguir bajando, y el indice
												 * sea valido menor q el size de la lista
												 */

			if (hijoDerecho < heap
					.size()) {/* si existe el hijo derecho, es un indice valido menor q el size de la lista */

				if (heap.get(hijoIzquierdo).getDistancia() < heap.get(hijoDerecho)
						.getDistancia()) {/* el menor de los hijos */
					hijoMenor = hijoIzquierdo;

				} else {
					hijoMenor = hijoDerecho;
				}

			} else {/* si existe hijo izquierdo pero no el derecho, el izquierdo es el menor */

				hijoMenor = hijoIzquierdo;
			}
			if (heap.get(padre).getDistancia() > heap.get(hijoMenor)
					.getDistancia()) {/* si el padre es mayor al menor de los hijos hago el intercambio */

				aux = heap.get(padre);

				heap.set(padre, heap.get(hijoMenor));

				heap.set(hijoMenor, aux);

				padre = hijoMenor;

				hijoIzquierdo = 2 * padre + 1;/* recalculamos los hijos para seguir bajando */
				hijoDerecho = 2 * padre + 2;
			} else {/* sino, es q ya esta ordenado y no tengo q seguir bajando */

				break;
			}
		}

		return minimo;
	}

	public boolean estaVacio() {
		return heap.isEmpty();
	}

}
