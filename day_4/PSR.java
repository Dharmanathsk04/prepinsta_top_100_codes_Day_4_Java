package day_4;

import java.util.Scanner;

public class PSR {
    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter a number : ");
        int num = sc.nextInt();

        int sqrt = (int) Math.sqrt(num);



        if(sqrt * sqrt == num) {

            System.out.println(num + "is a perfect square ");
        }

        else {

            System.out.println(num + "is not perfect square ");
        }

        sc.close();
    }
}
