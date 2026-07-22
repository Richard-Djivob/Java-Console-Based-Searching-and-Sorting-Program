public class SortingAlgorithms2{
    public static void selectionSort(int[] array) {
        for (int i = 0; i <= array.length - 2; i++) {
            int minIndex = i;
            for (int j = i + 1; j <= array.length-1; j++) {
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = array[minIndex];
            array[minIndex] = array[i];
            array[i] = temp;
        }
    }
    public static void insertionSort(int[] array) {
        for (int i = 1; i <= array.length - 1; i++) {
            int key = array[i];
            int j = i - 1;
            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
    } 
    public static void bubbleSort(int[] array) {
        for (int i = 0; i <= array.length - 2; i++) {
            for (int j = 0; j <= array.length - 2 - i; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }
}
