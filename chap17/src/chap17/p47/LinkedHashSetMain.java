package chap17.p47;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class LinkedHashSetMain {

	public static void main(String[] args) {
		// 1. 삽입 set 생성 추가: 가, 나, 다, 라, 마, 바, 사
		Set<String> al = new LinkedHashSet<String>();
		
		al.add("가");
		al.add("나");
		al.add("다");
		al.add("라");
		al.add("마");
		al.add("바");
		al.add("사");
		System.out.printf("Set toString : %s \n", al.toString());
		
		//2. 제거 [가, 나, 다, 라, 마, 바, 사] -> '다', '마' 제거
		al.remove("다");
		al.remove("마");
		System.out.printf("Set toString : %s \n", al.toString());
		
		//3. 추가 [가, 나, 라, 바, 사] -> '라' 위치에 '차' 추가 => set은 인덱스없기 때문에 안됨
		//al.add(2, "차");
		al.add("차");
		System.out.printf("Set toString : %s \n", al.toString());
		
		//4. 다른 리스트를 현재 리스트에 추가
		//[가, 나, 차, 라, 바, 사] + [카, 타] => [가, 나, 차, 라, 바, 사, 카, 타]
		Set<String> al2 = new LinkedHashSet<String>();
		al2.add("카");
		al2.add("타");
		al.addAll(al2);
		System.out.printf("Set toString : %s \n", al.toString());
		
		//5. 다른 리스트를 현재 리스트 2번째 위치 '나'에 추가 => set은 인덱스없기 때문에 안됨
		//[가, 나, 차, 라, 바, 사, 카, 타] + [파, 하] => [가, 파, 하, 나, 차, 라, 바, 사, 카, 타] 
		Set<String> al3 = new LinkedHashSet<String>();
		al3.add("파");
		al3.add("하");
		al.addAll(al3);
		System.out.printf("Set toString : %s \n", al.toString());

		//6. 변경 [가, 파, 하, 나, 차, 라, 바, 사, 카, 타] 2번째 위치 '파'를 '아'로 변경 => set은 인덱스없기 때문에 안됨
		//al.set(1, "아");
		al.remove("파");
		al.add("아");
		System.out.printf("Set toString : %s \n", al.toString());
		
		//7. 삭제 [가, 아, 하, 나, 차, 라, 바, 사, 카, 타] -> '아' index로 삭제 => set은 인덱스없기 때문에 안됨
		//al.remove(1);
		al.remove("아");
		System.out.printf("Set toString : %s \n", al.toString());
		
		//8. 삭제 [가, 하, 나, 차, 라, 바, 사, 카, 타] -> '카' Object로 삭제
		al.remove("카");
		System.out.printf("Set toString : %s \n", al.toString());
		
		//9. 모두 삭제
		al.clear();
		System.out.printf("Set toString : %s \n", al.toString());
		
		//10. 내용이 하나도 없나요?
		System.out.printf("Set toString : %b \n", al.isEmpty());

		//11. 사이즈를 체크한다
		System.out.printf("Set toString : %d \n", al.size());
		
		//12. 가, 나, 다 추가하고, 내용을 반복문을 이용해 출력 => set은 인덱스없기 때문에 반복문 통해 가져올 수 없음
		//향상된 for문을 사용해야함
		Set<String> al4 = new LinkedHashSet<String>();
		al4.add("가");
		al4.add("나");
		al4.add("다");
		for (String str : al4) {
			System.out.printf("%-4s", str);
		}
		System.out.println();
		
		//12-2. 가, 나, 다 추가하고, 내용을 반복문을 이용해 출력 => set은 인덱스없기 때문에 반복문 통해 가져올 수 없음
		//향상된 for문을 사용해야함
		//향상된 for문이 등장하기 전에 사용했던 방법 
		//iterator(), hasNext(), next()
		Set<String> set = new LinkedHashSet<String>();
		set.add("가");
		set.add("나");
		set.add("다");
		//1) HashSet -> Iterator<T> 변경한다.
		Iterator<String> iterator = set.iterator();
		//2) 반복문
		while (iterator.hasNext() == true) {
			String str = (String) iterator.next();
			System.out.printf("%-4s", str);
		}
		
		System.out.println();
		
		//13. 리스트를 배열로 만들고 배열내용을 출력, Object[]로
		Object[] objarr = al4.toArray();
		System.out.printf("Set toString : %s \n", Arrays.toString(objarr));
		
		//14. 리스트를 배열로 만들고 배열내용을 출력, Object[]로 받지않고 해당되는 String[]을 받는다.
		String[] strarr = al4.toArray(new String[0]);
		System.out.printf("Set toString : %s \n", Arrays.toString(strarr));
		
		//15. 리스트를 배열로 만들고 배열내용을 출력, Object[]로 받지않고 해당되는 String[4]을 받는다.
		String[] strarr2 = al4.toArray(new String[4]);
		System.out.printf("Set toString : %s \n", Arrays.toString(strarr2));
		
		//16. 배열을 리스트로 변경한다. String[] strArr4 = new String[]{"다", "라", "바"} -> list<String>
		//삭제, 추가, 수정 모두 가능하게
		String[] strArr4 = new String[]{"다", "라", "바"};
		Set<String> al5 = new LinkedHashSet<String>(Arrays.asList(strArr4));
		System.out.printf("Set toString : %s \n", al5.toString());
		al5.add("사");
		al5.remove("다");
		System.out.printf("Set toString : %s \n", al5.toString());
		
		//17. set내용중에 원하는 객체가 있는지 체크하는 함수
		//contians(Object obj)
		System.out.printf(" al5.contains(\"바\") : %s \n", al5.contains("바"));
		System.out.printf(" al5.contains(\"가\") : %s \n", al5.contains("가"));
		
		//18. new String("가"), new String("나"), new String("다") 추가
		Set<String> set2 = new LinkedHashSet<String>();
		set2.add(new String("가"));
		set2.add(new String("나"));
		set2.add(new String("다"));
		set2.add(new String("가"));
		System.out.printf("Set2 toString : %s \n", set2.toString());

		Set<Student> set3 = new LinkedHashSet<Student>();
		set3.add(new Student(1, "홍길동"));
		set3.add(new Student(2, "구길동"));
		set3.add(new Student(3, "저길동"));
		set3.add(new Student(1, "마길동"));
		System.out.printf("Set3 toString : %s \n", set3.toString());
	}
}






