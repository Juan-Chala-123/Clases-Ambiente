public class Teclados {
    private String nombre;
    private String color;
    private String tipo;

    public Teclados(String nombre, String color, String tipo) {
        this.nombre = nombre;
        this.color = color;
        this.tipo = tipo;
    }

    public static void main(String[] args) {
        Teclados tc1 = new Teclados("Teclado", "Negro", "Ergonomico");
        Teclados tc2 = new Teclados("Teclado", "Blanco", "Cableado");
        Teclados tc3 = new Teclados("Teclado", "Azul - Blanco",  "Inalambrico");
        Teclados tc4 = new Teclados("Teclado", "Rojo", "Mecanico");
        Teclados tc5 = new Teclados("Teclado", "Verde", "Gamer");

        System.out.println("Teclado 1 creada: ");
        System.out.println("Nombre: " + tc1.nombre + " " + tc1.tipo);
        System.out.println("Color: " + tc1.color + "\n");

        System.out.println("Teclado 2 creada: ");
        System.out.println("Nombre: " + tc2.nombre + " " + tc2.tipo);
        System.out.println("Color: " + tc2.color + "\n");

        System.out.println("Teclado 3 creada: ");
        System.out.println("Nombre: " + tc3.nombre + " " + tc3.tipo);
        System.out.println("Color: " + tc3.color + "\n");

        System.out.println("Teclado 4 creada: ");
        System.out.println("Nombre: " + tc4.nombre + " " + tc4.tipo);
        System.out.println("Color: " + tc4.color + "\n");

        System.out.println("Teclado 5 creada: ");
        System.out.println("Nombre: " + tc5.nombre + " " +  tc5.tipo);
        System.out.println("Color: " + tc5.color + "\n");
    }
}
