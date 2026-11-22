public class BotonAscensor extends Boton {

    private int pisoDestino;

    public BotonAscensor(String id, int pisoDestino, SistemaControl sistema) {
        super(id, sistema);
        this.pisoDestino = pisoDestino;
    }

    public void presionar() {
        if (tieneFalla()) {
            System.out.println("Botón " + getId() + " dañado: no responde");
        } else {
            iluminar();
            emitirSonido();
            sistema.seleccionarDestino(pisoDestino);
        }
    }

    public int getPisoDestino() {
        return pisoDestino;
    }

    public String toString() {
        return "BotonAscensor{destino=" + pisoDestino + ", " + super.toString() + "}";
    }
}