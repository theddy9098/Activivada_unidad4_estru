package Arboles_grafos;


import java.util.PriorityQueue;

public class Main {
    public static void main(String[] args) {
        PriorityQueue<Integer> cola = new PriorityQueue<>();

        // HEAD
        cola.add(10);
        cola.add(5);
        cola.add(20);
        cola.add(1);
        cola.add(15);

        System.out.println("Cola de prioridad (menor = mayor prioridad):");
        System.out.println(cola);

        System.out.println("\nAtendiendo elementos según prioridad:");
        while (!cola.isEmpty()) {
            System.out.println("→ Sale: " + cola.poll());
        }
    }

}