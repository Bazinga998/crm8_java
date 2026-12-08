package chap07.p01;

public class PhoneTest {

	public static void main(String[] args) {
		// 휴대폰 정보를 입력받고, 배터리 잔량이 0이 되면 전원을 끈다.
		// apple, iphone17, 100, 100, 0, powerOff
		// 1. 객체를 만든다.
		// 2. 멤버변수에 값을 등록한다.
		Phone phone = new Phone("apple", "iphone17", 100, true);

//		phone.setBrand("apple");
//		phone.setModel("iphone17");
//		phone.setBattery(100);
//		phone.setPowerOn(true);

		// 3. 현재 상태를 출력한다.
		phone.useBattery(80);

		System.out.printf("%s %s %d %b \n", phone.getBrand(), phone.getModel(), phone.getBattery(), phone.isPowerOn());
		System.out.printf("%s", phone.toString());
	}
}
