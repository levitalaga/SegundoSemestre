public class BotonPiso extends Boton {

    private int numeroPiso;
    private String direccion;

    public BotonPiso(String id, int numeroPiso, String direccion, SistemaControl sistema) {
        super(id, sistema);
        this.numeroPiso = numeroPiso;
        this.direccion = direccion;
    }

    public void presionar() {
        if (tieneFalla()) {
            System.out.println("Botón " + getId() + " dañado: no responde");
        } else {
            iluminar();
            emitirSonido();
            sistema.solicitarAscensor(numeroPiso, direccion);
        }
    }

    public int getNumeroPiso() {
        return numeroPiso;
    }

    public String getDireccion() {
        return direccion;
    }

    public String toString() {
        return "BotonPiso{piso=" + numeroPiso + ", direccion=" + direccion + ", " + super.toString() + "}";
    }
}