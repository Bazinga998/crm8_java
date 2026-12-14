package chap14.p07;

import java.util.Arrays;
import java.util.Iterator;

public class RunTimeExceptionMain3 {

	public static void main(String[] args) {
		// RunTimeExceptionMain : 컴파일할 때에는 에러가 발생하지 않음
		// 실행할때 예외가 발생함

		int[] array = new int[] { 1, 2, 3 };
		try {
			for (int i = 0; i < array.length + 1; i++) {
				System.out.printf("array[%d] = %d \n", i, array[i]);
			}
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("배열 인덱스범위에 문제가 발생했습니다.");
			System.out.println(Arrays.toString(array));
		} catch (Exception e) {
		}
		System.out.println("예외가 발생했습니다.");
		System.out.println("The end");
	}
}
