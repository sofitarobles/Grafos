/*package grafos;

public class MatrizAdyacencia implements Matriz {

	private static final int INF = Integer.MAX_VALUE;
	private int cantidadDeVertices;
	private int[][] matriz;

	public MatrizAdyacencia(int cantidadDeVertices) {
		this.cantidadDeVertices = cantidadDeVertices;
		this.matriz = new int[this.cantidadDeVertices][this.cantidadDeVertices];
		this.inicializarMatriz();
	}

	public void agregarArista(Arista arista) {
		int origen = arista.getOrigen().getId();
		int destino = arista.getDestino().getId();

		if (origen >= 0 && origen < this.matriz.length && destino >= 0 && destino < this.matriz.length) {
			if (!this.existeArista(arista) && origen != destino) {
				matriz[origen][destino] = arista.getKilometros();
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

		for (int i = 0; i < this.matriz.length; i++) {
			for (int j = 0; j < this.matriz[i].length; j++) {
				if (matriz[origen][destino] != 0 && matriz[origen][destino] != INF) {
					return true;
				}
			}
		}
		return false;
	}

	public void inicializarMatriz() {

		for (int i = 0; i < this.matriz.length; i++) {
			for (int j = 0; j < this.matriz[i].length; j++) {
				if (i == j) {
					matriz[i][j] = 0;
				} else {
					this.matriz[i][j] = INF;
				}
			}
		}
	}

	public void mostrarMatriz() {
		for (int i = 0; i < this.matriz.length; i++) {
			System.out.println();
			for (int j = 0; j < this.matriz[i].length; j++) {
				if (matriz[i][j] == INF) {
					System.out.print("INF\t");
				} else {
					System.out.print(matriz[i][j] + "\t");
				}
			}
		}
	}

}
*/
package alternativasGrafos;

