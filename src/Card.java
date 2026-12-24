public enum Card {
    CHECKING("Проверка"),
    DRIVE("Драйв"),
    REFACTORY("Рефактория"),
    TWOLIVE("Вторая жизнь"),
    ILUSSION("Иллюзия");

    private final String name;

    Card(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}