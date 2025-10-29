
public class JugadorBaloncesto {

    private String colorPiel;
    private String colorPelo;
    private String colorBola;
    private String colorRopa;
    private String colorZapatos;


    public JugadorBaloncesto(String colorPiel, String colorPelo, String colorBola, String colorRopa, String colorZapatos) {
        this.colorPiel = colorPiel;
        this.colorPelo = colorPelo;
        this.colorBola = colorBola;
        this.colorRopa = colorRopa;
        this.colorZapatos = colorZapatos;
    }


    public String getColorPiel() { return colorPiel; }
    public void setColorPiel(String colorPiel) { this.colorPiel = colorPiel; }

    public String getColorPelo() { return colorPelo; }
    public void setColorPelo(String colorPelo) { this.colorPelo = colorPelo; }

    public String getColorBola() { return colorBola; }
    public void setColorBola(String colorBola) { this.colorBola = colorBola; }

    public String getColorRopa() { return colorRopa; }
    public void setColorRopa(String colorRopa) { this.colorRopa = colorRopa; }

    public String getColorZapatos() { return colorZapatos; }
    public void setColorZapatos(String colorZapatos) { this.colorZapatos = colorZapatos; }

    // MÉTODOS DIFERENTES A GETTERS Y SETTERS
    public void lanzarBalon() {
        System.out.println("El jugador lanza la pelota hacia la canasta.");
    }

    public void correr() {
        System.out.println("El jugador corre y salta con energía.");
    }

    public void encestar() {
        System.out.println("¡Encestó con precisión!");
    }


public void celebrar() {
    System.out.println("Levanta los brazos y grita de emoción.");
}

public void mostrarColores() {
    System.out.println("Piel: " + colorPiel + ", Pelo: " + colorPelo + ", Bola: " + colorBola +
            ", Ropa: " + colorRopa + ", Zapatos: " + colorZapatos);
}
}