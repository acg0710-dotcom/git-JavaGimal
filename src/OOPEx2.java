
class A{
    public void printA(){
        System.out.println("A");
    }
}
class B extends A{
    // method overriding
    public void printA(){
        System.out.println("B클래스 안에 있는 printA()");
    }
    public void printB(){
        System.out.println("B");
    }
}

public class OOPEx2 {
    public static void main(String[] args) {
        A a = new A();
        a.printA();

        B b = new B();
        b.printB();
        b.printA();

        A c = new B(); // why do that shit?
        c.printA();
//        c.printB(); // <- 이거 nono
//        B d = new A(); <- 당연히 이것도 nono
    }
}
