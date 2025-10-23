public class Enchufe {
    private String nombre;
    private String tipo;

    public Enchufe(String nombre, String tipo) {
        this.nombre = nombre;
        this.tipo = tipo;
    }

    public static void main(String[] args) {
        Enchufe e1 = new Enchufe("Enchufe", "Portatil");
        Enchufe e2 = new Enchufe("Enchufe", "Celular");
        Enchufe e3 = new Enchufe("Enchufe", "Celular");
        Enchufe e4 = new Enchufe("Enchufe", "PC");
        Enchufe e5 = new Enchufe("Enchufe", "Portatil");

        System.out.println("Enchufe 1 creada: ");
        System.out.println("Nombre: " + e1.nombre);
        System.out.println("Modelo: " + e1.tipo + "\n");

        System.out.println("Enchufe 2 creada: ");
        System.out.println("Nombre: " + e2.nombre);
        System.out.println("Modelo: " + e2.tipo + "\n");

        System.out.println("Enchufe 3 creada: ");
        System.out.println("Nombre: " + e3.nombre);
        System.out.println("Modelo: " + e3.tipo + "\n");

        System.out.println("Enchufe 4 creada: ");
        System.out.println("Nombre: " + e4.nombre);
        System.out.println("Modelo: " + e4.tipo + "\n");

        System.out.println("Enchufe 5 creada: ");
        System.out.println("Nombre: " + e5.nombre);
        System.out.println("Modelo: " + e5.tipo + "\n");
    }
}
