class Super {
    public void display(){
        System.out.println("Prince");
    }
}
class Sub extends Super{
    @Override
    public void display(){                      //method overriding case ok
        System.out.println("Nisha");
    }
}
public class Test {
    public static void main(String[] args) {
        Super s = new Super();
        s.display();
        Sub s2 = new Sub();
        s2.display();
    }
}