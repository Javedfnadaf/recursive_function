public class Main {

	static void reverse_num(int n) {

		if(n == 0) {
			return;



		}

		System.out.print(n % 10);
		reverse_num(n / 10);
	}

	public static void main(String[] args) {


		reverse_num(12345);
	}
}