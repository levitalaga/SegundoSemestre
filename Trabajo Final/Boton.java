public abstract class Boton {

    private String id;
    private boolean iluminado;
    private boolean conFalla;
    protected SistemaControl sistema;

    public Boton(String id, SistemaControl sistema) {
        this.id = id;
        this.iluminado = false;
        this.conFalla = false;
        this.sistema = sistema;
    }

    public abstract void presionar();

    public void iluminar() {
        this.iluminado = true;
        System.out.println("[LUZ] Botón " + id + " encendido");
    }

    public void apagar() {
        this.iluminado = false;
    }

    public void emitirSonido() {
        System.out.println("[BIP] Botón " + id + " hace sonido");
    }

    public String getId() {
        return id;
    }

    public boolean estaIluminado() {
        return iluminado;
    }

    public void simularFalla() {
        this.conFalla = true;
    }

    public boolean tieneFalla() {
        return conFalla;
    }

    public String toString() {
        return "id=" + id + ", iluminado=" + iluminado + ", conFalla=" + conFalla;
    }
}