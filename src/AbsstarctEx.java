

   //추상화 메소드
   //추상화 클래스
   abstract class MyAbs{
    // 추상화 메소드 : 기능이 구현되어 있지 않은 메소드
       abstract public void printA();

   }
   class UseAbs extends MyAbs{
    // 메소드 오버라이딩(method overriding) <- 시험에 자주나옴 오버로딩이랑 섞어서
    public void printA(){
        System.out.println("A");
    }
}

public class AbsstarctEx {
    public static void main(String[] args) {
//        new MyAbs(); <- 추상화 클래스는 객체화가 불가능

    }
}
