import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Deck {
    private List<Card> cards;
    private List<Card> dealtCards;

    /**
     * Inicia el Deck con las 52 cartas de poker.
     */
    public Deck() {
        cards = new ArrayList<>();
        dealtCards = new ArrayList<>();

        String[] palos = {"Tréboles", "Corazones", "Picas", "Diamantes"};
        String[] valores = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "A", "J", "Q", "K"};

        for (String palo : palos) {
            String color = (palo.equals("Corazones") || palo.equals("Diamantes")) ? "Rojo" : "Negro";
            for (String valor : valores) {
                cards.add(new Card(palo, color, valor));
            }
        }
    }

    // --- Métodos ---

    public void shuffle() {
        Collections.shuffle(cards);
        System.out.println("Se mezcló el Deck.");
    }

    public void head() {
        if (cards.isEmpty()) {
            System.out.println("No quedan cartas en el deck.");
            return;
        }
        Card carta = cards.remove(0); // Remueve el elemento en el índice 0
        System.out.println(carta);
        System.out.println("Quedan " + cards.size() + " cartas en deck");
    }

    public void pick() {
        if (cards.isEmpty()) {
            System.out.println("No quedan cartas en el deck.");
            return;
        }
        Random random = new Random();
        Card carta = cards.remove(random.nextInt(cards.size()));
        System.out.println(carta);
        System.out.println("Quedan " + cards.size() + " cartas en deck");
    }

    public void hand() {
        if (cards.size() < 5) {
            System.out.println("No hay suficientes cartas para repartir una mano.");
            return;
        }
        for (int i = 0; i < 5; i++) {
            Card carta = cards.remove(0);
            System.out.println(carta);
        }
        System.out.println("Quedan " + cards.size() + " cartas en deck");
    }

    //  Método principal
    public static void main(String[] args) {
        Deck miDeck = new Deck();

        System.out.println("--- Mezclando el Deck ---");
        miDeck.shuffle();
        System.out.println("\n--- Sacando la primera carta (head) ---");
        miDeck.head();
        System.out.println("\n--- Sacando una carta al azar (pick) ---");
        miDeck.pick();
        System.out.println("\n--- Repartiendo una mano de 5 cartas (hand) ---");
        miDeck.hand();
    }
}