package Inheritance.java;

class MethodDispatcher {
    public void display(){
        System.out.println("Prince");
    }
}
class Sub extends MethodDispatcher {
    public void display(){
        System.out.println("Nisha");
    }
}
public class Test_1 {
    public static void main(String[] args) {
        MethodDispatcher m = new Sub();/* here is the main concept of dispatcher is we used here object of the sub class
                                        and reason of printing nisha behind it that is, in method overriding case only
                                        main function only listen of the obeject not the reference class and here MethodDispatcher
                                        is the reference class ok */
        m.display();
    }
}
