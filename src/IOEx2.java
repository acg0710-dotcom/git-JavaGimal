// character stream 계열을 사용해서
// 파일에 데이터 읽고 쓰기

import java.io.*;

public class IOEx2 {
    public static void main(String[] args) {
        // 1. 파일에 문자 데이터 쓰기
        try {
            FileWriter fw = new FileWriter("c://swtest/test3.txt");
            fw.write("안창길 2623116");
            fw.flush(); // 버퍼에 남아있는 데이터를 파일로 밀어내기
            fw.close(); // 스트림 닫기 (close를 호출하면 내부적으로 flush도 자동 실행됨)
        } catch (Exception e) {
            System.out.println("파일에 데이터 쓰다가 문제 발생");
        }

        // 2. 파일에서 문자 데이터 읽기
        try {
            FileReader fr = new FileReader("c://swtest/test3.txt");
            BufferedReader br = new BufferedReader(fr);
            String str = br.readLine(); // 한 줄 읽기
            System.out.println(str);    // 읽어온 내용 콘솔에 출력!

            br.close();
            fr.close();
        } catch (FileNotFoundException e) {
            System.out.println("파일 없음, 오류 발생");
        } catch (IOException e) {
            System.out.println("파일에서 읽는 도중 문제 발생");
        }
    }
}