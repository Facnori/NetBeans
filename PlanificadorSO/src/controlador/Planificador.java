package controlador;

import modelo.Proceso;
import java.util.*;

public class Planificador {

    // 🔹 FCFS
    public static void fcfs(List<Proceso> procesos) {
        procesos.sort(Comparator.comparingInt(p -> p.llegada));

        int tiempo = 0;

        for (Proceso p : procesos) {
            p.inicio = Math.max(tiempo, p.llegada);
            p.fin = p.inicio + p.rafaga;
            p.retorno = p.fin - p.llegada;
            p.espera = p.retorno - p.rafaga;
            tiempo = p.fin;
        }
    }

    // 🔹 SJF
    public static void sjf(List<Proceso> procesos) {
        procesos.sort(Comparator.comparingInt(p -> p.rafaga));
        fcfs(procesos);
    }

    // 🔹 Prioridades
    public static void prioridades(List<Proceso> procesos) {
        procesos.sort(Comparator.comparingInt(p -> p.prioridad));
        fcfs(procesos);
    }

    // 🔹 Round Robin
    public static void roundRobin(List<Proceso> procesos, int quantum) {

        Queue<Proceso> cola = new LinkedList<>();

        int tiempo = 0;

        for (Proceso p : procesos) {
            cola.add(p);
        }

        while (!cola.isEmpty()) {

            Proceso p = cola.poll();

            if (p.rafaga > quantum) {
                tiempo += quantum;
                p.rafaga -= quantum;
                cola.add(p);
            } else {
                tiempo += p.rafaga;
                p.fin = tiempo;
                p.retorno = p.fin - p.llegada;
                p.espera = p.retorno - p.rafaga;
            }
        }
    }
}