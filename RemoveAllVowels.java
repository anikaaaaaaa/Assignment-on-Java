public class RemoveAllVowels {
    public static void main(String[] args) {
        String str="I am a SQA Engineer";
        String vowels="aeiouAEIOU";
        char ch[]=str.toCharArray();
        StringBuilder sb=new StringBuilder();
        for(char c:ch){
            if(vowels.indexOf(c)==-1){
                sb.append(c);
            }
        }

        System.out.println(sb.toString().toLowerCase().trim());
    }
}
