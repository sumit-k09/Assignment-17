public class CountVowelsAndDigit
{
    public static void main(String[] args) {

        String str="1 Year Later";

        str=str.toLowerCase();

        int vowels=0;
        int digit=0;

        for(int i=0;i<str.length();i++)
        {
            char ch=str.charAt(i);

            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
            {
                vowels++;
            }
            else if(ch>='0'&&ch<='9')
            {
                digit++;
            }
        }
        System.out.println("Vowels in String ="+vowels);
        System.out.println(("Digits in String ="+digit));
    }
}
