import java.util.Scanner;

public class FindPrimeNumber
{
    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);

        System.out.println("Enter a number>>");
        int num=scanner.nextInt();

        int count=0;
        for(int i=1;i<=num;i++)
        {
            if(num%i==0)
            {
                count++;
            }
        }
        if(count==2)
        {
            System.out.println("Number is Prime..");
        }else {
            System.out.println("Number is Not Prime..");
        }
    }
}
