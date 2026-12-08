
  // 다형성 : OOP 가장 중요한 특징

  class 동물{
    public void cry(){
    }
  }
  class 강아지 extends 동물{
      @Override
      public void cry(){
          System.out.println("멍멍");
      }
  }
  class 고양이 extends 동물{
    // method overriding
    @Override
    public void cry(){
        System.out.println("meow");
    }
  }

  class 동물농장게임화면{
    public void 동물누르기(동물 a) {
        a.cry(); // 동물 클래스인데 왜 고양이 강아지 울음소리가 나는지?
    }
    // 밑에꺼 없어도 됨 동물 메소드하나로 퉁치기 가능 유지보수가 편해짐
//    public void 고양이누르기(고양이 c){
//        c.cry();
//    }
//    public void 강아지누르기(강아지 d){
//        d.cry();
//    }

  }

public class OOPEx3 {
    public static void main(String[] args) {
        동물농장게임화면 u = new 동물농장게임화면();

        동물 a1 = new 동물();
        동물 a2 = new 고양이();
        a2.cry();
        동물 a3 = new 강아지();
        a3.cry();

        u.동물누르기(a1);
        u.동물누르기(a2);
        u.동물누르기(a3);
    }
}
