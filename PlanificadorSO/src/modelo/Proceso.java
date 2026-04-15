package modelo;

public class Proceso {

    public int id;
    public int llegada;
    public int rafaga;
    public int prioridad;

    public int inicio;
    public int fin;
    public int retorno;
    public int espera;

    public Proceso(int id, int llegada, int rafaga, int prioridad) {
        this.id = id;
        this.llegada = llegada;
        this.rafaga = rafaga;
        this.prioridad = prioridad;
    }
}