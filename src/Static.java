import java.util.ArrayList;

public class Static {
    private ArrayList<Card> cards = new ArrayList<>();   // Твои карты

    public void addCard(Card card) {
        cards.add(card);        // Положить карту
    }

    public ArrayList<Card> getCards() {
        return cards;           // Посмотреть все карты
    }
    private int hpPlayer = 0;
    private int hpElcin = 0;

    private Drink alcho1 = Drink.getRandomDrink();
    private Drink alcho2 = Drink.getRandomDrink();
    private Drink alcho3 = Drink.getRandomDrink();

    public void changeDrinks() {
        strength1 = alcho1.getStrength();
        strength2 = alcho2.getStrength();
        strength3 = alcho3.getStrength();
    }
    private int strength1 = alcho1.getStrength();
    private int strength2 = alcho2.getStrength();
    private int strength3 = alcho3.getStrength();

    public int getStrength(int number) {
        if (number == 1) return strength1;
        if (number == 2) return strength2;
        return strength3;
    }

    public int getHpPlayer() {
        return hpPlayer;
    }

    public void setHpPlayer(int hpPlayer) {
        this.hpPlayer = hpPlayer;
    }

    public int getHpElcin() {
        return hpElcin;
    }

    public void setHpElcin(int hpElcin) {
        this.hpElcin = hpElcin;
    }

    public Drink getAlcho1() {
        return alcho1;
    }

    public Drink getAlcho2() {
        return alcho2;
    }

    public Drink getAlcho3() {
        return alcho3;
    }
}
