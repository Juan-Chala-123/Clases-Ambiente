public class Tablero {
    private String nombre;
    private String color;
    private String tamaño;
    private int cantidad;
    
    public Tablero(String nombre, String color, String tamaño, int cantidad) {
        this.nombre = nombre;
        this.color = color;
        this.tamaño = tamaño;
        this.cantidad = cantidad;
    }

    public void escribir() {
        System.out.println("Se escribio en el tablero color " + this.color);
    }

    public static void main(String[] args) {
        Tablero tablero1 = new Tablero("Tablero", "Azul Rey", "Mediano", 29);
        Tablero tablero2 = new Tablero("Tablero", "Blanco", "Mediano", 29);
        Tablero tablero3 = new Tablero("Tablero", "Negro", "Mediano", 29);
        Tablero tablero4 = new Tablero("Tablero", "Gris", "Mediano", 29);
        Tablero tablero5 = new Tablero("Tablero", "Azul", "Mediano", 29);
        
        System.out.println("Portatil 1 creada: ");
        System.out.println("Nombre: " + tablero1.nombre);
        System.out.println("Color: " + tablero1.color);
        System.out.println("Tamaño: " + tablero1.tamaño);
        System.out.println("Cantidad: " + tablero1.cantidad + "\n");

        tablero1.escribir();
        System.out.println("\n");

        System.out.println("Portatil 2 creada: ");
        System.out.println("Nombre: " + tablero2.nombre);
        System.out.println("Color: " + tablero2.color);
        System.out.println("Tamaño: " + tablero2.tamaño);
        System.out.println("Cantidad: " + tablero2.cantidad + "\n");

        System.out.println("Portatil 3 creada: ");
        System.out.println("Nombre: " + tablero3.nombre);
        System.out.println("Color: " + tablero3.color);
        System.out.println("Tamaño: " + tablero3.tamaño);
        System.out.println("Cantidad: " + tablero3.cantidad + "\n");

        System.out.println("Portatil 4 creada: ");
        System.out.println("Nombre: " + tablero4.nombre);
        System.out.println("Color: " + tablero4.color);
        System.out.println("Tamaño: " + tablero4.tamaño);
        System.out.println("Cantidad: " + tablero4.cantidad + "\n");

        System.out.println("Portatil 5 creada: ");
        System.out.println("Nombre: " + tablero5.nombre);
        System.out.println("Color: " + tablero5.color);
        System.out.println("Tamaño: " + tablero5.tamaño);
        System.out.println("Cantidad: " + tablero5.cantidad + "\n");
    }
}