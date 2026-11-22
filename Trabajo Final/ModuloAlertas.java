public class ModuloAlertas {

    private String[] alertas;
    private int cantidadAlertas;

    public ModuloAlertas(int capacidad) {
        this.alertas = new String[capacidad];
        this.cantidadAlertas = 0;
    }

    public void notificarFalla(String componente, String descripcion) {
        String mensaje = componente + ": " + descripcion;
        System.out.println("[ALERTA -> Mantenimiento] " + mensaje);
        if (cantidadAlertas < alertas.length) {
            alertas[cantidadAlertas] = mensaje;
            cantidadAlertas = cantidadAlertas + 1;
        }
    }

    public void mostrarAlertas() {
        System.out.println("===== ALERTAS DE MANTENIMIENTO =====");
        if (cantidadAlertas == 0) {
            System.out.println("No hay alertas");
        }
        for (int i = 0; i < cantidadAlertas; i++) {
            System.out.println((i + 1) + ". " + alertas[i]);
        }
    }

    public int getCantidadAlertas() {
        return cantidadAlertas;
    }

    public String toString() {
        return "ModuloAlertas{cantidadAlertas=" + cantidadAlertas + "}";
    }
}