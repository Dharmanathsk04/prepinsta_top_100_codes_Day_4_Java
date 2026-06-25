package day_4;

import java.util.Scanner;

public class gcd1 {
    

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("enter first number : ");
        int num1 = sc.nextInt();

        System.out.println("enter second number : ");
        int num2 = sc.nextInt();


        while(num2 != 0) {

            int temp = num2;
            num2 = num1 % num2;
            num1 = temp;
        }

        System.out.println("GCD : "+num1);

        sc.close();
    }
}
