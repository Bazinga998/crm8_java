package chap18.p17;

import java.io.IOException;
import java.net.InetAddress;
import java.util.Arrays;

public class InetAddressMain {

	public static void main(String[] args) throws IOException {
		// InetAddress: IP주소 모든 정보를 가지고 있는 클래스
		// 1. 도메인명으로 ip정보를 가져올 수 있음
		InetAddress ial = InetAddress.getByName("www.naver.com");
		System.out.printf("%s \n", ial.toString());

		InetAddress ial2 = InetAddress.getByName("www.google.com");
		System.out.printf("%s \n", ial2.toString());

		// 2. 자신의 컴퓨터 ip주소를 확인하는 방법:
		InetAddress ia3 = InetAddress.getLocalHost();
		System.out.printf("%s \n", ia3.toString());

		// 3. 자신의 컴퓨터 LoopBack(로컬호스트주소: Local host = 1237.0.0.1)
		InetAddress ia4 = InetAddress.getLoopbackAddress();
		System.out.printf("%s \n", ia4.toString());

		// 4. 대표적인 네이버, 구글회사 웹서버를 몇개정도 운영하고 있는지 체크
		InetAddress[] iaArray = InetAddress.getAllByName("www.naver.com");
		for (InetAddress inetAddress : iaArray) {
			System.out.printf("%s \n", inetAddress.toString());

		InetAddress[] ia2Array = InetAddress.getAllByName("www.google.com");
		for (InetAddress inetAddress2 : ia2Array) {
			System.out.printf("%s \n", inetAddress2.toString());
			}
			
		// 5. InetAddress 네이버 ial 객체를 가지고 회사 정보를 가져오는 것
		byte[] byteArray = ial.getAddress();
			System.out.printf("%s \n", Arrays.toString(byteArray));
			System.out.printf("%s \n", ial.getHostAddress());
			System.out.printf("%s \n", ial.getHostName());
			System.out.printf("네이버에 1초동안 접근 가능할까: %b \n", ial.isReachable(1000));
			System.out.printf("구글에 1초동안 접근 가능할까: %b \n", ial2.isReachable(1000));
			System.out.printf("네이버 isLoopbackAddress: %b \n", ial.isLoopbackAddress());
			System.out.printf("네이버 isMulticastAddress: %b \n", ial.isMulticastAddress());
			
		//6. InetAddress 객체생성 => 루프백주소를 갖는 InetAddress 생성
			InetAddress.getByAddress(new byte[] {127,0,0,1});
			System.out.printf("로컬 ia4.isLoopbackAddress() %b \n", ia4.isLoopbackAddress());
		}
	}
}
