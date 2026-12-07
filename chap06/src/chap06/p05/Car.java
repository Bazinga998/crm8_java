package chap06.p05;

import java.awt.Color;

public class Car {
	// 멤버변수
	String color;
	String type;
	String name;
	int no;
	boolean obstacleFlag;
	
	// 멤버함수 : getter, setter, 계산함수

	// 멤버함수 (운전)
	public void drive() {
		// 만약 운전자의 이름이 없다면 종료한다.
		if (name == null || name.equals("") || !(no < 10000000 && no > 99999999)) {
			System.out.printf("사용자의 이름이 등록이 안되었습니다.");
			return;
		}

		// 모든 데이터가 잘 들어왔다면
		System.out.printf("%8d번호를 가지고 있는 %s님이 %s %s엔진을 운전하고 있습니다.\n", no, name, color, type); 
		}

	// 멤버함수 (정지)	
	public void stop() {
		// 만약 운전자의 이름이 없다면 종료한다.
		if (name == null || name.equals("") || !(no < 10000000 || no > 99999999)) {
			System.out.printf("사용자의 이름이 등록이 안되었습니다.");
			return;
		}

		// 모든 데이터가 잘 들어왔다면
		System.out.printf("%8d번호를 가지고 있는 %s님이 %s %s엔진을 정지하였습니다.\n", no, name, color, type);
	}

}
