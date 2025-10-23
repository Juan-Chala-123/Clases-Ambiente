public class Impresora {
    private String nombre;
    private String modelo;
    private String tipo;
    private String marca;

    public Impresora(String nombre, String modelo, String tipo, String marca) {
        this.nombre = nombre;
        this.modelo = modelo;
        this.tipo = tipo;
        this.marca = marca;
    }

    public static void main(String[] args) {
        Impresora impresora1 = new Impresora("Impresora", "DeskJet 2720e", "Inyeccion de tinta", "HP");
        Impresora impresora2 = new Impresora("Impresora", "EcoTank L3150", "Inyeccion de tinta", "Epson");
        Impresora impresora3 = new Impresora("Impresora", "MFC-T920DW", "Multifuncional", "Brother");
        Impresora impresora4 = new Impresora("Impresora", "LaserJet M234dwe", "Laser", "HP");
        Impresora impresora5 = new Impresora("Impresora", "Modelo LaserJet Pro M282nw", "Multifuncional", "HP");

        System.out.println("Impresora 1 creada: ");
        System.out.println("Nombre: " + impresora1.nombre + " " + impresora1.marca);
        System.out.println("Modelo: " + impresora1.modelo);
        System.out.println("Tipo: " + impresora1.tipo + "\n");

        System.out.println("Impresora 2 creada: ");
        System.out.println("Nombre: " + impresora2.nombre + " " + impresora2.marca);
        System.out.println("Modelo: " + impresora2.modelo);
        System.out.println("Tipo: " + impresora2.tipo + "\n");

        System.out.println("Impresora 3 creada: ");
        System.out.println("Nombre: " + impresora3.nombre + " " + impresora3.marca);
        System.out.println("Modelo: " + impresora3.modelo);
        System.out.println("Tipo: " + impresora3.tipo + "\n");

        System.out.println("Impresora 4 creada: ");
        System.out.println("Nombre: " + impresora4.nombre + " " + impresora4.marca);
        System.out.println("Modelo: " + impresora4.modelo);
        System.out.println("Tipo: " + impresora4.tipo + "\n");

        System.out.println("Impresora 5 creada: ");
        System.out.println("Nombre: " + impresora5.nombre + " " +  impresora5.marca);
        System.out.println("Modelo: " + impresora5.modelo);
        System.out.println("Tipo: " + impresora5.tipo + "\n");
    }
}
