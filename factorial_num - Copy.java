public class Main {

	 static int fact_num(int n) {

		if(n == 0) {
			return 1;
		}
		
		return n * fact_num(n-1);
	}



	public static void main(String[] args) {

		System.out.print(fact_num(5));
	}
}