public class Portatil {
    private String nombre;
    private String color;
    private String tamaño;
    private int cantidad;
    private String modelo;
    private String marca;

    public Portatil(String nombre, String color, String tamaño, int cantidad, String modelo, String marca) {
        this.nombre = nombre;
        this.color = color;
        this.tamaño = tamaño;
        this.cantidad = cantidad;
        this.modelo = modelo;
        this.marca = marca;
    }

    public void encender() {
        System.out.println("El portatil " + this.marca + " se ha encendido.");
    }

    public static void main(String[] args) {
        Portatil portatil1 = new Portatil("Portatil", "Azul Rey", "Mediano", 29, "2024", "HP");
        Portatil portatil2 = new Portatil("Portatil", "Blanco", "Mediano", 29, "2023", "ACER");
        Portatil portatil3 = new Portatil("Portatil", "Negro", "Mediano", 29, "2022", "DELL");
        Portatil portatil4 = new Portatil("Portatil", "Gris", "Mediano", 29, "2019", "MAC");
        Portatil portatil5 = new Portatil("Portatil", "Azul", "Mediano", 29, "2020", "LENOVO");
        
        System.out.println("Portatil 1 creada: ");
        System.out.println("Nombre: " + portatil1.nombre);
        System.out.println("Color: " + portatil1.color);
        System.out.println("Tamaño: " + portatil1.tamaño);
        System.out.println("Cantidad: " + portatil1.cantidad);
        System.out.println("Marca: " + portatil1.marca);
        System.out.println("Modelo: " + portatil1.modelo + "\n");

        portatil1.encender();
        System.out.println("\n");

        System.out.println("Portatil 2 creada: ");
        System.out.println("Nombre: " + portatil2.nombre);
        System.out.println("Color: " + portatil2.color);
        System.out.println("Tamaño: " + portatil2.tamaño);
        System.out.println("Cantidad: " + portatil2.cantidad);
        System.out.println("Marca: " + portatil2.marca);
        System.out.println("Modelo: " + portatil2.modelo + "\n");

        System.out.println("Portatil 3 creada: ");
        System.out.println("Nombre: " + portatil3.nombre);
        System.out.println("Color: " + portatil3.color);
        System.out.println("Tamaño: " + portatil3.tamaño);
        System.out.println("Cantidad: " + portatil3.cantidad);
        System.out.println("Marca: " + portatil3.marca);
        System.out.println("Modelo: " + portatil3.modelo + "\n");

        System.out.println("Portatil 4 creada: ");
        System.out.println("Nombre: " + portatil4.nombre);
        System.out.println("Color: " + portatil4.color);
        System.out.println("Tamaño: " + portatil4.tamaño);
        System.out.println("Cantidad: " + portatil4.cantidad);
        System.out.println("Marca: " + portatil4.marca);
        System.out.println("Modelo: " + portatil4.modelo + "\n");

        System.out.println("Portatil 5 creada: ");
        System.out.println("Nombre: " + portatil5.nombre);
        System.out.println("Color: " + portatil5.color);
        System.out.println("Tamaño: " + portatil5.tamaño);
        System.out.println("Cantidad: " + portatil5.cantidad);
        System.out.println("Marca: " + portatil5.marca);
        System.out.println("Modelo: " + portatil5.modelo + "\n");
    }
}