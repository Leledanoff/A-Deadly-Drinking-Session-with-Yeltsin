import java.util.ArrayList;
import java.util.Scanner;
import java.util.Random;

public class Mechanic {
    public static void play(String elcin, int width, int spaces) {
        Scanner enter = new Scanner(System.in);
        Static alcohole = new Static();
        Static hp = new Static();

        while (true){
            Interface.gameInterface(elcin, width, spaces, hp);
            System.out.println("1-3. Выбрать напиток 4. Карта  0. Выход");

            int press = enter.nextInt();
            if(press == 0){
                break;
            }
            if (press == 4) {                  // Новое: использовать карту
                useCard(hp, enter);
            }
            if(press >= 1 && press <= 3) {
                int before = hp.getHpPlayer();             // 1. запомнили счёт
                hpMechanic(hp, hp, press);                 // 2. ты выпил
                int strength = hp.getHpPlayer() - before;  // 3. посчитали прибавку
                giveCard(hp, press, strength);             // 4. сообщение и карта
                elcinChange(hp, press);                           // 5. пьёт Ельцин
                hp.changeDrinks();
            }
            if(gameOver(hp)){
                break;
            }

        }

    }

    public static void hpMechanic(Static alcohole, Static hp, int press) {
        hp.setHpPlayer(hp.getHpPlayer() + alcohole.getStrength(press));
    }

    public static void giveCard(Static hp, int press, int strength) {
        Drink drink;

        if (press == 1) {
            drink = hp.getAlcho1();
        } else if (press == 2) {
            drink = hp.getAlcho2();
        } else {
            drink = hp.getAlcho3();
        }

        Card card = drink.getCard();
        hp.addCard(card);

        System.out.println("Ты выпил: " + drink.getName() + " (+" + strength + ")");

        if (hp.getHpPlayer() >= 15) {   // Проиграл (или ничья)
            return;                     // Карту не выдаём
        }

        System.out.println("Получена карта: " + card.getName());

        System.out.println("Все твои карты:");
        for (Card c : hp.getCards()) {
            System.out.println("- " + c.getName());
        }
    }
    public static boolean gameOver(Static hp){
        boolean playerDrunk = hp.getHpPlayer() >= 15;
        boolean elcinDrunk = hp.getHpElcin() >= 25;

        if (playerDrunk && elcinDrunk) {
            Interface.gameOverInterface(2);   // Ничья
        } else if (elcinDrunk) {
            Interface.gameOverInterface(1);   // Победа
        } else if (playerDrunk) {
            Interface.gameOverInterface(3);   // Проигрыш
        } else {
            return false;                     // Никто не набухался, играем дальше
        }
        return true;
    }
    public static void elcinChange(Static hp, int press){
        int choice;
        Drink drink;
        do{
            choice = new Random().nextInt(3) + 1; // Выбрал стакан
        }while (choice == press);     // Если занята, выбирает снова

        switch (choice) {
            case 1:
                drink = hp.getAlcho1();
                break;
            case 2:
                drink = hp.getAlcho2();
                break;
            case 3:
            default:
                drink = hp.getAlcho3();
                break;
        }

        int strength = hp.getStrength(choice);
        hp.setHpElcin(hp.getHpElcin() + strength);
        System.out.println("Ельцин выпил стакан " + choice + ": " + drink.getName() + " (+" + strength + ")");
    }
    public static void useCard(Static hp, Scanner enter){
        ArrayList<Card> cards = hp.getCards();

        if (cards.isEmpty()) {                    // Список пустой
            System.out.println("У тебя нет карт!");
            return;
        }

        for (int i = 0; i < cards.size(); i++) {
            System.out.println((i + 1) + ". " + cards.get(i).getName());
        }
        System.out.println("Номер карты:");

        int number = enter.nextInt();
        if (number < 1 || number > cards.size()) {
            System.out.println("Такой карты нет!");
            return;
        }

        Card card = cards.remove(number - 1);     // Достали и убрали из списка

        switch (card) {
            case CHECKING:      // Проверка стаканов
                System.out.println("1: " + hp.getAlcho1().getName() + " (+" + hp.getStrength(1) + ")");
                System.out.println("2: " + hp.getAlcho2().getName() + " (+" + hp.getStrength(2) + ")");
                System.out.println("3: " + hp.getAlcho3().getName() + " (+" + hp.getStrength(3) + ")");
                break;
            case DRIVE:        // Ельцину +3
                hp.setHpElcin(hp.getHpElcin() + 3);
                break;
            case REFACTORY:    // -3 игроку
                hp.setHpPlayer(Math.max(0, hp.getHpPlayer() - 3));
                break;
            case TWOLIVE:      // Обнуление счёта
                hp.setHpPlayer(0);
                break;
            case ILUSSION:     // Замена напитков
                hp.changeDrinks();
                System.out.println("Напитки в стаканах изменились!");
                break;
        }
    }
}