import java.util.HashSet;
public class RemoveDuplicateNumberAndSum {
    public static void main(String[] args) {
        int numbers[] = {11, 7, 7, 11, 2, 15, 6, 6};
        int sum=0;
        HashSet <Integer> hashSet=new HashSet();
        for(int a:numbers){
            hashSet.add(a);
        }
        for(int b:hashSet){
            sum=sum+b;
        }
        System.out.println(sum);

    }
}
