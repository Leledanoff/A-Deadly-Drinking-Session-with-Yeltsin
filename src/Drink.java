import java.util.Random;

public enum Drink {
    VODKA("Водка", 15, 20, false, Card.DRIVE),
    ETHANOL("Этиловый спирт", 10, 20, false, Card.REFACTORY),
    SPIRT("Спирт", 5, 5, false, Card.ILUSSION),
    COCALOCA("Кокалока", 1, 15, false, Card.TWOLIVE),

    WINE("Вино", 0, 55, true, Card.CHECKING),
    WHISKEY("Виски", 0, 20, true, Card.CHECKING),
    CHAMPAGNE("Шампанское", 0, 25, true, Card.CHECKING);

    private final String name; //Название напитка
    private final int strength; //Крепость напитка
    private final int probability; //Вероятность выпадения напитка.
    private final boolean randomStrength;
    private final Card card;

    Drink(String name, int strength,
          int probability, boolean randomStrength, Card card) {
        this.name = name;
        this.strength = strength;
        this.probability = probability;
        this.randomStrength = randomStrength;
        this.card = card;
    }


    public static Drink getRandomDrink() {
        int total = 0;

        for (Drink drink : values()) {
            total += drink.getProbability();
        }

        int random = new Random().nextInt(total);

        for (Drink drink : values()) {
            random -= drink.getProbability();

            if (random < 0) {
                return drink;
            }
        }

        return null;
    }
    public String getName() {
        return name;
    }

    public int getStrength() {
        if (randomStrength == true) {
            return new Random().nextInt(5) + 1;
        }
        return strength;
    }
    public Card getCard() {
        return card;
    }
    public int getProbability() {
        return probability;
    }
}

