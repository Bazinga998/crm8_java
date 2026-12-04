package chap05.p10;

public class IntegerAarray {

	public static void main(String[] args) {
		//정수형배열 객체타입을 선언한다. 선언시에 초기값을 등록한다.
		int[] intArray = new int[] {10,20,30};
		
		//정수형배열을 출력한다.
		for (int i = 0; i < intArray.length; i++) {
			System.out.printf("int[%d] = %d \n", i, intArray[i]);
		}
	}

}
