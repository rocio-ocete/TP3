final class Libro {
    private final String titulo;
    private final String autor;
    private int anioPublicacion;

    public Libro(String titulo, String autor, int anioPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        setAnioPublicacion(anioPublicacion);
    }


    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getAnioPublicacion() { return anioPublicacion; }

    public void setAnioPublicacion(int anio) {
        if(anio > 0) {
            anioPublicacion = anio;
            System.out.println("Anio de publicacion actualizado a " + anio);
        } else {
            System.out.println("Valor invalido para el anio de publicacion.");
        }
    }

    public void mostrarInfo() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Anio de publicacion: " + anioPublicacion);
    }
}

// Ejemplo de uso
public class MainLibro {
    public static void main(String[] args) {
        Libro libro = new Libro("Java Avanzado", "Milagritos Ocete", 2025);

        libro.mostrarInfo();
        libro.setAnioPublicacion(-2020); 
        libro.setAnioPublicacion(2024);  
        libro.mostrarInfo();
    }
}
