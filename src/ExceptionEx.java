// 자바에서 예외처리를 위한 문법 학습

import javax.lang.model.type.ArrayType;

public class ExceptionEx {

    public static void main(String[] args) {

        System.out.println("[start !!]");
        int x = 10;
        int y = 0;
        int r = 0;
        try {
            r = x / y;
        }catch(ArithmeticException e ){
            System.out.println("산술연산 오류가 발생했습니다. 다시 입력하세요!");
        }
        System.out.println(r);

        int [] xx = new int[3];
        try{
            xx [0] = 10;
            xx [1] = 20;
            xx [3] = 30;
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("배열범위를 넘어서는 문제가 발생됨 !!");
        }

        int[] yy = {0,20};
        int result = 0;
        try {
            result = yy[1] / yy[0];
            System.out.println("나누기 성공");
        } catch (ArithmeticException e){
            System.out.println("산술연산 오류 발생2");
        } catch (ArrayIndexOutOfBoundsException e){
            System.out.println("배열 범위 초과 예외 발생2");
        } catch (Exception e ){
            System.out.println("뭔진 모르겠지만 오류발생");
        } finally {
            // 예외 처리 여부와 상관없이 무조건 실행
            // 자원해제 관련된 코드가 주로 사용됨

        }
        System.out.println("result == " + result);

        System.out.println("[END !!]");
    }
}
