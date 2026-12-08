import java.util.StringTokenizer;
//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

    public class StringTokenizerEx {
        public StringTokenizerEx() {
        }

        public static void main(String[] args) {
            String str = "2+3-1+5*51/54*78+213-123"; // = new String(2+3)
            // 위 계산식 중간에 연산자가 뭔지를 파악하고
            // 그에따라 적합한 사칙연산을 계산해주기 위해
            // 문자열을 분리해낼때 기본적으로 자바에서
            // 제공하고 있는 String tokenizer 토큰 사용
            StringTokenizer t = new StringTokenizer(str, "+-*/",true);
            // 뽑아내 "2" 와 "3"이랑 덧셈 -> 문자열을 숫자형으로 바꾸는 작업 먼저해야함
            // 문자열 int 타입으로 변경

            // 반복되니 반복문으로
            // int a = Integer.parseInt(temp);
            // temp = t.nextToken();
            // int b = Integer.parseInt(temp);
            // temp = t.nextToken();
            // int c = Integer.parseInt(temp);
            int result = 0;
            while(t.hasMoreTokens()){ // 더 가져올 토큰이 있다면
                String temp = t.nextToken(); // 분리된 값 순서대로 가져오기
                switch (temp){
                    case "+":
                        result = result + Integer.parseInt(t.nextToken());
                        break;
                    case "-":
                        result = result - Integer.parseInt(t.nextToken());
                        break;
                    case "*":
                        result = result * Integer.parseInt(t.nextToken());
                        break;
                    case "/":
                        result = result / Integer.parseInt(t.nextToken());
                        break;
                    default: // 위 모든 케이스에 해당되지 않는다면(부호가 아니라면)
                    // 그럼 숫자
                        result = result + Integer.parseInt(temp);

                }
//                if(temp.equals("+")){
//                    result = result + Integer.parseInt(t.nextToken());
//                }else if(temp.equals("-")){
//                    result = result - Integer.parseInt(t.nextToken());
//                }else if(temp.equals("*")){
//                    result = result * Integer.parseInt(t.nextToken());
//                }else if(temp.equals("/")){
//                    result = result / Integer.parseInt(t.nextToken());
//                }else{ // 남은건 부호가 아닌 숫자
//                    int a = Integer.parseInt(temp);
//                    result = result + a;
//                }

            }
            System.out.println(result);
        }
    }



