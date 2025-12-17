package ClassTwo;

import ClassOne.ClassOne;

public class ClassFour extends ClassOne {
    public void methodFour() {

        System.out.println("\nДоступ к полям родителя от класса наследника из другого пакета");
        System.out.println("Доступ к полю родителя protected: " + super.three);// super даёт доступ к полю класса родителя
        System.out.println("Доступ к полю родителя public: " + four);
    }
}
