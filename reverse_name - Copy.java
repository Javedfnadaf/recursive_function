public class Main {

	static void reverse_num(String s,int i) {

		if(i < 0) {
			return;



		}
         System.out.print(s.charAt(i));
         reverse_num(s,i-1);
	
	}

	public static void main(String[] args) {


		String s = "javed";
		reverse_num(s,s.length()-1);
	}
}