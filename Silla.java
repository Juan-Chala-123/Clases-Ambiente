public class Silla {
    private String nombre;
    private String color;
    private String tamaño;
    private int cantidad;
    private String tipo;

    public Silla(String nombre, String color, String tamaño, int cantidad, String tipo) {
        this.nombre = nombre;
        this.color = color;
        this.tamaño = tamaño;
        this.cantidad = cantidad;
        this.tipo = tipo;
    }

    public static void main(String[] args) {
        Silla silla1 = new Silla("Silla", "Verde", "Mediana", 29, "Normal");
        Silla silla2 = new Silla("Silla", "Verde", "Mediana", 29, "Normal");
        Silla silla3 = new Silla("Silla", "Verde", "Mediana", 29, "Normal");
        Silla silla4 = new Silla("Silla", "Azul", "Mediana", 29, "Ruedas");
        Silla silla5 = new Silla("Silla", "Negra", "Mediana", 29, "Ruedas");
        
        System.out.println("Silla 1 creada: ");
        System.out.println("Nombre: " + silla1.nombre);
        System.out.println("Color: " + silla1.color);
        System.out.println("Tamaño: " + silla1.tamaño);
        System.out.println("Cantidad: " + silla1.cantidad + "\n");

        System.out.println("Silla 2 creada: ");
        System.out.println("Nombre: " + silla2.nombre);
        System.out.println("Color: " + silla2.color);
        System.out.println("Tamaño: " + silla2.tamaño);
        System.out.println("Cantidad: " + silla2.cantidad + "\n");

        System.out.println("Silla 3 creada: ");
        System.out.println("Nombre: " + silla3.nombre);
        System.out.println("Color: " + silla3.color);
        System.out.println("Tamaño: " + silla3.tamaño);
        System.out.println("Cantidad: " + silla3.cantidad + "\n");

        System.out.println("Silla 4 creada: ");
        System.out.println("Nombre: " + silla4.nombre);
        System.out.println("Color: " + silla4.color);
        System.out.println("Tamaño: " + silla4.tamaño);
        System.out.println("Cantidad: " + silla4.cantidad + "\n");

        System.out.println("Silla 5 creada: ");
        System.out.println("Nombre: " + silla5.nombre);
        System.out.println("Color: " + silla5.color);
        System.out.println("Tamaño: " + silla5.tamaño);
        System.out.println("Cantidad: " + silla5.cantidad + "\n");
    }
}