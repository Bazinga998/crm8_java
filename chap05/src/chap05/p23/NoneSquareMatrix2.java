package chap05.p23;

public class NoneSquareMatrix2 {

	public static void main(String[] args) {
		// 비정방행열 : 정방행렬[2][3] [0][3] [1][3], 비정방행렬: [0][2], [1][3]
		int[][] ia = new int[][] { { 1, 2 }, { 3, 4, 5 } };

		// 0행 1행
		for (int j = 0; j < ia.length; j++) {
			System.out.printf("*** %d단 *** \n", j);
			// (0행 0~1), (1행 0~2)
			for (int i = 0; i < ia[j].length; i++) {
				System.out.printf("ia[%d][%d] = %d \n", j, i, ia[j][i]);
			}
		}
	}
}
