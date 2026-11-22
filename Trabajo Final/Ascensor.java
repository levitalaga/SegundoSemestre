public class Ascensor {

    private String id;
    private int pisoActual;
    private String direccion;
    private String estado;
    private boolean[] paradas;
    private boolean conFalla;
    private Puerta puerta;
    private BotonAscensor[] botonesDestino;
    private BotonMantenerPuertas botonMantener;

    public Ascensor(String id, int cantidadPisos, SistemaControl sistema) {
        this.id = id;
        this.pisoActual = 1;
        this.direccion = "QUIETO";
        this.estado = "DETENIDO";
        this.paradas = new boolean[cantidadPisos];
        this.conFalla = false;
        this.puerta = new Puerta("Puerta del ascensor");

        this.botonesDestino = new BotonAscensor[cantidadPisos];
        for (int i = 0; i < cantidadPisos; i++) {
            botonesDestino[i] = new BotonAscensor("A-" + (i + 1), i + 1, sistema);
        }
        this.botonMantener = new BotonMantenerPuertas("A-MANTENER", 10, sistema);
    }

    public void agregarParada(int numeroPiso) {
        paradas[numeroPiso - 1] = true;
    }

    public void quitarParada(int numeroPiso) {
        paradas[numeroPiso - 1] = false;
    }

    public boolean tieneParadas() {
        for (int i = 0; i < paradas.length; i++) {
            if (paradas[i]) {
                return true;
            }
        }
        return false;
    }

    public boolean hayParadasArriba() {
        for (int i = pisoActual; i < paradas.length; i++) {
            if (paradas[i]) {
                return true;
            }
        }
        return false;
    }

    public boolean hayParadasAbajo() {
        for (int i = 0; i < pisoActual - 1; i++) {
            if (paradas[i]) {
                return true;
            }
        }
        return false;
    }

    public boolean debeDetenerseAqui() {
        return paradas[pisoActual - 1];
    }

    public void actualizarDireccion() {
        boolean sigueSubiendo = direccion.equals("SUBIR") && hayParadasArriba();
        boolean sigueBajando = direccion.equals("BAJAR") && hayParadasAbajo();

        if (!sigueSubiendo && !sigueBajando) {
            if (hayParadasArriba()) {
                setDireccion("SUBIR");
            } else if (hayParadasAbajo()) {
                setDireccion("BAJAR");
            } else {
                setDireccion("QUIETO");
            }
        }
    }

    public void moverUnPiso() {
        if (direccion.equals("SUBIR")) {
            pisoActual = pisoActual + 1;
            estado = "EN_MOVIMIENTO";
            System.out.println("Ascensor sube al piso " + pisoActual);
        } else if (direccion.equals("BAJAR")) {
            pisoActual = pisoActual - 1;
            estado = "EN_MOVIMIENTO";
            System.out.println("Ascensor baja al piso " + pisoActual);
        }
    }

    public String getId() {
        return id;
    }

    public int getPisoActual() {
        return pisoActual;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        if (direccion.equals("SUBIR") || direccion.equals("BAJAR") || direccion.equals("QUIETO")) {
            this.direccion = direccion;
        } else {
            System.out.println("Dirección no válida: " + direccion);
        }
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado.equals("DETENIDO") || estado.equals("EN_MOVIMIENTO") || estado.equals("EMERGENCIA")) {
            this.estado = estado;
        } else {
            System.out.println("Estado no válido: " + estado);
        }
    }

    public Puerta getPuerta() {
        return puerta;
    }

    public BotonAscensor getBotonDestino(int numeroPiso) {
        return botonesDestino[numeroPiso - 1];
    }

    public BotonMantenerPuertas getBotonMantener() {
        return botonMantener;
    }

    public void simularFalla() {
        this.conFalla = true;
    }

    public boolean tieneFalla() {
        return conFalla;
    }

    public String toString() {
        return "Ascensor{id=" + id + ", piso=" + pisoActual + ", direccion=" + direccion
                + ", estado=" + estado + "}";
    }
}