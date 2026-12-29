
public class Program3_SmallestElement {

    public static void main(String[] args) {

        int arr[] = {23, 54, 12, 76, 34, 87, 56};

        int smallest = arr[0];

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] < smallest) {
                smallest = arr[i];
            }
        }
        System.out.println("Smallest: " + smallest);
    }
}
