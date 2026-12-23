package exampleTest.chap07_2.view;

import java.util.List;
import java.util.Scanner;

import exampleTest.chap07_2.Student;
import exampleTest.chap07_2.controller.StudentController;

public class StudentView {
	// 인멤
	private StudentController sc;
	private Scanner scan;

	// 디생,매생,통합
	public StudentView() {
		sc = new StudentController();
		scan = new Scanner(System.in);
	}

	// 겟터, 셋터
	public StudentController getSc() {
		return sc;
	}

	public void setSc(StudentController sc) {
		this.sc = sc;
	}

	// 화면출력
	public void studentMenu() {
		boolean exitFlag = false;
		while (!exitFlag) {
			System.out.printf("1.학생 정보 출력 2.학생 성적 출력, 3.성적 결과 출력, 4. 학생 정보 입력, 5. 학생 정보 검색, 6.종료 \n");
			System.out.printf(">>");
			int no = Integer.parseInt(scan.nextLine());
			switch (no) {
			case 1:
				System.out.printf("1. 학생 정보 출력 \n");
				StudentInforPrint();
				break;
			case 2:
				System.out.printf("2.학생 성적 출력 \n");
				StudentScorePrint();
				break;
			case 3:
				System.out.printf("3.성적 결과 출력 \n");
				StudentPassPrint();
				break;
			case 4:
				System.out.printf("4. 학생 정보 로드 \n");
				StudentLoad();
				break;
			case 5:
				System.out.printf("5. 학생 정보 검색 \n");
				StudentFind();
				break;
			case 6:
				// 종료
				System.out.printf("6.종료 \n");
				exitFlag = true;
				break;
			default:
				// 잘못 입력 다시 요청
				System.out.printf("잘못 입력 다시 요청 \n");
				break;
			}
		}
	}

	// 화면 출력
	public void StudentMenu() {
	}

	// 1.학생 정보 출력
	private void StudentInforPrint() {
		List<Student> ls = sc.getLs();
		for (Student student : ls) {
			System.out.printf("%s\n", student);
		}
	}

	// 2.학생 성적 출력(총점, 평균)
	private void StudentScorePrint() {
		double[] totalAverage = sc.StudentScorePrint();
		System.out.printf("학생성적총점: %d \n", (int) totalAverage[0]);
		System.out.printf("학생성적평균: %.2f \n", totalAverage[1]);
	}

	// 3.성적 결과 출력
	private void StudentPassPrint() {
		String[] passArr = sc.StudentPassPrint();
		for (String string : passArr) {
			System.out.printf("%s \n", string);
		}
	}

	// 4. 학생 정보 로드
	private void StudentLoad() {
		sc.StudentLoad();
	}
	
	//5. 학생정보검색
	private void StudentFind() {
		System.out.print("검색할 학생 이름 >>");
		String name = scan.nextLine();
		List<Student> findStudent = sc.StudentFind(name);
		if (findStudent.size() <= 0) {
			System.out.printf("%s 님은 찾을 수 없습니다. \n", name);
			return;
		}
		for (Student student : findStudent) {
			System.out.printf("%s \n", student);
		}
	}
}
