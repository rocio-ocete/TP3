class Mascota {
    String nombre;
    String especie;
    int edad;

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Especie: " + especie);
        System.out.println("Edad: " + edad);
    }

    public void cumplirAnios() {
        edad++;
        System.out.println(nombre + " ahora tiene " + edad + " anos.");
    }
}

// Ejemplo 
public class MainMascota {
    public static void main(String[] args) {
        Mascota m = new Mascota();
        m.nombre = "Vauquita";
        m.especie = "Perro";
        m.edad = 4;

        m.mostrarInfo();
        m.cumplirAnios();
        m.mostrarInfo();
    }
}
