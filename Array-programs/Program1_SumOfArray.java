
public class Program1_SumOfArray {

    public static void main(String[] args) {

        int[] arr = {30, 24, 78, 98, 45};

        int sum = 0;

        for (int i = 0; i < arr.length; i++) {

            sum = sum + arr[i];
        }

        System.out.println("Sum of Arrays: " + sum);
    }
}
