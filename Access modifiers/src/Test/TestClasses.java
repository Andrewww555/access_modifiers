package Test;

import ClassOne.ClassOne;
import ClassOne.ClassTwo;
import ClassTwo.ClassThree;
import ClassTwo.ClassFour;

public class TestClasses {
    public static void main(String[] args) {

        ClassOne one = new ClassOne();
        ClassTwo two = new ClassTwo();
        ClassThree three = new ClassThree();
        ClassFour four = new ClassFour();

        one.methodOne();
        two.methodTwo();
        three.methodThree();
        four.methodFour();
    }
}
