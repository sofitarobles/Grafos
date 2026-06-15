package grafos;

import java.util.ArrayList;
import java.util.List;

public class Arista {
	
	private Vertice origen;
	private Vertice destino;
	private int peso;

	
	public Arista(Vertice origen, Vertice destino, int peso) {
		this.origen = origen;
		this.destino = destino;
		this.peso = peso;
	}
	
	public Vertice getOrigen() {
		return origen;
	}

	public Vertice getDestino() {
		return destino;
	}

	public int getPeso() {
		return peso;
	}
	
	public String toString() {
		return this.origen.getNombreDeLaEstacion() + " -> " + this.destino.getNombreDeLaEstacion() + "(" + this.getPeso() + ")";
	}
	
	
}
