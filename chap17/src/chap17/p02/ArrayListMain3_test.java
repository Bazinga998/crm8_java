package chap17.p02;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListMain3_test {

	public static void main(String[] args) {
		// List (ArrayList, LinkedList, Vector)
		// String[] al = new String[10];
		// ArrayList 생성 추가: 가, 나, 다, 라, 마, 바, 사
		//1. 삽입
		ArrayList<String> al = new ArrayList<String>();
		
		al.add("가");
		al.add("나");
		al.add("다");
		al.add("라");
		al.add("마");
		al.add("바");
		al.add("사");
		System.out.printf("ArrayList : %s \n", al.toString());
		
		//2. 제거 [가, 나, 다, 라, 마, 바, 사] -> '다', '마' 제거
		al.remove("다");
		al.remove("마");
		System.out.printf("ArrayList : %s \n", al.toString());
		
		//3. 추가 [가, 나, 라, 바, 사] -> '라' 위치에 '차' 추가
		al.add(2, "차");
		System.out.printf("ArrayList : %s \n", al.toString());
		
		//4. 다른 리스트를 현재 리스트에 추가
		//[가, 나, 차, 라, 바, 사] + [카, 타] => [가, 나, 차, 라, 바, 사, 카, 타]
		ArrayList<String> al2 = new ArrayList<String>();
		al2.add("카");
		al2.add("타");
		al.addAll(al2);
		System.out.printf("ArrayList : %s \n", al.toString());
		
		//5. 다른 리스트를 현재 리스트 2번째 위치 '나'에 추가
		//[가, 나, 차, 라, 바, 사, 카, 타] + [파, 하] => [가, 파, 하, 나, 차, 라, 바, 사, 카, 타] 
		ArrayList<String> al3 = new ArrayList<String>();
		al3.add("파");
		al3.add("하");
		al.addAll(1, al3);
		System.out.printf("ArrayList : %s \n", al.toString());
		
		//6. 변경 [가, 파, 하, 나, 차, 라, 바, 사, 카, 타] 2번째 위치 '파'를 '아'로 변경 
		al.set(1, "아");
		System.out.printf("ArrayList : %s \n", al.toString());
		
		//7. 삭제 [가, 아, 하, 나, 차, 라, 바, 사, 카, 타] -> '아' index로 삭제
		al.remove(1);
		System.out.printf("ArrayList : %s \n", al.toString());
		
		//8. 삭제 [가, 하, 나, 차, 라, 바, 사, 카, 타] -> '카' Object로 삭제
		al.remove("카");
		System.out.printf("ArrayList : %s \n", al.toString());
		
		//9. 모두 삭제
		al.clear();
		System.out.printf("ArrayList : %s \n", al.toString());
		
		//10. 내용이 하나도 없나요?
		System.out.printf("ArrayList : %b \n", al.isEmpty());
		
		//11. 사이즈를 체크한다
		System.out.printf("ArrayList : %d \n", al.size());
		
		//12. 가, 나, 다 추가하고, 내용을 반복문을 이용해 출력
		ArrayList<String> al4 = new ArrayList<String>();
		al4.add("가");
		al4.add("나");
		al4.add("다");
		for (int i = 0; i < al4.size(); i++) {
			System.out.printf("al.get(%d) = %s \n", i, al4.get(i));
		}
		
		//13. 리스트를 배열로 만들고 배열내용을 출력, Object[]로
		Object[] objarr = al4.toArray();
		System.out.printf("ArrayList : %s \n", Arrays.toString(objarr));
		
		//14. 리스트를 배열로 만들고 배열내용을 출력, Object[]로 받지않고 해당되는 String[]을 받는다.
		String[] strarr = al4.toArray(new String[0]);
		System.out.printf("ArrayList : %s \n", Arrays.toString(strarr));
		
		//15. 리스트를 배열로 만들고 배열내용을 출력, Object[]로 받지않고 해당되는 String[4]을 받는다.
		String[] strarr2 = al4.toArray(new String[4]);
		System.out.printf("ArrayList : %s \n", Arrays.toString(strarr2));
		
		//16. 배열을 리스트로 변경한다. String[] strArr3 = new String[]{"다", "라", "바"} -> list<String>
		//★조심(정적리스트): 삭제, 추가 불가능 / 수정 가능
		String[] strarr3 = new String[]{"다", "라", "바"};
		List<String> al5 = Arrays.asList(strarr3);
		System.out.printf("ArrayList : %s \n", al5.toString());
		
		//17. 배열을 리스트로 변경한다. String[] strArr4 = new String[]{"다", "라", "바"} -> list<String>
		//삭제, 추가, 수정 모두 가능하게
		String[] strArr4 = new String[]{"다", "라", "바"};
		ArrayList<String> al6 = new ArrayList<String>(Arrays.asList(strArr4));
		System.out.printf("ArrayList : %s \n", al6.toString());
		
		//18. List 내용중에 원하는 객체가 있는지 체크하는 함수
		//contians(Object obj)
		System.out.printf(" al5.contains(\"바\") : %s \n", al5.contains("바"));
		System.out.printf(" al5.contains(\"가\") : %s \n", al5.contains("가"));
	}
}






