public class Cost {
    public static void main(String[] args) {
        String s="A Core i7 laptop price is 85000 tk and a gaming mouse price is 2500 tk. If I buy the laptop and 1 piece of mouse, what will be my total cost after giving 15% discount?";
        int begin_index=s.indexOf("8");
        int end_index=s.indexOf("1");
        int index=s.indexOf("15");
        String replace_s=s.replaceAll("[^0-9]"," ").substring(begin_index,end_index);
        String replace=s.replaceAll("[^0-9]"," ").substring(index);
        String a=replace_s+replace;
        String b=a.replaceAll(" +"," ");
        String [] split=b.split(" ");
        double d=Double.parseDouble(split[0]);
        double e=Double.parseDouble(split[1]);
        double f=Double.parseDouble(split[2]);
        int g=(int)((d+e)-(d+e)*(f/100));
        System.out.println(g);
    }
}
