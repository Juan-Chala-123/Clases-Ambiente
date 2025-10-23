public class Televisor {
    private String nombre;
    private String color;
    private String tamanio;
    private String marca;

    public Televisor(String nombre, String color, String tamanio, String marca) {
        this.nombre = nombre;
        this.color = color;
        this.tamanio = tamanio;
        this.marca = marca;
    }

    public static void main(String[] args) {
        Televisor televisor1 = new Televisor("Televisor", "Negro", "Mediana", "Samsung");
        Televisor televisor2 = new Televisor("Televisor", "Verde", "Mediana", "Challenger");
        Televisor televisor3 = new Televisor("Televisor", "Negro", "Mediana", "LG");
        Televisor televisor4 = new Televisor("Televisor", "Azul Oscuro", "Mediana", "SONY");
        Televisor televisor5 = new Televisor("Televisor", "Negro", "Mediana", "Hisense");

        System.out.println("Televisor 1 creada: ");
        System.out.println("Nombre: " + televisor1.nombre + " " + televisor1.marca);
        System.out.println("Color: " + televisor1.color);
        System.out.println("Tamaño: " + televisor1.tamanio);
        System.out.println("Marca: " + televisor1.marca + "\n");

        System.out.println("Televisor 2 creada: ");
        System.out.println("Nombre: " + televisor2.nombre + " " + televisor2.marca);
        System.out.println("Color: " + televisor2.color);
        System.out.println("Tamaño: " + televisor2.tamanio);
        System.out.println("Marca: " + televisor2.marca + "\n");

        System.out.println("Televisor 3 creada: ");
        System.out.println("Nombre: " + televisor3.nombre + " " + televisor3.marca);
        System.out.println("Color: " + televisor3.color);
        System.out.println("Tamaño: " + televisor3.tamanio);
        System.out.println("Marca: " + televisor3.marca + "\n");

        System.out.println("Televisor 4 creada: ");
        System.out.println("Nombre: " + televisor4.nombre + " " + televisor4.marca);
        System.out.println("Color: " + televisor4.color);
        System.out.println("Tamaño: " + televisor4.tamanio);
        System.out.println("Marca: " + televisor4.marca + "\n");

        System.out.println("Televisor 5 creada: ");
        System.out.println("Nombre: " + televisor5.nombre + " " +  televisor5.marca);
        System.out.println("Color: " + televisor5.color);
        System.out.println("Tamaño: " + televisor5.tamanio);
        System.out.println("Marca: " + televisor5.marca + "\n");
    }
}
