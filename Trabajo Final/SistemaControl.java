public class SistemaControl {

   private Piso[] pisos;
   private Ascensor ascensor;
   private ModuloAlertas alertas;
   private RegistroActividad registro;

   public SistemaControl(int cantidadPisos) {

      this.pisos = new Piso[cantidadPisos];
      for (int i = 0; i < cantidadPisos; i++) {
         pisos[i] = new Piso(i + 1, "Piso " + (i + 1) + " del edificio", this);
      }
      this.ascensor = new Ascensor("Ascensor 1", cantidadPisos, this);
      this.alertas = new ModuloAlertas(50);
      this.registro = new RegistroActividad(200);
   }

   public void solicitarAscensor(int numeroPiso, String direccion) {
      System.out.println("[Sistema] Llamada desde el piso " + numeroPiso + " para " + direccion);
      registro.registrarEvento("Llamada desde el piso " + numeroPiso + " para " + direccion);
      atenderSolicitud(numeroPiso);
   }

   public void seleccionarDestino(int numeroPiso) {
      System.out.println("[Sistema] Destino seleccionado: piso " + numeroPiso);
      registro.registrarEvento("Destino seleccionado: piso " + numeroPiso);
      atenderSolicitud(numeroPiso);
   }

   private void atenderSolicitud(int numeroPiso) {
      if (ascensor.getEstado().equals("EMERGENCIA")) {
         System.out.println("[Sistema] Ascensor en emergencia: solicitud ignorada");
      } else if (numeroPiso < 1 || numeroPiso > pisos.length) {
         System.out.println("[Sistema] El piso " + numeroPiso + " no existe");
      } else if (numeroPiso == ascensor.getPisoActual()) {
         llegarAPiso(numeroPiso); // ya está ahí: solo abre las puertas
      } else {
         ascensor.agregarParada(numeroPiso);
      }
   }

   public void mantenerPuertasAbiertas(int segundos) {
      System.out.println("[Sistema] Mantener puertas abiertas " + segundos + " segundos");
      ascensor.getPuerta().mantenerAbierta(segundos);
      getPiso(ascensor.getPisoActual()).getPuerta().mantenerAbierta(segundos);
      registro.registrarEvento("Puertas abiertas " + segundos + " segundos más");
   }

   public void procesarSolicitudes() {
      boolean puedeMoverse = true;
      while (ascensor.tieneParadas() && puedeMoverse) {
         if (ascensor.tieneFalla()) {
            activarEmergencia("Falla en el movimiento del ascensor");
            puedeMoverse = false;
         } else if (!cerrarPuertas()) {
            System.out.println("[Sistema] No se puede mover: hay un obstáculo en la puerta");
            puedeMoverse = false;
         } else {
            ascensor.actualizarDireccion();
            ascensor.moverUnPiso();
            registro.sumarPisoRecorrido();
            if (ascensor.debeDetenerseAqui()) {
               llegarAPiso(ascensor.getPisoActual());
            }
         }
      }
   }

   public void llegarAPiso(int numeroPiso) {
      Piso piso = getPiso(numeroPiso);
      ascensor.setEstado("DETENIDO");
      ascensor.quitarParada(numeroPiso);
      System.out.println(">> El ascensor llegó al piso " + numeroPiso);
      ascensor.getPuerta().abrir();
      piso.getPuerta().abrir();
      // Apaga los botones que ya se atendieron
      ascensor.getBotonDestino(numeroPiso).apagar();
      piso.getBotonSubir().apagar();
      piso.getBotonBajar().apagar();
      registro.registrarEvento("Llegó al piso " + numeroPiso);
   }

   public boolean cerrarPuertas() {
      Piso piso = getPiso(ascensor.getPisoActual());
      boolean cerroAscensor = true;
      boolean cerroPiso = true;
      if (ascensor.getPuerta().estaAbierta()) {
         cerroAscensor = ascensor.getPuerta().cerrar();
      }
      if (piso.getPuerta().estaAbierta()) {
         cerroPiso = piso.getPuerta().cerrar();
      }
      return cerroAscensor && cerroPiso;
   }

   public void verificarFallas() {
      System.out.println("[Sistema] Revisando fallas...");
      for (int i = 0; i < pisos.length; i++) {
         revisarBoton(pisos[i].getBotonSubir());
         revisarBoton(pisos[i].getBotonBajar());
         revisarPuerta(pisos[i].getPuerta());
         revisarBoton(ascensor.getBotonDestino(i + 1));
      }
      revisarBoton(ascensor.getBotonMantener());
      revisarPuerta(ascensor.getPuerta());
   }

   private void revisarBoton(Boton boton) {
      if (boton.tieneFalla()) {
         alertas.notificarFalla("Botón " + boton.getId(), "no responde");
      }
   }

   private void revisarPuerta(Puerta puerta) {
      if (puerta.tieneFalla()) {
         alertas.notificarFalla(puerta.getId(), "está dañada");
      }
   }

   public void activarEmergencia(String motivo) {
      System.out.println("!!! EMERGENCIA: " + motivo);
      ascensor.setEstado("EMERGENCIA");
      ascensor.setDireccion("QUIETO");
      alertas.notificarFalla(ascensor.getId(), motivo);
      // Como el ascensor avanza piso por piso, el más cercano es donde está ahora
      System.out.println("El ascensor se detiene en el piso " + ascensor.getPisoActual());
      ascensor.getPuerta().abrir();
      getPiso(ascensor.getPisoActual()).getPuerta().abrir();
      registro.registrarEvento("EMERGENCIA en el piso " + ascensor.getPisoActual() + ": " + motivo);
   }

   public Piso getPiso(int numeroPiso) {
      return pisos[numeroPiso - 1];
   }

   public Ascensor getAscensor() {
      return ascensor;
   }

   public ModuloAlertas getAlertas() {
      return alertas;
   }

   public RegistroActividad getRegistro() {
      return registro;
   }

   public String toString() {
      return "SistemaControl{pisos=" + pisos.length + ", " + ascensor + "}";
   }
}