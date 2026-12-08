import java.util.ArrayList;

class Person {} // Person 클래스가 없다면 추가

public class ArrayListEx {
    public static void main(String[] args) {
        class 뷁 extends Object {}

        // <String>을 제거하거나 <Object>로 선언해야 모든 타입 저장 가능
        ArrayList<Object> list = new ArrayList<Object>();
        list.add("ABC");        // 0
        list.add(new Person()); // 1
        list.add(10);           // 2
        list.add(new 뷁());     // 3

        System.out.println(list.get(0)); // ABC (0번 인덱스)
        System.out.println(list.get(3)); // 뷁 객체의 주소값 출력
    }
}