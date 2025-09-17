class Estudiante {
    String nombre;
    String apellido;
    String curso;
    double calificacion;

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre + " " + apellido);
        System.out.println("Curso: " + curso);
        System.out.println("Calificacion: " + calificacion);
    }

    public void subirCalificacion(double puntos) {
        calificacion += puntos;
        System.out.println("Calificacion aumentada a: " + calificacion);
    }

    public void bajarCalificacion(double puntos) {
        calificacion -= puntos;
        System.out.println("Calificacion disminuida a: " + calificacion);
    }
}

//Ejemplo
public class MainEstudiante {
    public static void main(String[] args) {
        Estudiante e = new Estudiante();
        e.nombre = "Milagritos";
        e.apellido = "Ocete";
        e.curso = "Programacion";
        e.calificacion = 7.5;

        e.mostrarInfo();
        e.subirCalificacion(1.5);
        e.bajarCalificacion(2);
    }
}
