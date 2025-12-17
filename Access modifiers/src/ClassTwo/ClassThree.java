package ClassTwo;

import ClassOne.ClassOne;

public class ClassThree {
    public void methodThree() {

        ClassOne objectOne = new ClassOne();

        System.out.println("\nДоступ из другого класса и другого пакета");
        System.out.println("Доступ к полю public: " + objectOne.four) ;
    }
}
