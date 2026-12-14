public class MergeArray {

    public static void merge(int[] a, int[] b, int countA, int countB) {
        //checks array
        int indexA = countA - 1;
        int indexB = countB - 1;
        int merged = countA + countB - 1;

        // Check the back and place in end
        while (indexB >= 0) {
            if (indexA >= 0 && a[indexA] > b[indexB]) {
                a[merged] = a[indexA];
                indexA--;
            } else {
                a[merged] = b[indexB];
                indexB--;
            }
            merged--;
        }
    }

    public static void main(String[] args) {
        //0 is a buffer
        int[] a = {2, 5, 8, 12, 0, 0, 0};
        int[] b = {1, 6, 10};

        merge(a, b, 4, 3);

        //prints all values in array "a"
        for (int num : a) {
            System.out.print(num + " ");
        }
    }
}