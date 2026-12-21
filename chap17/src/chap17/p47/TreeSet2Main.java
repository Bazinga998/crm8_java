package chap17.p47;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class TreeSet2Main {

	public static void main(String[] args) {
		// 1. 삽입 set 생성 추가: 가, 나, 다, 라, 마, 바, 사
		TreeSet<Student> al = new TreeSet<Student>();

		al.add(new Student(1, "가"));
		al.add(new Student(2, "나"));
		al.add(new Student(3, "다"));
		al.add(new Student(4, "라"));
		System.out.printf("TreeSet<String> : %s \n", al.toString());

		// 2. 제거 [가, 나, 다, 라, 마, 바, 사] -> '다', '마' 제거
		al.remove(new Student(2, "나"));
		System.out.printf("remove : %s \n", al.toString());

		// 3. 추가 [가, 나, 라, 바, 사] -> '라' 위치에 '차' 추가 => set은 인덱스없기 때문에 안됨
		// al.add(2, "차");
		al.add(new Student(2, "나"));
		al.add(new Student(5, "라"));
		al.add(new Student(0, "가"));
		System.out.printf("add : %s \n", al.toString());

		// 4. 다른 리스트를 현재 리스트에 추가
		// [가, 나, 차, 라, 바, 사] + [카, 타] => [가, 나, 차, 라, 바, 사, 카, 타]
		Set<Student> al2 = new TreeSet<Student>();
		al2.add(new Student(6, "카"));
		al2.add(new Student(7, "타"));
		al.addAll(al2);
		System.out.printf("add : %s \n", al.toString());

		// 5. 모두 삭제
		al.clear();
		System.out.printf("clear : %s \n", al.toString());

		// 6. 내용이 하나도 없나요?
		System.out.printf("TreeSet : %b \n", al.isEmpty());

		// 7. 사이즈를 체크한다
		System.out.printf("TreeSet : %d \n", al.size());

		// 8. 향상된 for문을 사용
		TreeSet<Student> al4 = new TreeSet<Student>();
		al.add(new Student(1, "가"));
		al.add(new Student(2, "나"));
		al.add(new Student(3, "다"));
		al.add(new Student(4, "라"));
		for (Student student : al) {
			System.out.printf("%s", student.toString());
		}
		System.out.println();


		 //9. 가, 나, 다 추가하고, 내용을 반복문을 이용해 출력
		Iterator<Student> iterator = al.iterator();
		while (iterator.hasNext() == true) {
			Student student = (Student)iterator.next();
			System.out.printf("%s", student);
		} 
		
		//10. 리스트를 배열로 만들고 배열내용을 출력, 
		Object[] objArr = al.toArray();
		System.out.printf("Object[] objArr : %s \n", Arrays.toString(objArr));
		
 		//11. 리스트를 배열로 만들고 배열내용을 출력, Object[]로 받지않고 해당되는 String[]을 받는다. String[]
		Student[] strArr = al.toArray(new Student[0]);
		System.out.printf("Student[] strArr : %s \n", Arrays.toString(strArr));
		System.out.printf("strArr.length=%d \n", strArr.length);
			//11-2) update [나] -> [바]
			strArr[1].setName("바");
			System.out.printf("배열출력: %s \n", Arrays.toString(strArr));
			
			//11-3) read 전체를 한번씩 읽기
			for (Student student : strArr) {
				System.out.printf("%s", student.toString());
			}
			System.out.println();
			for (int i = 0; i < strArr.length; i++) {
				System.out.printf("%s", strArr[i].toString());
			}
			System.out.println();
			
			//11-4) delete 삭제는 안되지만 해당된 위치에 null 입력하면 삭제기능 표현가능
			strArr[1] = null;
			for (Student student : strArr) {
				if (student == null) {
					System.out.printf("[null]");
				} else {
					System.out.printf("%s", student.toString());
				}
			}
			System.out.println();
			
			//11-5) select: strArr[0 ~ 3]
			System.out.printf("%s \n", strArr[1]);
			
		//12. 리스트를 배열로 만들고 배열내용을 출력, Object[]로 받지않고 해당되는 Student[5] 받는다.
		Student[] strArr2 = al.toArray(new Student[5]);
		System.out.printf("Student[] strArr2 : %s \n", Arrays.toString(strArr2));

		//13. 배열을 TreeSet으로 변경한다. (주의: 배열속 null값이 있으면 TreeSet은 오류발생)
		//Student[] strArr2 : [[1,가], [2,바], [3,다], [4,라], null] 
		Set<Student> al6 = new TreeSet<Student>();
		for (Student student : strArr2) {
			if (student == null) {
				continue;
			}
			al6.add(student);
		}
		
		System.out.printf("TreeSet<Student> : %s \n", al6.toString()); 
			al6.add(new Student(5,"사"));
			al6.remove(new Student(4,"라")); 
			System.out.printf("add사 remove라 :%s \n", al6.toString());
					
		//14. set내용중에 원하는 객체가 있는지 체크하는 함수 //contians(Object obj)
		System.out.printf(" al5.contains(\"바\") : %s \n", al6.contains(new Student(2,"바")));
		System.out.printf(" al5.contains(\"자\") : %s \n", al6.contains(new Student(6,"자")));
	}
}
