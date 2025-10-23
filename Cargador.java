public class Cargador {
    private String nombre;
    private String color;
    private String tamaño;

    public Cargador(String nombre, String color, String tamaño) {
        this.nombre = nombre;
        this.color = color;
        this.tamaño = tamaño;
    }

    public void cargar() {
        System.out.println("El " + this.nombre + " de color " + this.color + " esta cargando el portatil.");
    }

    public static void main(String[] args) {
        Cargador cargador1 = new Cargador("Cargador", "Azul Rey", "Mediano");
        Cargador cargador2 = new Cargador("Cargador", "Blanco", "Mediano");
        Cargador cargador3 = new Cargador("Cargador", "Negro", "Mediano");
        Cargador cargador4 = new Cargador("Cargador", "Gris", "Mediano");
        Cargador cargador5 = new Cargador("Cargador", "Azul", "Mediano");

        System.out.println("Portatil 1 creada: ");
        System.out.println("Nombre: " + cargador1.nombre);
        System.out.println("Color: " + cargador1.color);
        System.out.println("Tamaño: " + cargador1.tamaño + "\n");

        cargador1.cargar();
        System.out.println("\n");

        System.out.println("Portatil 2 creada: ");
        System.out.println("Nombre: " + cargador2.nombre);
        System.out.println("Color: " + cargador2.color);
        System.out.println("Tamaño: " + cargador2.tamaño + "\n");

        System.out.println("Portatil 3 creada: ");
        System.out.println("Nombre: " + cargador3.nombre);
        System.out.println("Color: " + cargador3.color);
        System.out.println("Tamaño: " + cargador3.tamaño + "\n");

        System.out.println("Portatil 4 creada: ");
        System.out.println("Nombre: " + cargador4.nombre);
        System.out.println("Color: " + cargador4.color);
        System.out.println("Tamaño: " + cargador4.tamaño + "\n");

        System.out.println("Portatil 5 creada: ");
        System.out.println("Nombre: " + cargador5.nombre);
        System.out.println("Color: " + cargador5.color);
        System.out.println("Tamaño: " + cargador5.tamaño + "\n");
    }
}