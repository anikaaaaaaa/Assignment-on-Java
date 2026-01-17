import java.util.HashSet;

public class UniqueCharacterAndSum {
    public static void main(String[] args) {
        String str="abcaabbcc";
        char ch[]=str.toCharArray();
        HashSet<Character>hashSet=new HashSet();
        for(char s:ch){
            hashSet.add(s);
        }
        StringBuilder sb=new StringBuilder();
        for(char c:hashSet){
            sb.append(c).append(",");
        }
        if(sb.length()>0){
            sb.setLength(sb.length()-1);

        }
        System.out.println("Unique character:"+sb);


        System.out.println("Total unique characters:" +hashSet.size());

    }
}
