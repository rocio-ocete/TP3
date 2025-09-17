class NaveEspacial {
    String nombre;
    double combustible;
    final double MAX_COMBUSTIBLE = 100;

    public void despegar() {
        if(combustible >= 10) {
            combustible -= 10;
            System.out.println(nombre + " ha despegado. Combustible restante: " + combustible);
        } else {
            System.out.println("Combustible insuficiente para despegar.");
        }
    }

    public void avanzar(double distancia) {
        double consumo = distancia * 2; // ejemplo: 2 unidades por km
        if(combustible >= consumo) {
            combustible -= consumo;
            System.out.println(nombre + " avanzo " + distancia + " km. Combustible restante: " + combustible);
        } else {
            System.out.println("Combustible insuficiente para avanzar " + distancia + " km.");
        }
    }

    public void recargarCombustible(double cantidad) {
        if(combustible + cantidad <= MAX_COMBUSTIBLE) {
            combustible += cantidad;
            System.out.println("Recargado. Combustible actual: " + combustible);
        } else {
            combustible = MAX_COMBUSTIBLE;
            System.out.println("Recargado al máximo: " + MAX_COMBUSTIBLE);
        }
    }

    public void mostrarEstado() {
        System.out.println("Nave: " + nombre + ", Combustible: " + combustible);
    }
}

// Ejemplo
public class MainNave {
    public static void main(String[] args) {
        NaveEspacial nave = new NaveEspacial();
        nave.nombre = "Enterprise";
        nave.combustible = 50;

        nave.avanzar(30); // insuficiente
        nave.recargarCombustible(40);
        nave.avanzar(30); // ahora sí
        nave.mostrarEstado();
    }
}
