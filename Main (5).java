public class Main{
    
     static void reverse_string(String str,int i){
        
        if(i < 0){
            return;
        }
        System.out.print(str.charAt(i));
        reverse_string(str,i-1);

    }





public static void main(String[] args){
    
    String str = "javed";
    reverse_string(str,str.length()-1);
}
}