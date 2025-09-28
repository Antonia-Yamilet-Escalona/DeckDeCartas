public class Card {
    String palo;  // Tréboles, Corazones, Picas, Diamantes
    String color; // Rojo, Negro
    String valor; // 2-10, A, J, Q, K

    public Card(String palo, String color, String valor) {
        this.palo = palo;
        this.color = color;
        this.valor = valor;
    }

    @Override
    public String toString() {
        return palo + "," + color + "," + valor;
    }
}
