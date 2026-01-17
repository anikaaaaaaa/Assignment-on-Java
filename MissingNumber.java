public class MissingNumber {
    public static void main(String[] args) {
        int number[]={0,1,2,4,5};
        int sum=0;
        int missing_number;
        for(int i=0;i< number.length;i++){
            sum=sum+number[i];
        }
        missing_number=((number.length)*(number.length+1))/2-sum;
        System.out.println(missing_number);
    }
}

