package chap09.p14;

public class StaticTest {

	public static void main(String[] args) {
		Student student = new Student();
		String name;
		
		// Student 객체를 3개 만든다.
		Student stu1 = new Student("길동", 100, 100, 100);
		Student stu2 = new Student("영희", 90, 90, 90);
		Student stu3 = new Student("철수", 80, 80, 80);

		// 정적멤버변수에 공통인 학교이름을 부여한다.
		// 정적멤버변수 클래스명으로 접근해서 초기값 입력
		 Student.schoolName = "인성고";
		 		
		// 출력
		System.out.printf("%s \n", stu1);
		System.out.printf("%s \n", stu2);
		System.out.printf("%s \n", stu3);

		// 현재 Student의 객체카운트는 얼마일까?
		System.out.printf("Student객체수 %d \n", Student.studentObjectCount);
	}

}
