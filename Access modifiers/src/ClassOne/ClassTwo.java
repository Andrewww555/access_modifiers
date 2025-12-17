package ClassOne;

public class ClassTwo {
    public void methodTwo() {

        ClassOne objectOne = new ClassOne();

        System.out.println("\nДоступ из другого класса в том же пакете");
        System.out.println("Доступ к полю private - нет доступа"); // нет геттеров, сеттеров
        System.out.println("Доступ к полю default: " + objectOne.two);
        System.out.println("Доступ к полю protected: " + objectOne.three);
        System.out.println("Доступ к полю public: " + objectOne.four);
    }
}
