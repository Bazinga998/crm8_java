package chap14.p20;

public class ThrowsExceptionMain {

	public static void main(String[] args) throws InterruptedException {
		A a = new A(10);

			a.abc();
		} 
	}

//최종 자바버추얼머신에게 던지기까지 완료 (테스트)
//구현 시에는 try/catch 사용