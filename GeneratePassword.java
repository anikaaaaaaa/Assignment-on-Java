import java.util.Random;
public class GeneratePassword {
    public static void main(String[] args) {

        String lowercase="abcdefghijklmnopqrstuvwxy";
        String uppercase="ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String number="1234567890";
        String characters="@#$%!";
        String a=lowercase+uppercase+number+characters;
        StringBuilder sb=new StringBuilder();
        Random random=new Random();
        sb.append(uppercase.charAt(random.nextInt(uppercase.length())));
        sb.append(lowercase.charAt(random.nextInt(lowercase.length())));
        sb.append(number.charAt(random.nextInt(number.length())));
        sb.append(characters.charAt(random.nextInt(characters.length())));
        String password= sb.toString();
        for(int i=4;i<8;i++){
            int random_int=random.nextInt(a.length());
            password=String.valueOf(sb.append(a.charAt(random_int)));

        }
        System.out.println(password);

        }

    }

