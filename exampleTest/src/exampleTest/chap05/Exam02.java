package exampleTest.chap05;

//길이가 10인 배열을 선언하고 
//1부터 10까지의 값을 반복문을 이용하여
//역순으로 배열 인덱스에 넣은 후 그 값을 출력
public class Exam02 {
	public static void main(String[] args) {
		
		//1. 배열선언(사이즈:10)
		int[] intArray = new int[10];
		
		//2. 반복문을 이용해서 1~10까지 값을 입력
		for (int i = 0; i < intArray.length; i++) {
			intArray[i] = i + 1;
		}
		
		//3. 반복문을 이용해서 역순으로 배열내용을 출력
		for (int i = intArray.length-1; i >= 0; i--) {
			System.out.printf("intArray[%d] = %d \n", i, intArray[i]);
		}
		
		System.out.println("The end");
	}
}

