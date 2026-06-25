package day_4;

public class gcd3 {
    

    public static void main(String[] args) {
        

        int num1 = 36, num2 = 60, hcf;

        hcf = getHCF (num1, num2);

        System.out.println("the hcf : "+hcf);
    }

    static int getHCF(int a, int b) {

        return b == 0 ? a : getHCF(b, a % b);
    }
}
