package casa3;

public class Tarea {
    public String titulo;
    public String responsable;
    double horasEstimadas;
    boolean completada;

    public void mostrarInformacion() {
        System.out.println(titulo + " (" + horasEstimadas + "h) | Asig: " + responsable + " | Hecha: " + completada);
    }

    public void completar() {
        completada = true;
    }

    void mostrarResponsable() {
        System.out.println("A cargo de '" + titulo + "': " + responsable);
    }

    void mostrarEstado() {
        System.out.println("'" + titulo + "' -> " + (completada ? "COMPLETADA" : "PENDIENTE"));
    }
}
