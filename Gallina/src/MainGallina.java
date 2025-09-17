class Gallina {
    int idGallina;
    int edad;
    int huevosPuestos;

    public void ponerHuevo() {
        huevosPuestos++;
        System.out.println("Gallina " + idGallina + " puso un huevo. Total: " + huevosPuestos);
    }

    public void envejecer() {
        edad++;
        System.out.println("Gallina " + idGallina + " ahora tiene " + edad + " anios.");
    }

    public void mostrarEstado() {
        System.out.println("Gallina " + idGallina + " - Edad: " + edad + ", Huevos puestos: " + huevosPuestos);
    }
}

// Ejemplo
public class MainGallina {
    public static void main(String[] args) {
        Gallina g1 = new Gallina();
        g1.idGallina = 1;
        Gallina g2 = new Gallina();
        g2.idGallina = 2;

        g1.envejecer();
        g1.ponerHuevo();
        g2.ponerHuevo();
        g2.ponerHuevo();

        g1.mostrarEstado();
        g2.mostrarEstado();
    }
}
