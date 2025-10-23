public class Mesa {
    private String nombre;
    private String color;
    private String tamaño;
    private int cantidad;

    public Mesa(String nombre, String color, String tamaño, int cantidad) {
        this.nombre = nombre;
        this.color = color;
        this.tamaño = tamaño;
        this.cantidad = cantidad;
    }
    
    public static void main(String[] args) {
        Mesa mesa1 = new Mesa("Mesa", "Amarillo", "Grande", 2);
        Mesa mesa2 = new Mesa("Mesa", "Rojo", "Grande", 2);
        Mesa mesa3 = new Mesa("Mesa", "Verde", "Grande", 1);
        Mesa mesa4 = new Mesa("Mesa", "Gris", "Grande", 1);
        Mesa mesa5 = new Mesa("Escritorio", "Gris", "Mediano", 1);

        System.out.println("Mesa 1 creada: ");
        System.out.println("Nombre: " + mesa1.nombre);
        System.out.println("Color: " + mesa1.color);
        System.out.println("Tamaño: " + mesa1.tamaño);
        System.out.println("Cantidad: " + mesa1.cantidad + "\n");

        System.out.println("Mesa 2 creada: ");
        System.out.println("Nombre: " + mesa2.nombre);
        System.out.println("Color: " + mesa2.color);
        System.out.println("Tamaño: " + mesa2.tamaño);
        System.out.println("Cantidad: " + mesa2.cantidad + "\n");

        System.out.println("Mesa 3 creada: ");
        System.out.println("Nombre: " + mesa3.nombre);
        System.out.println("Color: " + mesa3.color);
        System.out.println("Tamaño: " + mesa3.tamaño);
        System.out.println("Cantidad: " + mesa3.cantidad + "\n");

        System.out.println("Mesa 4 creada: ");
        System.out.println("Nombre: " + mesa4.nombre);
        System.out.println("Color: " + mesa4.color);
        System.out.println("Tamaño: " + mesa4.tamaño);
        System.out.println("Cantidad: " + mesa4.cantidad + "\n");

        System.out.println("Mesa 5 creada: ");
        System.out.println("Nombre: " + mesa5.nombre);
        System.out.println("Color: " + mesa5.color);
        System.out.println("Tamaño: " + mesa5.tamaño);
        System.out.println("Cantidad: " + mesa5.cantidad + "\n");
    }
}