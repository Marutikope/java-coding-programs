
public class Program4_SecondLargestElement {

    public static void main(String[] args) {

        int arr[] = {23, 54, 12, 76, 45, 34, 98};

        int largest = Integer.MIN_VALUE;
        int SecondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > largest) {
                SecondLargest = largest;
                largest = arr[i];
            } else if (arr[i] > SecondLargest && arr[i] < largest) {

                SecondLargest = arr[i];

            }

        }

        System.out.println("Largest element: " + largest);
        System.out.println("SecondLargest: " + SecondLargest);
    }

}
