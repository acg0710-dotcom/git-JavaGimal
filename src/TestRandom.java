public class TestRandom {
    public static void main(String[] args) {
        // 0.0 <= Math.random() < 1;
        // 0.0 <= Math.random() *6 < 6.0
        // 0 <= (int)(Math.random()*6) < 6
        // 0 <= (int)(Math.random()*6)+1 =< 6
        for(int i = 0; i < 20; i++){
            // .random -> static 메소드 메모리에 안 올려도 본인이 알아서 올라감 ㄷㄷ;;
            int d = (int)(Math.random()*6);
            System.out.println(d);
        }
    }
}
