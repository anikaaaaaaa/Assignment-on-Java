import java.util.LinkedHashSet;
public class RepetitiveNumber {
    public static void main(String[] args) {
        int[]a={1, 2, 3, 4, 4, 5, 6, 6, 7};
        LinkedHashSet<Integer>hashset=new LinkedHashSet();
        LinkedHashSet<Integer>duplicatehashset=new LinkedHashSet();
        for(int i:a){
            if(!hashset.add(i)){
                duplicatehashset.add(i);
            }
            hashset.add(i);
        }
        StringBuilder sb=new StringBuilder();
        for(int j:duplicatehashset){
            sb.append(j).append(", ");
        }

        if(sb.length()>0){
            sb.setLength(sb.length()-2);

        }
        System.out.println(sb);

    }
}
