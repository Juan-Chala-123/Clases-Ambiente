public class AireAcondicionado {
    private String nombre;
    private String modelo;
    private String marca;

    public AireAcondicionado(String nombre, String modelo, String marca) {
        this.nombre = nombre;
        this.modelo = modelo;
        this.marca = marca;
    }

    public static void main(String[] args) {
        AireAcondicionado aa1 = new AireAcondicionado("Aire Acondicionado", "ArtCool", "LG");
        AireAcondicionado aa2 = new AireAcondicionado("Aire Acondicionado", "Minisplit Inventer", "Panasonic");
        AireAcondicionado aa3 = new AireAcondicionado("Aire Acondicionado", "WindFree",  "Samsung");
        AireAcondicionado aa4 = new AireAcondicionado("Aire Acondicionado", "KE WIFI", "Fujitsu");
        AireAcondicionado aa5 = new AireAcondicionado("Aire Acondicionado", "Split", "Daikin");

        System.out.println("Aire Acondicionado 1 creada: ");
        System.out.println("Nombre: " + aa1.nombre + " " + aa1.marca);
        System.out.println("Modelo: " + aa1.modelo + "\n");

        System.out.println("Aire Acondicionado 2 creada: ");
        System.out.println("Nombre: " + aa2.nombre + " " + aa2.marca);
        System.out.println("Modelo: " + aa2.modelo + "\n");

        System.out.println("Aire Acondicionado 3 creada: ");
        System.out.println("Nombre: " + aa3.nombre + " " + aa3.marca);
        System.out.println("Modelo: " + aa3.modelo + "\n");

        System.out.println("Aire Acondicionado 4 creada: ");
        System.out.println("Nombre: " + aa4.nombre + " " + aa4.marca);
        System.out.println("Modelo: " + aa4.modelo + "\n");

        System.out.println("Aire Acondicionado 5 creada: ");
        System.out.println("Nombre: " + aa5.nombre + " " +  aa5.marca);
        System.out.println("Modelo: " + aa5.modelo + "\n");
    }
}
