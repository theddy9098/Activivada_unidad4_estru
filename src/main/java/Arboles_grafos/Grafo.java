package Arboles_grafos;

import org.jgrapht.Graph;
import org.jgrapht.alg.shortestpath.DijkstraShortestPath;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleDirectedWeightedGraph;

public class Grafo {
    public static void main(String[] args){
        
        // Crear grafo dirigido con pesos
        Graph<String, DefaultWeightedEdge> grafo =
                new SimpleDirectedWeightedGraph<>(DefaultWeightedEdge.class);

        // Agregar vértices (ciudades)
        grafo.addVertex("Cartagena");
        grafo.addVertex("Barranquilla");
        grafo.addVertex("Santa Marta");
        grafo.addVertex("Sincelejo");

        // Agregar aristas (rutas entre ciudades con distancia)
        grafo.setEdgeWeight(grafo.addEdge("Cartagena", "Barranquilla"), 120);
        grafo.setEdgeWeight(grafo.addEdge("Barranquilla", "Santa Marta"), 100);
        grafo.setEdgeWeight(grafo.addEdge("Cartagena", "Sincelejo"), 180);
        grafo.setEdgeWeight(grafo.addEdge("Sincelejo", "Barranquilla"), 150);

        // Crear el objeto Dijkstra para calcular la ruta más corta
        DijkstraShortestPath<String, DefaultWeightedEdge> dijkstra =
                new DijkstraShortestPath<>(grafo);

        // Obtener la ruta más corta entre dos ciudades
        var ruta = dijkstra.getPath("Barranquilla", "Santa Marta");

        System.out.println("Ruta más corta de Barranquilla a Santa Marta:");
        System.out.println(ruta.getVertexList());
        System.out.println("Distancia total: " + ruta.getWeight() + " km");
    }

}
