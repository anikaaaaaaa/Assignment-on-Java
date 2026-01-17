public class MaxAndSecMax {
    public static void main(String[] args) {
        int number[]={15, 2, 11, 6, 7};
        int max=Integer.MIN_VALUE;
        int secondMax=Integer.MIN_VALUE;
        int difference;
        for(int i=0;i<number.length;i++){
            if(number[i]>max){
                secondMax=max;
                max=number[i];
            }
            else{
                if((max>number[i])&&(secondMax<number[i])){
                    secondMax=number[i];

                }
            }
        }
        difference=max-secondMax;
        System.out.println(difference);
    }
}
