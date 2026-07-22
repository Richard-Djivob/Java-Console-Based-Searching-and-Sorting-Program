import java.util.Arrays;
import java.util.Scanner;

public class UserInterface {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        while (true) {

            System.out.println("\n     Menu     " );
            System.out.println("1. Searching");
            System.out.println("2. Sorting");
            System.out.println("3. Exit");
            System.out.print( "Choose an option: ");

            int choice = input.nextInt();

            if (choice == 3) {
                System.out.println("Program terminated.");
                break;
            }
            else if (choice != 1 && choice != 2) {
                System.out.println("Invalid option. Please try again.");
                continue;
            }

            System.out.print("Enter the number of integers: ");
            int n = input.nextInt();

            int[] numbers = new int[n];

            System.out.println("Enter " + n + " integers:");

            for (int i = 0; i < n; i++) {
                numbers[i] = input.nextInt();
            }

            switch (choice) {

                case 1:

                    System.out.println("\nSearching Algorithms");
                    System.out.println("1. Linear Search");
                    System.out.println("2. Binary Search");

                    System.out.print("Choose: ");
                    int searchChoice = input.nextInt();

                    System.out.print("Enter target value: ");
                    int target = input.nextInt();

                    int index;

                    if (searchChoice == 1) {

                        index = SearchingAlgorithms.linearSearch(numbers, target);

                    } else {

                        Arrays.sort(numbers);

                        System.out.println("Sorted Array: " + Arrays.toString(numbers));

                        index = SearchingAlgorithms.binarySearch(numbers, target);
                    }

                    if (index == -1)
                        System.out.println("Target not found.");
                    else
                        System.out.println("Target found at index " + index);

                    break;

                case 2:

                    System.out.println("\nSorting Algorithms");
                    System.out.println("1. Bubble Sort");
                    System.out.println("2. Selection Sort");
                    System.out.println("3. Insertion Sort");
                    System.out.println("4. Merge Sort");
                    System.out.println("5. Quick Sort");

                    System.out.print("Choose: ");
                    int sortChoice = input.nextInt();

                    switch (sortChoice) {

                        case 1:
                            SortingAlgorithms.bubbleSort(numbers);
                            break;

                        case 2:
                            SortingAlgorithms.selectionSort(numbers);
                            break;

                        case 3:
                            SortingAlgorithms.insertionSort(numbers);
                            break;

                        case 4:
                            SortingAlgorithms.mergeSort(numbers, 0, numbers.length - 1);
                            break;

                        case 5:
                            SortingAlgorithms.quickSort(numbers, 0, numbers.length - 1);
                            break;

                        default:
                            System.out.println("Invalid choice.");
                    }

                    System.out.println("Sorted Array: " + Arrays.toString(numbers));

                    break;

                default:
                    System.out.println("Invalid option.");
            }

        }

        input.close();
    }
}