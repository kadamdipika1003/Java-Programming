public class NestedIF{
    public static void main(String[] args) {
      int n=20;
       
        if(n%2==0)
          {
          System.out.println("Number is Even");
            if(n>0){
                 System.out.println("Number is Positive");
                      }
            else{
                System.out.println("Number is Negative");
                    }
          }
        else{ 
             System.out.println("Number is Odd");
          }
     }
}