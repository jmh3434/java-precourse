import java.util.Arrays;

// Lesson 15: quick sort with a middle pivot.
class QuickSort {
    public static void main(String[] args) {
        Integer[] integerArray = new Integer[] { 12, 13, 24, 10, 3, 6, 90, 70 };
        quickSort( integerArray, 0, integerArray.length - 1 ); // sort with quicksort
        System.out.println(Arrays.toString(integerArray)); // check our results!
    }
    public static void quickSort(Integer[] array, int low, int high) {
        if (array == null || array.length == 0){ //check for empty or null array
            return;
        }
        if (low >= high){
            return;
        }

        int middle = low + (high - low) / 2; //Get the pivot element from the middle of the list
        int pivot = array[middle];

        int i = low; // make left < pivot
        int j = high; // make right > pivot

        while (i <= j) {

            while (array[i] < pivot) { // Keep checking until all values on the left side array are lower than pivot
                i++;
            }
            while (array[j] > pivot) { // Keep checking until all values on the right side array are greater than pivot
                j--;
            }
            //Now compare values from both side of lists to see if they need swapping
            //After swapping move the iterator on both lists
            if (i <= j) {
                swap (array, i, j);
                i++;
                j--;
            }
        }
        // recursively sort the  two sub arrays (same operation as above)
        if (low < j){
            quickSort(array, low, j);
        }
        if (high > i){
            quickSort(array, i, high);
        }
    }
    public static void swap (Integer array[], int x, int y) {
        int temp = array[x];
        array[x] = array[y];
        array[y] = temp;
    }
}
