public class NumberOfMark {
    public static void main(String[] args) {
        int totalmarks =100;
        int totalques=15;
        for(int i=1;i<=totalques;i++){
            int j=totalques-i;
            if((5*j+10*i==totalmarks)&&(i+j==totalques)){
                System.out.println("5-mark questions: "+ i);
                System.out.println("10-mark questions: "+ j);
                break;
            }
        }
    }
}
