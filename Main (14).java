public class Main{
    
    
   static int factorial_num(int n){
        
        if(n == 0){
            return 0;
        }
    
        return n + factorial_num(n-1);
   
        
        
    }
    
    
    public static void main(String[] args){
        
      System.out.println(factorial_num(5));
    }
}