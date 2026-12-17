import java.util.Scanner;
public class InputValidation{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter your name:");
    String input = sc.nextLine();
    String name = input.trim();
    name = name.replaceAll("[\\p{Cntrl}]","");
    if(name.isEmpty()){
      System.out.println("Invalid input:name is empty.");
     }else if(name.length()>50)
     {
     System.out.println("Invalid input:name is too long.");
     }
     else if(!name.matches("[\\p{L},'-]+"))
     { 
     System.out.println("Valid name:"+name);
     }
     sc.close();
   }
} 
