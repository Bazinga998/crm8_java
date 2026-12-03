package chap03.p03;

public class UnaryOperator {

	public static void main(String[] args) {
		//전치증감연산자 ++a : 자신의 값의 +1 저장한다.
		int num = 10;
		int data = ++num;			//num = num + 1;
		System.out.printf("num = %d \n", num, data);

		//후치증감연산자 a++ : 자신의 값의 +1 저장한다.
		int num2 = 10;
		int data2 = num2++;			//num2 = num2 + 1;
		System.out.printf("num2 = %d \n", num2);
	}

}
