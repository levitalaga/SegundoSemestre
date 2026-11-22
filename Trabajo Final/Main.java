public class Main {
    public static void main(String[] args) {
        System.out.println("===== SISTEMA DE ASCENSORES INICIADO =====");
        SistemaControl sistema = new SistemaControl(5);
        Ascensor ascensor = sistema.getAscensor();
        System.out.println(ascensor);

        System.out.println("\n--- PRUEBA 1: alguien en el piso 3 quiere subir ---");
        sistema.getPiso(3).getBotonSubir().presionar();
        sistema.procesarSolicitudes();

        System.out.println("\n--- PRUEBA 2: va subiendo; piden el piso 5 y llaman desde el 2 ---");
        ascensor.getBotonDestino(5).presionar();
        sistema.getPiso(2).getBotonBajar().presionar();
        sistema.procesarSolicitudes(); // primero va al 5 y DESPUÉS baja al 2

        System.out.println("\n--- PRUEBA 3: alguien se atraviesa en la puerta ---");
        ascensor.getBotonDestino(4).presionar();
        ascensor.getPuerta().getSensor().simularObstaculo(true);
        sistema.procesarSolicitudes(); // no se mueve
        ascensor.getPuerta().getSensor().simularObstaculo(false);
        sistema.procesarSolicitudes(); // ahora sí

        System.out.println("\n--- PRUEBA 4: botón de mantener puertas abiertas ---");
        ascensor.getBotonMantener().presionar();

        System.out.println("\n--- PRUEBA 5: un botón dañado ---");
        sistema.getPiso(5).getBotonBajar().simularFalla();
        sistema.getPiso(5).getBotonBajar().presionar();
        sistema.verificarFallas();

        System.out.println("\n--- PRUEBA 6: el ascensor se daña ---");
        ascensor.getBotonDestino(1).presionar();
        ascensor.simularFalla();
        sistema.procesarSolicitudes();
        ascensor.getBotonDestino(2).presionar();

        System.out.println();
        sistema.getAlertas().mostrarAlertas();
        System.out.println();
        sistema.getRegistro().mostrarReporte();
        System.out.println();
        System.out.println(ascensor);
    }
}