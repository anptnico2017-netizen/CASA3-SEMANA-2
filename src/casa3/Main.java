package casa3;

public class Main {
    public static void main(String[] args) {
        Tarea t1 = new Tarea();
        t1.titulo = "Arreglar bug en carrito";
        t1.responsable = "Mateo";
        t1.horasEstimadas = 3.5;
        t1.completada = false;

        Tarea t2 = new Tarea();
        t2.titulo = "Diseñar base de datos";
        t2.responsable = "Valeria";
        t2.horasEstimadas = 8.0;
        t2.completada = false;

        Tarea t3 = new Tarea();
        t3.titulo = "Subir cambios al repo";
        t3.responsable = "Lucas";
        t3.horasEstimadas = 1.0;
        t3.completada = false;

        t3.completar();
        t1.mostrarInformacion();
        t2.mostrarInformacion();
        t3.mostrarInformacion();
        t3.mostrarResponsable();
        t3.mostrarEstado();
    }
}
