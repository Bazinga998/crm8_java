package chap06.p04;

public class CarTest2 {
	// 함수 선언식
	public static void main(String[] args) {
		// 절차지향 방식으로 자동차 설계 (컬러, 엔진종류, 운전자이름, 면허번호)(운전, 정지)
		// 자동차에 대한 변수
		String color = null;
		String type = null;
		String name = null;
		int no = 0;
		boolean obstacleFlag = false; // 장애물이 존재하지않음
		
		// 프로그램 시작
		// 1. 자동차의 컬러와 엔진종류 지정
		color = new String("흰색");
		type = new String("디젤");
		
		// 2. 운전자의 이름과 면허번호 지정
		name = new String("mr");
		no = 12345678;
		
		// 3. 운전자는 자동차를 운전한다.
		drive(color, type, name, no);
		
		// 4. 장애물이 있는지 없는지 감지한다.
		if (obstacleFlag == true) {
			System.out.printf("장애물이 존재합니다.\n");
			stop(color, type, name, no);
		} else {
			System.out.printf("장애물이 존재하지 않습니다.\n");
			// 3. 운전자는 자동차를 운전한다.
			drive(color, type, name, no);
		}
		
	}
	// 자동차에 관련된 함수
	// 함수 선언식 (운전하는 함수)
	public static void drive(String color, String type, String name, int no) {
		// 만약 운전자의 이름이 없다면 종료한다.
		if (name == null || name.equals("") || !(no >= 10000000 && no <= 99999999)) {
			System.out.printf("사용자의 이름이 등록이 안되었습니다.");
			return;
		}

		// 모든 데이터가 잘 들어왔다면
		System.out.printf("%8d번호를 가지고 있는 %s님이 %s %s엔진을 운전하고 있습니다.\n", no, name, color, type);
	}

	// 함수 선언식 (운전하는 함수)
	public static void stop(String color, String type, String name, int no) {
		// 만약 운전자의 이름이 없다면 종료한다.
		if (name == null || name.equals("") || !(no < 10000000 || no > 99999999)) {
			System.out.printf("사용자의 이름이 등록이 안되었습니다.");
			return;
		}

		// 모든 데이터가 잘 들어왔다면
		System.out.printf("%8d번호를 가지고 있는 %s님이 %s %s엔진을 정지하였습니다.\n", no, name, color, type);
	}
}