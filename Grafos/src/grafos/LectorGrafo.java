package grafos;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LectorGrafo {
	
	public GrafoCargado cargar(String archivoVertices,String archivoAristas) {/* recibe los archivos y devuelve un objeto q tiene como atributos la lista de aristas y la lista de los vertices*/

		Vertice[] vertices = leerVertices(archivoVertices);

		ListaDeAdyacencia grafo = new ListaDeAdyacencia(vertices.length);/* grafo esta representado por la lista de adyacencia */

		leerAristas(archivoAristas, grafo, vertices);

		return new GrafoCargado(grafo, vertices);
	}

	public Vertice[] leerVertices(String archivo) {/* devuelve un arreglo con los vertices del archivo */
		Vertice[] vertices = null;
		String[] datos;

		try {
			BufferedReader br = new BufferedReader(new FileReader(archivo));
			String linea = br.readLine();
			int cantidad = Integer.parseInt(linea);

			vertices = new Vertice[cantidad];/* ya tengo el tamaño del arreglo */

			while ((linea = br.readLine()) != null) { /* si leo la linea y es null marca fin del archivo */

				if (linea.isEmpty() || linea.startsWith("#")) {/* para ignorar los comentarios y linea vacia */
					continue;
				}

				datos = linea.split(" ");/*separo por espacios, si tengo 14 Merlo ESTACION, me quedan en los indices* 0, 1 y 2 del arreglo de datos, todo como String, despues lo convierto*/

				int id = Integer.parseInt(datos[0]);/* al indice 0 lo convierto a entero para guardar el id del vertice */
				String nombre = datos[1].replace("_", " ");/*al indice 1 lo guardo el nombre de la estacion, los guiones bajos separan nombres compuestos de estaciones porejemplo paso_del_rey, los convierto a espacios*/
				TipoVertice tipo = TipoVertice.valueOf(datos[2]);/* al indice 2 lo convierto en tipo de TipoVertice y lo guardo */
				vertices[id] = new Vertice(id, nombre, tipo);/* como ya se el id, lleno el arreglo con un vertice y sus atributos */
				
			}

			br.close();

		} catch (IOException e) {/* engloba varios problemas de entrada y salida, como que no exista el archivo*/
			e.printStackTrace();
		}

		return vertices;
	}

	public void leerAristas(String archivo, ListaDeAdyacencia grafo,Vertice[] vertices) {/* carga la lista de adyacencia */
		String[] datos;

		try {
			BufferedReader br = new BufferedReader(new FileReader(archivo));
			String linea;
			int peso;

			while ((linea = br.readLine()) != null) {
				
				if (linea.isEmpty() || linea.startsWith("#")) {
					continue;
				}
				
				datos = linea.split(" ");/* obtengo los atributos que necesito para la clase Arista */

				int origen = Integer.parseInt(datos[0]);/*obtengo el indice del vertice ORIGEN*/
				int destino = Integer.parseInt(datos[1]);/*obtengo el indice del vertice DESTINO*/
				
				String tipo = datos[2];/*tipo de transporte, tren o hoover*/
				int cantidad = Integer.parseInt(datos[3]);/*tramo 1 siempre si es estacion o cant de kilometros si es hoover*/

				int K1 = 1500;/*defino constantes: 1500 costo de hoover x km*/
				int K2 = 200;/*costo por estacion de tren, equivale al costo de un tramo*/

				if (tipo.equalsIgnoreCase("HOVERBOARD")) {/*si es hoover uso k1 para calcular el costo/peso de la arista*/
				    peso = K1 * cantidad;
				} else {
				    peso = K2 * cantidad;/*si es estacion, seria solo k2 porque es una estacion, pero se deja asi para que se vea la forumla de la consigna*/
				}

				grafo.agregarArista(new Arista(vertices[origen], vertices[destino],peso));/* uso el metodo de la clase ListaDeAdyacencia para agregar las aristas */

				grafo.agregarArista(new Arista(vertices[destino], vertices[origen], peso));/* BIDIRECCIONAL */
			}

			br.close();

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
