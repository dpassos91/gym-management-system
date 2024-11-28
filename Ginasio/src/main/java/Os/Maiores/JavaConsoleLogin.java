package Os.Maiores;

import java.util.Scanner;

public class JavaConsoleLogin {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Username: ");
        String username= input.nextLine();
        System.out.print("Password: ");
        String password= input.nextLine();
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
        if (username.equals(username)){
            if (password.equals("asd123")){
                System.out.println("Logged in correctly...");
            }
            else{
                System.out.println("Password is wrong :(");
            }
        }

    // Mexi nisto
    }
}