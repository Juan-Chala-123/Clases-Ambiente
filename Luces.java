public class Luces {
    private String nombre;
    private String figura;

    public Luces(String nombre, String figura) {
        this.nombre = nombre;
        this.figura = figura;
    }

    public static void main(String[] args) {
        Luces luces1 = new Luces("Luces", "Cuadrada");
        Luces luces2 = new Luces("Luces", "Circular");
        Luces luces3 = new Luces("Luces", "Rectangular");
        Luces luces4 = new Luces("Luces", "Circular");
        Luces luces5 = new Luces("Luces", "Rectagular");

        System.out.println("Luces 1 creada: ");
        System.out.println("Nombre: " + luces1.nombre);
        System.out.println("Color: " + luces1.figura + "\n");

        System.out.println("Luces 2 creada: ");
        System.out.println("Nombre: " + luces2.nombre);
        System.out.println("Color: " + luces2.figura + "\n");

        System.out.println("Luces 3 creada: ");
        System.out.println("Nombre: " + luces3.nombre);
        System.out.println("Color: " + luces3.figura + "\n");

        System.out.println("Luces 4 creada: ");
        System.out.println("Nombre: " + luces4.nombre);
        System.out.println("Color: " + luces4.figura + "\n");

        System.out.println("Luces 5 creada: ");
        System.out.println("Nombre: " + luces5.nombre);
        System.out.println("Color: " + luces5.figura + "\n");
    }
}
