public class Borrador {
    private String nombre;
    private String color;

    public Borrador(String nombre, String color) {
        this.nombre = nombre;
        this.color = color;
    }

    public static void main(String[] args) {
        Borrador borrador1 = new Borrador("Borrador", "Verder");
        Borrador borrador2 = new Borrador("Borrador", "Rojo");
        Borrador borrador3 = new Borrador("Borrador", "Negro");
        Borrador borrador4 = new Borrador("Borrador", "Azul");
        Borrador borrador5 = new Borrador("Borrador", "Amarillo");

        System.out.println("Borrador 1 creada: ");
        System.out.println("Nombre: " + borrador1.nombre);
        System.out.println("Color: " + borrador1.color + "\n");

        System.out.println("Borrador 2 creada: ");
        System.out.println("Nombre: " + borrador2.nombre);
        System.out.println("Color: " + borrador2.color + "\n");

        System.out.println("Borrador 3 creada: ");
        System.out.println("Nombre: " + borrador3.nombre);
        System.out.println("Color: " + borrador3.color + "\n");

        System.out.println("Borrador 4 creada: ");
        System.out.println("Nombre: " + borrador4.nombre);
        System.out.println("Color: " + borrador4.color + "\n");

        System.out.println("Borrador 5 creada: ");
        System.out.println("Nombre: " + borrador5.nombre);
        System.out.println("Color: " + borrador5.color + "\n");
    }
}
