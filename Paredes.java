public class Paredes {
    private String nombre;
    private String material;

    public Paredes(String nombre, String material) {
        this.nombre = nombre;
        this.material = material;
    }

    public static void main(String[] args) {
        Paredes e1 = new Paredes("Pared", "Vidrio");
        Paredes e2 = new Paredes("Pared", "Concreto");
        Paredes e3 = new Paredes("Pared", "Barro");
        Paredes e4 = new Paredes("Pared", "Cal");
        Paredes e5 = new Paredes("Pared", "Tejas");

        System.out.println("Pared 1 creada: ");
        System.out.println("Nombre: " + e1.nombre);
        System.out.println("Material: " + e1.material + "\n");

        System.out.println("Pared 2 creada: ");
        System.out.println("Nombre: " + e2.nombre);
        System.out.println("Material: " + e2.material + "\n");

        System.out.println("Pared 3 creada: ");
        System.out.println("Nombre: " + e3.nombre);
        System.out.println("Material: " + e3.material + "\n");

        System.out.println("Pared 4 creada: ");
        System.out.println("Nombre: " + e4.nombre);
        System.out.println("Material: " + e4.material + "\n");

        System.out.println("Pared 5 creada: ");
        System.out.println("Nombre: " + e5.nombre);
        System.out.println("Material: " + e5.material + "\n");
    }
}
