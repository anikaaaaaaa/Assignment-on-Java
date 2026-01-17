public class RemoveSpecialCharacters {
    public static void main(String[] args) {
        String str="s@atur!day";
        String s=str.replaceAll("[^a-z]","");
        System.out.println(s);

    }
}
