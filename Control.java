public class Control {
    private String nombre;
    private String color;
    private String marca;
    private String orientado;

    public Control(String nombre, String color, String marca, String orientado) {
        this.nombre = nombre;
        this.color = color;
        this.marca = marca;
        this.orientado = orientado;
    }

    public static void main(String[] args) {
        Control control1 = new Control("Control", "Verde", "Samsung", "Televisor");
        Control control2 = new Control("Control", "Rojo", "LG", "Aire Acondicionado");
        Control control3 = new Control("Control", "Negro", "Hisense", "Radio");
        Control control4 = new Control("Control", "Azul", "Challenger", "Equipo de sonido");
        Control control5 = new Control("Control", "Amarillo", "SONY", "Aire Acondicionado");

        System.out.println("Control 1 creada: ");
        System.out.println("Nombre: " + control1.nombre + " " + control1.marca);
        System.out.println("Para: " + control1.orientado);
        System.out.println("Color: " + control1.color + "\n");

        System.out.println("Control 2 creada: ");
        System.out.println("Nombre: " + control2.nombre + " " + control1.marca);
        System.out.println("Para: " + control2.orientado);
        System.out.println("Color: " + control2.color + "\n");

        System.out.println("Control 3 creada: ");
        System.out.println("Nombre: " + control3.nombre + " " + control1.marca);
        System.out.println("Para: " + control3.orientado);
        System.out.println("Color: " + control3.color + "\n");

        System.out.println("Control 4 creada: ");
        System.out.println("Nombre: " + control4.nombre + " " + control1.marca);
        System.out.println("Para: " + control4.orientado);
        System.out.println("Color: " + control4.color + "\n");

        System.out.println("Control 5 creada: ");
        System.out.println("Nombre: " + control5.nombre + " " + control1.marca);
        System.out.println("Para: " + control5.orientado);
        System.out.println("Color: " + control5.color + "\n");
    }
}
