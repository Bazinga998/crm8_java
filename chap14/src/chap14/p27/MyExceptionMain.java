package chap14.p27;

public class MyExceptionMain {

	public static void main(String[] args) {
		A a = new A(0);
		
		try {
			a.abc(900);
		} catch (MyException e) {
			System.out.printf("MyException %s \n", e.getMessage());
			e.printStackTrace();
		} catch (Exception e) {
			System.out.printf("예외발생 %s \n", e.toString());
		}
	}
}
