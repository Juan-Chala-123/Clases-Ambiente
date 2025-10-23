public class PC {
    private String nombre;
    private String modelo;
    private String marca;
    private String tipo;

    public PC(String nombre, String modelo, String marca, String tipo) {
        this.nombre = nombre;
        this.modelo = modelo;
        this.marca = marca;
        this.tipo = tipo;
    }

    public static void main(String[] args) {
        PC pc1 = new PC("PC", "Predator", "ACER", "Mesa");
        PC pc2 = new PC("PC", "ProBook", "HP", "Portatil");
        PC pc3 = new PC("PC", "ThinkCentre M90a Gen 5",  "Lenovo", "Todo en uno");
        PC pc4 = new PC("PC", "Dell Premium", "Dell", "Portatil");
        PC pc5 = new PC("PC", "Zen AiO", "Asus", "Todo en uno");

        System.out.println("PC 1 creada: ");
        System.out.println("Nombre: " + pc1.nombre + " " + pc1.marca);
        System.out.println("Tipo: " + pc1.tipo);
        System.out.println("Modelo: " + pc1.modelo + "\n");

        System.out.println("PC 2 creada: ");
        System.out.println("Nombre: " + pc2.nombre + " " + pc2.marca);
        System.out.println("Tipo: " + pc2.tipo);
        System.out.println("Modelo: " + pc2.modelo + "\n");

        System.out.println("PC 3 creada: ");
        System.out.println("Nombre: " + pc3.nombre + " " + pc3.marca);
        System.out.println("Tipo: " + pc3.tipo);
        System.out.println("Modelo: " + pc3.modelo + "\n");

        System.out.println("PC 4 creada: ");
        System.out.println("Nombre: " + pc4.nombre + " " + pc4.marca);
        System.out.println("Tipo: " + pc4.tipo);
        System.out.println("Modelo: " + pc4.modelo + "\n");

        System.out.println("PC 5 creada: ");
        System.out.println("Nombre: " + pc5.nombre + " " +  pc5.marca);
        System.out.println("Tipo: " + pc5.tipo);
        System.out.println("Modelo: " + pc5.modelo + "\n");
    }
}
