public class Mouse {
    private String nombre;
    private String color;
    private String marca;

    public Mouse(String nombre, String color, String marca) {
        this.nombre = nombre;
        this.color = color;
        this.marca = marca;
    }

    public static void main(String[] args) {
        Mouse mouse1 = new Mouse("Mouse", "Negro", "Logitech");
        Mouse mouse2 = new Mouse("Mouse", "Verde", "Razer");
        Mouse mouse3 = new Mouse("Mouse", "Negro",  "Genius");
        Mouse mouse4 = new Mouse("Mouse", "Azul Oscuro", "HP");
        Mouse mouse5 = new Mouse("Mouse", "Negro", "Apple");

        System.out.println("Mouse 1 creada: ");
        System.out.println("Nombre: " + mouse1.nombre + " " + mouse1.marca);
        System.out.println("Color: " + mouse1.color + "\n");

        System.out.println("Mouse 2 creada: ");
        System.out.println("Nombre: " + mouse2.nombre + " " + mouse2.marca);
        System.out.println("Color: " + mouse2.color + "\n");

        System.out.println("Mouse 3 creada: ");
        System.out.println("Nombre: " + mouse3.nombre + " " + mouse3.marca);
        System.out.println("Color: " + mouse3.color + "\n");

        System.out.println("Mouse 4 creada: ");
        System.out.println("Nombre: " + mouse4.nombre + " " + mouse4.marca);
        System.out.println("Color: " + mouse4.color + "\n");

        System.out.println("Mouse 5 creada: ");
        System.out.println("Nombre: " + mouse5.nombre + " " +  mouse5.marca);
        System.out.println("Color: " + mouse5.color + "\n");
    }
}
