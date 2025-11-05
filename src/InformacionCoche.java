public class InformacionCoche {
    private String marca;
    private String modelo;
    private int anio;

    public InformacionCoche(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
    }
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        if (anio >= 1886) {
            System.out.println("El coche es mayor a 1886");
        }else  {
            System.out.println("El coche es menor a 1886");
        }
        return anio;
    }
    public void setAnio(int anio) {
        this.anio = anio;
    }
    public void infoCoche(){
        System.out.println("Marca: "+marca);
        System.out.println("Modelo: "+modelo);
        System.out.println("Anio: "+anio);
    }
}
