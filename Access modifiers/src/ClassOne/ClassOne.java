package ClassOne;

public class ClassOne {
    private int one = 10;
    int two = 20; // поле default
    protected int three = 30;
    public int four = 40;

    public void methodOne() {
        System.out.println("Доступ из класса");
        System.out.println("Доступ к полю private: " + one);
        System.out.println("Доступ к полю default: " + two);
        System.out.println("Доступ к полю protected: " + three);
        System.out.println("Доступ к полю public: " + four);
    }
}
