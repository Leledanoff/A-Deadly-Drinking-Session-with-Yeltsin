class Main {
    public static void main(String[] args){
        String elcin = "Ельцин";
        String start = "1. Старт";
        String exit = "0. Выход";
        int width = 80;
        int spaces = (width - elcin.length()) / 2;

        // Показываем меню и получаем выбранное число
        int write = Interface.printInterface();

        // По этому числу решаем, что делать
        Interface.transportInterface(start, exit, write, elcin, width, spaces);
    }
}