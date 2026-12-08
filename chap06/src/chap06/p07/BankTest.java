package chap06.p07;

public class BankTest {

	public static void main(String[] args) {
		// 은행 계좌 정보를 입력받고, 잔액, 입금액, 출금액을 출력한다.
		// 전마리, 123-456, 10000, 5000, 3000
		// 1. 객체를 만든다.
		// 2. 멤버변수에 값을 등록한다.
		Bank bank = new Bank("전마리", "123-456", 10000, 5000, 3000);

//		bank.setName("전마리");
//		bank.setNo("123-456");
//		bank.setBalance(10000);
//		bank.setInMoney(5000);
//		bank.setOutMoney(3000);

		// 3. 현재 잔액을 출력한다.
		System.out.printf("%s \n", bank.total());

	}

}
