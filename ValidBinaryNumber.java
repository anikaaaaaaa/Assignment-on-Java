import java.util.Scanner;
public class ValidBinaryNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a binary string number");
        String binarynum=sc.next();
        boolean flag=true;
        for(int i=0;i< binarynum.length();i++){
            char c=binarynum.charAt(i);
            if((c!='0')&&(c!='1')){
                flag=false;
                break;
            }
        }
        System.out.println(flag);

    }
}
