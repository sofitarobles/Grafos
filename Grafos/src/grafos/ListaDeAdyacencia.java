package grafos;

import java.util.ArrayList;
import java.util.List;

public class ListaDeAdyacencia{

	private int cantidadDeVertices;
	List<List<Arista>> listaDeListaDeAristas;

	public ListaDeAdyacencia(int cantidadDeVertices) {
		this.listaDeListaDeAristas = new ArrayList<>();
		this.cantidadDeVertices = cantidadDeVertices;
		this.inicializarListadeListaDeAristas();
	}

	public int getCantidadDeVertices() {
		return cantidadDeVertices;
	}
	public List<List<Arista>> getLista() {
	    return this.listaDeListaDeAristas;
	}
	public List<List<Arista>> getListaDeListaDeAristas() {
	    return this.listaDeListaDeAristas;
	}

	public void agregarArista(Arista arista) {
		int destino = arista.getDestino().getId();
		int origen = arista.getOrigen().getId();
		List<Arista> referenciaALaListaEnElIndice = this.listaDeListaDeAristas.get(origen);

		if (origen >= 0 && origen < this.cantidadDeVertices && destino >= 0 && destino < this.cantidadDeVertices) {
			if (!this.existeArista(arista) && origen != destino) {
				referenciaALaListaEnElIndice.add(arista);
			} else {
				System.out.println(
						"No se puede agregar una arista en los vértices " + "'" + origen + "'" + "'" + destino + "'");
			}
		} else {
			System.out.println("Vértice fuera de rango");
		}
	}

	public boolean existeArista(Arista arista) {
		int origen = arista.getOrigen().getId();
		int destino = arista.getDestino().getId();
		List<Arista> referenciaALaListaEnElIndice;

		referenciaALaListaEnElIndice = this.listaDeListaDeAristas.get(origen);

		for (Arista aristaActual : referenciaALaListaEnElIndice) {
			if (aristaActual.getDestino().getId() == destino) {
				return true;
			}
		}
		return false;
	}

	public void inicializarListadeListaDeAristas() {
		for (int i = 0; i < this.cantidadDeVertices; i++) {
			this.listaDeListaDeAristas.add(new ArrayList<Arista>());
		}
	}
	public void mostrarLista() {

	    for (List<Arista> lista : this.listaDeListaDeAristas) {

	        if (!lista.isEmpty()) {

	            System.out.print(lista.get(0).getOrigen().getNombreDeLaEstacion() + " -> [");

	            for (int i = 0; i < lista.size(); i++) {

	                System.out.print(lista.get(i).getDestino().getNombreDeLaEstacion());

	                if (i < lista.size() - 1) {
	                    System.out.print(", ");
	                }
	            }

	            System.out.println("]");
	        }
	    }
	}

}
