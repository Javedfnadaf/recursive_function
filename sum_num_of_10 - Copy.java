public class Main {

	 static int sum_num(int n) {

		if(n == 0) {
			return 0;
		}
		
		return n + sum_num(n-1);
	}



	public static void main(String[] args) {

		System.out.print(sum_num(10));
	}
}