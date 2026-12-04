package chap05.p19;

import java.util.Iterator;

public class TwoDimentionArray2 {

	public static void main(String[] args) {
		// 2차원배열 int[][] 2행3열 배열을 선언한다.
		int[][] intArray = new int[][] { { 1, 2, 3 }, { 4, 5, 6 } };

		// intArray 주소값을 출력한다.
		System.out.printf("intArray 주소 = %d \n", System.identityHashCode(intArray));
		System.out.printf("intArray[0] 주소 = %d \n", System.identityHashCode(intArray[0]));
		System.out.printf("intArray[1] 주소 = %d \n", System.identityHashCode(intArray[1]));

		// 0행 ~ 1행
		for (int j = 0; j < 1 + 1; j++) {
			System.out.printf("*** %d행 *** \n", j);
			// 1행 0~2
			for (int i = 0; i < 2 + 1; i++) {
				System.out.printf("intArray[%d][%d] = %d \n", j, i, intArray[j][i]);
			}
		}
		System.out.printf("intArray.length = %d \n", intArray.length);
		System.out.printf("intArray[0].length = %d \n", intArray[0].length);
		System.out.printf("intArray[1].length = %d \n", intArray[1].length);
	}
}

//System.out.printf("intArray[1][1] = %d \n", intArray[1][1]);
//System.out.printf("intArray[1][2] = %d \n", intArray[1][2]);
