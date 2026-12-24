import java.util.Scanner;

public class Interface {
    public static int printInterface() {
        String elcin = "Ельцин";
        String start = "1. Старт";
        String exit = "0. Выход";
        int width = 80;
        Scanner enter = new Scanner(System.in);
        int spaces = (width - elcin.length()) / 2;
        System.out.println(" ".repeat(spaces) + elcin);

        System.out.println();
        System.out.println(" ".repeat(spaces) + start);
        System.out.println();
        System.out.println(" ".repeat(spaces) + exit);
        System.out.print("Выбирай:");
        int write = enter.nextInt();
        return write;
    }
    public static void transportInterface(String start, String exit, int write, String elcin,int width,int spaces){
        if(write == 1){
             Mechanic.play(elcin, width, spaces);

        } else if(write == 0){
            return;
        }else {
            System.out.println("Ошибка, такого пункта нет!");
        }
    }
    public static void gameInterface(String elcin, int width, int spaces, Static hp){
        System.out.println(" ".repeat(spaces) + elcin);

        String margin = " ".repeat(width - 72); // Отступ от левого края
        String gap = " ".repeat(57);            // Расстояние между полосками

        System.out.println(margin + "┌─┐" + gap + "┌─┐");

        for (int i = 0; i < 2; i++) {           // 10 = высота полоски
            System.out.println(margin + "│ │" + gap + "│ │");
        }
        String left = " ".repeat(17);
        String right = " ".repeat(17);

        String walls   = "│   │    │   │    │   │";
        String bottom  = "└───┘    └───┘    └───┘";
        String numbers = "  1        2        3  ";

        for (int i = 0; i < 8; i++) {                // Таже фигня, что и выше
            String middle = gap;

            if (i == 4) {                  // Стенки: 2 строки
                middle = left + walls + right;
            } else if (i == 5) {
                middle = left + bottom + right;
            } else if (i == 6) {
                middle = left + numbers + right;
            }

            System.out.println(margin + "│ │" + middle + "│ │");
        }
        String dap = " ".repeat(52);
        String dargin = " ".repeat(width - 75);
        System.out.println(margin + "└─┘" + gap + "└─┘");
        System.out.println(dargin + "Ельцин:" + hp.getHpElcin() +"/25" + dap + "Игрок:" + hp.getHpPlayer() + "/15");
    }
    public static void gameOverInterface(int over){
        switch (over){
            case 1:
                System.out.println("Молодец, ты смог перепить Ельцина!");
                break;
            case 2:
                System.out.println("Ничья... Попробуем ещё раз?");
                 break;
            case 3:
                System.out.println("Ты проиграл, теперь ты вечный раб Ельцина!");
                break;
        }
    }
}