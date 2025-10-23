public class Marcador {
    private String nombre;
    private String color;

    public Marcador(String nombre, String color) {
        this.nombre = nombre;
        this.color = color;
    }

    public static void main(String[] args) {
        Marcador marcador1 = new Marcador("Marcador", "Verder");
        Marcador marcador2 = new Marcador("Marcador", "Rojo");
        Marcador marcador3 = new Marcador("Marcador", "Negro");
        Marcador marcador4 = new Marcador("Marcador", "Azul");
        Marcador marcador5 = new Marcador("Marcador", "Amarillo");

        System.out.println("Marcador 1 creada: ");
        System.out.println("Nombre: " + marcador1.nombre);
        System.out.println("Color: " + marcador1.color + "\n");

        System.out.println("Marcador 2 creada: ");
        System.out.println("Nombre: " + marcador2.nombre);
        System.out.println("Color: " + marcador2.color + "\n");

        System.out.println("Marcador 3 creada: ");
        System.out.println("Nombre: " + marcador3.nombre);
        System.out.println("Color: " + marcador3.color + "\n");

        System.out.println("Marcador 4 creada: ");
        System.out.println("Nombre: " + marcador4.nombre);
        System.out.println("Color: " + marcador4.color + "\n");

        System.out.println("Marcador 5 creada: ");
        System.out.println("Nombre: " + marcador5.nombre);
        System.out.println("Color: " + marcador5.color + "\n");
    }
}
