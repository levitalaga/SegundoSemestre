public class Piso {

    private int numero;
    private String ubicacion;
    private BotonPiso botonSubir;
    private BotonPiso botonBajar;
    private Puerta puerta;

    public Piso(int numero, String ubicacion, SistemaControl sistema) {
        this.numero = numero;
        this.ubicacion = ubicacion;

        this.botonSubir = new BotonPiso("P" + numero + "-SUBIR", numero, "SUBIR", sistema);
        this.botonBajar = new BotonPiso("P" + numero + "-BAJAR", numero, "BAJAR", sistema);
        this.puerta = new Puerta("Puerta del piso " + numero);
    }

    public int getNumero() {
        return numero;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public BotonPiso getBotonSubir() {
        return botonSubir;
    }

    public BotonPiso getBotonBajar() {
        return botonBajar;
    }

    public Puerta getPuerta() {
        return puerta;
    }

    public String toString() {
        return "Piso{numero=" + numero + ", ubicacion=" + ubicacion + "}";
    }
}