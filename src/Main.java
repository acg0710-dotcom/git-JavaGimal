//// 추상 클래스
//abstract class Animal {
//    String name;
//
//    // 일반 메서드 (구현부 있음)
//    public void breathe(){
//        System.out.println("숨을 쉽니다.");
//    }
//    //추상 메서드 (구현부 없음)
//    public abstract void makeSound();
//}
//
//// Animal을 상속받는 Dog 클래스
//class Dog extends Animal{
//    // 추상 메서드 필수 구현
//    @Override
//    public void makeSound(){
//        System.out.println("멍멍~");
//    }
//}
//
//class Cat extends Animal{
//    @Override
//    public void makeSound(){
//        System.out.println("야옹~");
//    }
//}
//
//public class Main {
//    public static void main(String[] args) {
//        // Animal 타입 배열로 서로 다른 객체 관리 (다향성)
//        Animal[] animals = {new Dog(), new Cat()};
//
//        for (Animal animal : animals){
//            // 각 개체의 오버라이딩된 메서드가 호출됨
//            animal.makeSound();
//        }
//    }
//}