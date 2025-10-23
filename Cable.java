public class Cable {
    private String nombre;
    private String tamanio;
    private String color;
    private String tipo;
    private int cantidad;

    public Cable(String nombre, String tamanio, String color, String tipo, int cantidad) {
        this.nombre = nombre;
        this.tamanio = tamanio;
        this.color = color;
        this.tipo = tipo;
        this.cantidad = cantidad;
    }

    public static void main(String[] args) {
        Cable cable1 = new Cable("Cable", "Largo", "Negro", "Fibra Optica", 23);
        Cable cable2 = new Cable("Cable", "Extra Largo", "Gris", "HDMI", 12);
        Cable cable3 = new Cable("Cable", "Mediano",  "Verde", "Ethernet", 14);
        Cable cable4 = new Cable("Cable", "Corto", "Azul Oscuro", "USB", 16);
        Cable cable5 = new Cable("Cable", "8 mm", "Blanco", "Saltar", 17);

        System.out.println("Cable 1 creada: ");
        System.out.println("Nombre: " + cable1.nombre + " " + cable1.tipo);
        System.out.println("Tamanio: " + cable1.tamanio);
        System.out.println("Color: " + cable1.color);
        System.out.println("Cantidad: " + cable1.cantidad + "\n");

        System.out.println("Cable 2 creada: ");
        System.out.println("Nombre: " + cable2.nombre + " " + cable2.tipo);
        System.out.println("Tamanio: " + cable2.tamanio);
        System.out.println("Color: " + cable2.color);
        System.out.println("Cantidad: " + cable2.cantidad + "\n");

        System.out.println("Cable 3 creada: ");
        System.out.println("Nombre: " + cable3.nombre + " " + cable3.tipo);
        System.out.println("Tamanio: " + cable3.tamanio);
        System.out.println("Color: " + cable3.color);
        System.out.println("Cantidad: " + cable3.cantidad + "\n");

        System.out.println("Cable 4 creada: ");
        System.out.println("Nombre: " + cable4.nombre + " " + cable4.tipo);
        System.out.println("Tamanio: " + cable4.tipo);
        System.out.println("Color: " + cable4.color);
        System.out.println("Cantidad: " + cable4.cantidad + "\n");

        System.out.println("Cable 5 creada: ");
        System.out.println("Nombre: " + cable5.nombre + " " +  cable5.tipo);
        System.out.println("Tamanio: " + cable5.tamanio);
        System.out.println("Color: " + cable5.color);
        System.out.println("Cantidad: " + cable5.cantidad + "\n");
    }
}
