public class Coche {
    public static void main(String[] args) {
        Coche coche = new Coche();
        InformacionCoche info = new InformacionCoche("Londres", "Mar", 1990);

        System.out.println("Informacion del coche");
        System.out.println("==========================");
        System.out.println("Marca: " +info.getMarca());
        System.out.println("Modelo: " +info.getModelo());
        System.out.println("Anio: " +info.getAnio());
    }
}
