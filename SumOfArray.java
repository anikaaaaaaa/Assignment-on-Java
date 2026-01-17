public class SumOfArray{
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0){
                return false;
            }

        }
        return true;
    }
    public static void main(String[] args) {
        int nums[] = {11, 7, 2, 15, 6};
        int sum = 0;

        for (int num : nums) {
            if (isPrime(num)) {
                sum += num;
            }
        }

        System.out.println("Sum of prime numbers: " + sum);
    }
}
