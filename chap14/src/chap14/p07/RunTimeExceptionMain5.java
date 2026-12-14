package chap14.p07;

import java.util.Arrays;
import java.util.Iterator;

public class RunTimeExceptionMain5 {

	public static void main(String[] args) {
		// RunTimeExceptionMain : 컴파일할 때에는 에러가 발생하지 않음
		// 실행할때 예외가 발생함

		String str = null;
		try {
			System.out.printf("str 두번째 위치 값 = %c \n", str.charAt(1));			
		} catch (NullPointerException e) {
			System.out.printf("위치값 예외발생 \n");
		} catch (Exception e) {
			System.out.printf("예외발생");
		}
		
		System.out.println("The end");
	}
}
