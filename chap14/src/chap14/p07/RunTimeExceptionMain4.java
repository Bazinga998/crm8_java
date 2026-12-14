package chap14.p07;

import java.util.Arrays;
import java.util.Iterator;

public class RunTimeExceptionMain4 {

	public static void main(String[] args) {
		// RunTimeExceptionMain : 컴파일할 때에는 에러가 발생하지 않음
		// 실행할때 예외가 발생함

		String data = "10!";
		try {
			int num = Integer.parseInt(data);
			System.out.printf("data = %s, num = %d", data, num);
		} catch (NumberFormatException e) {
			System.out.printf("형변환 예외발생 data = %s \n", data, e.toString());
		} catch (Exception e) {
			System.out.printf("예외 발생 %s \n", e.toString());
		}
		
		System.out.println("The end");
	}
}
