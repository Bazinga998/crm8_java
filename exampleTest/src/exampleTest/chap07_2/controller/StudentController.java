package exampleTest.chap07_2.controller;

import java.util.ArrayList;
import java.util.List;

import exampleTest.chap07_2.Student;

//뷰로부터 요청을 받으면 데이터(모델) 가져와서 연산기능 -> 뷰에 제공
public class StudentController {

	// 인멤
	public static final int CUT_LINE;
	static {
		CUT_LINE = 60;
	}
	private List<Student> ls;

	// 디생, 매생, 통합
	public StudentController() {
		this.ls = new ArrayList<Student>();
	}

	//겟터, 셋터
	public List<Student> getLs() {
		return ls;
	}
	//멤버정보로드함수
	public void StudentLoad() {
		ls.add(new Student(1, "김길동", "자바", 100));
		ls.add(new Student(2, "박길동", "디비", 50));
		ls.add(new Student(3, "이길동", "화면", 85));
		ls.add(new Student(4, "정길동", "서버", 60));
		ls.add(new Student(5, "홍길동", "자바", 20));
	}

	//학생성적계산(총점,평균)
	public double[] StudentScorePrint() {
		double[] totalAverage = new double[2];
		double total = 0.0;
		for (Student s : ls) {
			total = total + s.getScore();
		}
		double average = total / ls.size();
		totalAverage[0] = total;
		totalAverage[1] = average;
		
		return totalAverage;
	}
	
	//학생합격상태
	public String[] StudentPassPrint() {
		String[] passArr = new String[ls.size()];
		for (int i = 0; i < ls.size(); i++) {
			Student s = ls.get(i);
			if (s.getScore() > CUT_LINE) {
				
				passArr[i] = String.format("%s님 합격", s.getName());
			} else {
				passArr[i] = String.format("%s님 불합격", s.getName());
			}
		}
		return passArr;
	}
	
	//학생정보검색
	public List<Student> StudentFind(String name){
		List<Student> findStudent = new ArrayList<Student>();
		for (Student student : ls) {
			if (student.getName().equals(name)) {
				findStudent.add(student);
			}
		}
		return findStudent;
	}
}
