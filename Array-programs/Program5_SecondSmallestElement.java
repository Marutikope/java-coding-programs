
public class Program5_SecondSmallestElement {

    public static void main(String[] args) {

        int arr[] = {23, 54, 12, 76, 45, 34, 98};

        int Smallest = Integer.MAX_VALUE;
        int SecondSmallest = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] < Smallest) {
                SecondSmallest = Smallest;
                Smallest = arr[i];
            } else if (arr[i] < SecondSmallest && arr[i] > Smallest) {

                SecondSmallest = arr[i];

            }

        }

        System.out.println("Smallest element: " + Smallest);
        System.out.println("SecondSmallest: " + SecondSmallest);
    }
}
