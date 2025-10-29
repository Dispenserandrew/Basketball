//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {
    public static void main(String[] args) {


        JugadorBaloncesto jugador1 = new JugadorBaloncesto("negra", "negro", "naranja", "azul", "azul con suela negra");
        JugadorBaloncesto jugador2 = new JugadorBaloncesto("trigueña", "castaño", "roja", "verde", "blancos");
        JugadorBaloncesto jugador3 = new JugadorBaloncesto("clara", "rubio", "amarilla", "roja", "negros");


        System.out.println("Color del balón del jugador 1: " + jugador1.getColorBola());
        System.out.println("Color del balón del jugador 2: " + jugador2.getColorBola());
        System.out.println("Color del balón del jugador 3: " + jugador3.getColorBola());


        jugador1.correr();
        jugador2.lanzarBalon();
        jugador3.celebrar();
    }
}
