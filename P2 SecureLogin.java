import java.util.Scanner;
public class SecureLogin{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    String correctUsername = "admin";
    String correctPassword = "Admin@123";
    int maxAttempts = 3;
    int attempts = 0;
    boolean loggedIn = false;
    while(attempts < maxAttempts && !loggedIn){
      System.out.print("Username:");
      String username = sc.nextLine();
      System.out.print("Password:");
      String password = sc.nextLine();
      if(username.equals(correctUsername)&& password.equals(correctPassword)){
        loggedIn = true;
        System.out.println("Login successful!");
       }else{
        attempts++;
        System.out.println("Invalid credentials.");
        System.out.println("Attempts remaining:"+(maxAttempts - attempts));
       }
      }
      if(!loggedIn){
         System.out.println("Account locked due to repeated failed attempts.");
      }
      sc.close();
}
}
