
// 자바에서 데이터 입출력 하는 방법

import java.io.*;

// 통째로 외워야함 ㄷㄷ;;;;;;
// [1단계] I/O는 예외 처리가 필수이므로 throws IOException 선언 (또는 try~catch)
public class IOEX {
    public static void main(String[] args) throws IOException {

        //byte stream 계열을 사용한 입출력
        // [2단계] 출력 스트림 연결 (기본 스트림 + 성능 향상 버퍼 스트림)
        FileOutputStream fos = new FileOutputStream("c://SWtest/test.txt");
        BufferedOutputStream bos = new BufferedOutputStream(fos);

        // [3단계] 문자열 -> byte 배열 변환 후 버퍼에 쓰고 밀어내기(flush)
        String str = "2623116 안창길";
        byte[] b = str.getBytes(); // -> string은 클래스 문자열을 byte 배열로 변경 *** 문자열 -> byte[]
        bos.write(b); // 여기서 파일에 바로 쓰는게 아니라 버퍼에 쌓는다
        bos.flush(); // 버퍼 데이터를 파일로 즉시 밀어냄
        // 버퍼가 꽉차지 않아도 지금 밀어내자(이걸 안 하면 버퍼에만 머물고 파일에는 아무것도 안 쓰일 수 있음 )

        // [4단계] 입력 스트림 연결 및 byte 배열로 읽기
        FileInputStream fis = new FileInputStream("c://SWtest/test.txt");
        byte [] t = new byte[256];
        fis.read(t); // <- 256바이트 만큼 읽어서 배열 t에 저장

        // [5단계] byte 배열 -> 문자열 변환 및 공백 제거 후 출력
        // 여러 바이트를 한꺼번에 -> 문자열로
        String temp = new String(t); // 바이트 -> 문자열
        System.out.println(temp.trim()); // 빈공백 제거
        System.out.println("END");


        // fos.write(65);
        // fos.write('A');
        // fos.write('가'); // 한글은 1byte로 표현이 불가


        }
    }