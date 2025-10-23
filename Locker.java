public class Locker {
    private String nombre;
    private String color;
    private String tamanio;

    public Locker(String nombre, String color, String tamanio) {
        this.nombre = nombre;
        this.color = color;
        this.tamanio = tamanio;
    }

    public static void main(String[] args) {
        Locker locker1 = new Locker("Locker", "Rojo", "Mediano");
        Locker locker2 = new Locker("Locker", "Gris", "Grande");
        Locker locker3 = new Locker("Locker", "Negro", "Personal");
        Locker locker4 = new Locker("Locker", "Azul", "Pequeño");
        Locker locker5 = new Locker("Locker", "Negro", "Grande");

        System.out.println("Locker 1 creada: ");
        System.out.println("Nombre: " + locker1.nombre);
        System.out.println("Color: " + locker1.color);
        System.out.println("Tamaño: " + locker1.tamanio + "\n");

        System.out.println("Locker 2 creada: ");
        System.out.println("Nombre: " + locker2.nombre);
        System.out.println("Color: " + locker2.color);
        System.out.println("Tamaño: " + locker2.tamanio + "\n");

        System.out.println("Locker 3 creada: ");
        System.out.println("Nombre: " + locker3.nombre);
        System.out.println("Color: " + locker3.color);
        System.out.println("Tamaño: " + locker3.tamanio + "\n");

        System.out.println("Locker 4 creada: ");
        System.out.println("Nombre: " + locker4.nombre);
        System.out.println("Color: " + locker4.color);
        System.out.println("Tamaño: " + locker4.tamanio + "\n");

        System.out.println("Locker 5 creada: ");
        System.out.println("Nombre: " + locker5.nombre);
        System.out.println("Color: " + locker5.color);
        System.out.println("Tamaño: " + locker5.tamanio + "\n");
    }
}
