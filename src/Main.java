//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Creation of the instance of the class first subclass
        FirstSubclass first = new FirstSubclass();
        first.method1();

        //Creation of the instance of the class second subclass

        SecondSubclass second = new SecondSubclass(45);
        System.out.println("The value is " + second.geta());

        //Creation of the instance of the class third subclass

        ThirdSubclass third = new ThirdSubclass();
        third.method2();
    }
}