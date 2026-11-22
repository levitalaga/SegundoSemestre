public class BotonMantenerPuertas extends Boton {

    private int segundosExtra;

    public BotonMantenerPuertas(String id, int segundosExtra, SistemaControl sistema) {
        super(id, sistema);
        this.segundosExtra = segundosExtra;
    }

    public void presionar() {
        if (tieneFalla()) {
            System.out.println("Botón " + getId() + " dañado: no responde");
        } else {
            iluminar();
            emitirSonido();
            sistema.mantenerPuertasAbiertas(segundosExtra);
        }
    }

    public String toString() {
        return "BotonMantenerPuertas{segundos=" + segundosExtra + ", " + super.toString() + "}";
    }
}