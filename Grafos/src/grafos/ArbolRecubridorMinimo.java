/*"Los atajos fueron hechos para beneficiar a los pasajeros que en su viaje usan Dijkstra. 
 * En el caso de la camioneta de mantenimiento, como todos los tramos 
 * de estaciones tienen el mismo costo, existen múltiples árboles 
 * recubridores mínimos equivalentes. El algoritmo devuelve solo uno de ellos. "*/

package grafos;
import java.util.ArrayList;
import java.util.List;

public class ArbolRecubridorMinimo {

    public List<Arista> aplicarPrim(ListaDeAdyacencia grafo, Vertice inicio) {

        boolean[] visitado = new boolean[grafo.getCantidadDeVertices()];/*marca si el vertice ya fue visitado*/

        List<Arista> arbol = new ArrayList<>();/*guarda las aristas que va seleccionando prim para el arbol*/
        
        visitado[inicio.getId()] = true;/*marca el inicio como visitado*/

        while(true) {

            Arista menor = null;

            for (int i = 0; i < grafo.getCantidadDeVertices(); i++) {/*prim tiene complejidad O(n)cuadrado porque recorre la lista de adyacencia, primero los indices y luego las listas de vecinos de cada uno*/

                if (!visitado[i]) {/*se saltea si el vertice esta visitado, porque ya esta en el arbol*/
                    continue;
                }

                for (Arista arista : grafo.getLista().get(i)) {/*dame la lista principal y parate en el indice i para darme la lista asociada a este indice, que la voy a recorrer arista por arista*/

                    int destino = arista.getDestino().getId();/*guarda el destino*/

                    if (arista.getDestino().getTipo() != TipoVertice.ESTACION) {/*traeme solo las estaciones*/
                        continue;
                    }

                    if (visitado[destino]) {/*si la estacion destino ya esta en el arbol, la salteo*/
                        continue;
                    }

                    if (menor == null || arista.getPeso() < menor.getPeso()) {/*busco peso minimo de las aristas de la lista de vecinos*/
                        menor = arista;/*me quedo con la menor*/
                    }
                }
            }

            if (menor == null) {/*ya no quedan mas aristas por recorrer, o sea vuelve a iniciar el while y menor es null, sale */	
                break;
            }

            arbol.add(menor);/*agrego a la lista la arista minima*/
            visitado[menor.getDestino().getId()] = true;/*marco visitada la estacion asi paso a la siguiente*/
        }

        return arbol;
    }
}
