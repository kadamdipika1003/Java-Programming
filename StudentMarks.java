public class StudentMarks{
    public static void main(String[] args) {
int mark=210;
if(mark>=0 && mark<=100)
   if(mark>=90){
      System.out.println("Grade A");
        }
  else if(mark>=80){
   System.out.println("Grade B");
        }
  else if(mark>=70){
   System.out.println("Grade C");
        }
  else if(mark>=60){
   System.out.println("Grade D");
        } 
  else if(mark>=50){
   System.out.println("Grade F");
       }
else{
   System.out.println(" Fail !");
} 
else {
            System.out.println("Invalid Marks! Enter marks between 0 and 100.");
        }
}
}