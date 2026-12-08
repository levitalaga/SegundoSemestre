import java.util.Random;
import java.util.Scanner;

class Personaje {
    private String nombre;
    private int puntosDeVida;
    private final int DANO_MINIMO = 10;
    private final int DANO_MAXIMO = 30;
    private Random random = new Random();

    public Personaje(String nombre, int puntosDeVida) {
        this.nombre = nombre;
        this.puntosDeVida = puntosDeVida;
    }

    public void atacar(Personaje oponente) {
        int dano = random.nextInt((DANO_MAXIMO - DANO_MINIMO) + 1) + DANO_MINIMO;
        oponente.recibirDano(dano);
        System.out.println(nombre + " " + getTipoAtaque() + " a " + oponente.getNombre()
                + " causando " + dano + " puntos de dano.");
    }

    public String getTipoAtaque() {
        return "ataca";
    }

    public void recibirDano(int dano) {
        puntosDeVida -= dano;
        if (puntosDeVida < 0) {
            puntosDeVida = 0;
        }
    }

    public boolean estaVivo() {
        return puntosDeVida > 0;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPuntosDeVida() {
        return puntosDeVida;
    }
}

class Guerrero extends Personaje {
    public Guerrero(String nombre) {
        super(nombre, 120);
    }

    public String getTipoAtaque() {
        return "golpea con su espada";
    }
}

class Mago extends Personaje {
    public Mago(String nombre) {
        super(nombre, 90);
    }

    public String getTipoAtaque() {
        return "lanza un hechizo";
    }
}

public class JuegoLucha {
    private Personaje jugador1;
    private Personaje jugador2;

    public JuegoLucha(Personaje jugador1, Personaje jugador2) {
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;
    }

    public void iniciarPelea() {
        System.out.println("La pelea comienza entre " + jugador1.getNombre()
                + " y " + jugador2.getNombre() + "...");

        while (jugador1.estaVivo() && jugador2.estaVivo()) {
            turno(jugador1, jugador2);
            if (jugador2.estaVivo()) {
                turno(jugador2, jugador1);
            }
        }

        if (jugador1.estaVivo()) {
            System.out.println(jugador1.getNombre() + " ha ganado la pelea.");
        } else {
            System.out.println(jugador2.getNombre() + " ha ganado la pelea.");
        }
    }

    private void turno(Personaje atacante, Personaje defensor) {
        System.out.println("Turno de " + atacante.getNombre() + ". Puntos de vida de "
                + defensor.getNombre() + ": " + defensor.getPuntosDeVida());
        atacante.atacar(defensor);
        System.out.println(defensor.getNombre() + " ahora tiene "
                + defensor.getPuntosDeVida() + " puntos de vida.");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Introduce el nombre del jugador 1: ");
        String nombre1 = scanner.nextLine();
        System.out.print("Introduce el nombre del jugador 2: ");
        String nombre2 = scanner.nextLine();

        JuegoLucha juego = new JuegoLucha(new Guerrero(nombre1), new Mago(nombre2));
        juego.iniciarPelea();
    }
}