public class Puerta {
    private String nombre;
    private String material;

    public Puerta(String nombre, String material) {
        this.nombre = nombre;
        this.material = material;
    }

    public static void main(String[] args) {
        Puerta e1 = new Puerta("Puerta", "Vidrio");
        Puerta e2 = new Puerta("Puerta", "Madera");
        Puerta e3 = new Puerta("Puerta", "Acero");
        Puerta e4 = new Puerta("Puerta", "Vidrio");
        Puerta e5 = new Puerta("Puerta", "Acero");

        System.out.println("Puerta 1 creada: ");
        System.out.println("Nombre: " + e1.nombre);
        System.out.println("Material: " + e1.material + "\n");

        System.out.println("Puerta 2 creada: ");
        System.out.println("Nombre: " + e2.nombre);
        System.out.println("Material: " + e2.material + "\n");

        System.out.println("Puerta 3 creada: ");
        System.out.println("Nombre: " + e3.nombre);
        System.out.println("Material: " + e3.material + "\n");

        System.out.println("Puerta 4 creada: ");
        System.out.println("Nombre: " + e4.nombre);
        System.out.println("Material: " + e4.material + "\n");

        System.out.println("Puerta 5 creada: ");
        System.out.println("Nombre: " + e5.nombre);
        System.out.println("Material: " + e5.material + "\n");
    }
}
