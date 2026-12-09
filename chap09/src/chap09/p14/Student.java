package chap09.p14;

public class Student {
	// 멤버변수 (인변, 정변): private
	// 인스턴스 멤버변수
	private String name;
	private int kor;
	private int eng;
	private int math;
	// 정적 멤버변수 (Student 모든 객체들이 공통으로 사용)
	public static String schoolName;
	public static int studentObjectCount = 0;

	// 생성자 (디생, 매생, this통합): class
	public Student() {
		this(null, 0, 0, 0);
	}

	public Student(String name, int kor, int eng, int math) {
		super();
		// 객체가 만들어질 때마다 객체카운트를 증가시킴
		Student.studentObjectCount++;

		this.name = name;
		this.kor = kor;
		this.eng = eng;
		this.math = math;
	}

	// 멤버함수 (getter, setter, calculate, print): public, overloading(함수명 같고, 매개변수갯수
	// 다름, 갯수 같다면 타입이 다름)
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getKor() {
		return kor;
	}

	public void setKor(int kor) {
		this.kor = kor;
	}

	public int getEng() {
		return eng;
	}

	public void setEng(int eng) {
		this.eng = eng;
	}

	public int getMath() {
		return math;
	}

	public void setMath(int math) {
		this.math = math;
	}

	public static String getSchoolName() {
		return schoolName;
	}

	public static void setSchoolName(String schoolName) {
		Student.schoolName = schoolName;
		System.out.println(studentObjectCount);
	}

	public int total() {
		return this.eng + this.kor + this.math;
	}

	public double average() {
		return total() / 3.0;
	}

	@Override
	public String toString() {
		String strData = String.format("total = %d, avr = %.2f, 학교명 = %s", total(), average(), Student.schoolName);
		return "Student [name=" + name + ", kor=" + kor + ", eng=" + eng + ", math=" + math + "," + strData + "]";
	}

}
