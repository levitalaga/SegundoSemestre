public class RegistroActividad {

    private String[] eventos;
    private int cantidadEventos;
    private int pisosRecorridos;
    private int segundosFuncionamiento;

    public RegistroActividad(int capacidad) {
        this.eventos = new String[capacidad];
        this.cantidadEventos = 0;
        this.pisosRecorridos = 0;
        this.segundosFuncionamiento = 0;
    }

    public void registrarEvento(String descripcion) {
        if (cantidadEventos < eventos.length) {
            eventos[cantidadEventos] = descripcion;
            cantidadEventos = cantidadEventos + 1;
        }
    }

    public void sumarPisoRecorrido() {
        pisosRecorridos = pisosRecorridos + 1;
        segundosFuncionamiento = segundosFuncionamiento + 3;
    }

    public int getPisosRecorridos() {
        return pisosRecorridos;
    }

    public int getSegundosFuncionamiento() {
        return segundosFuncionamiento;
    }

    public void mostrarReporte() {
        System.out.println("===== REGISTRO DE ACTIVIDAD =====");
        for (int i = 0; i < cantidadEventos; i++) {
            System.out.println((i + 1) + ". " + eventos[i]);
        }
        System.out.println("Pisos recorridos: " + pisosRecorridos);
        System.out.println("Tiempo de funcionamiento: " + segundosFuncionamiento + " segundos");
    }

    public String toString() {
        return "RegistroActividad{eventos=" + cantidadEventos + ", pisosRecorridos=" + pisosRecorridos
                + ", segundos=" + segundosFuncionamiento + "}";
    }
}