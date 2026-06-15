class Ascii 
{
    public static void main(String args[])
    {
        /*String s="bits";
        char[] ch=s.toCharArray(); //to convert string to array in the form of character
        for(char c:ch) {
        System.out.println(c+"->"+(c-96)); }*/
        /*char ch='0';
        System.out.println((int)ch);*/ //to get ascii value of alphabet,digits and special characters
        String s="a1s2c5d8";
        int sum=0;
        for(int i=0;i<s.length();i++) {
            if(s.charAt(i)>='0' && s.charAt(i)<='9')
            {
                sum+=(int)s.charAt(i)-'0';  // sum of digits in string
            }
        }
        System.out.println(sum);
         
 

        


    }
}