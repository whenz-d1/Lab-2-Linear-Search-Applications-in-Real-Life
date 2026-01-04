import java.util.Scanner;

public class LinearSearch {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Prepare the dataset
        int[] studentIDs = {105, 210, 356, 478, 512, 630, 478, 356};

        // Step 2: Ask user for the target ID
        System.out.print("Enter the Student ID to search: ");
        int targetID = scanner.nextInt();

        // Step 3: Call the linear search function
        int position = linearSearch(studentIDs, targetID);

        // Step 4: Display search result
        if (position != -1) {
            System.out.println("Student ID " + targetID + " found at position: " + position);
        } else {
            System.out.println("Student ID " + targetID + " not found.");
        }

        // Step 5: Count duplicates
        int duplicateCount = countDuplicates(studentIDs, targetID);
        if (duplicateCount > 1) {
            System.out.println("Student ID " + targetID + " appears " + duplicateCount + " times.");
        } else if (duplicateCount == 1) {
            System.out.println("Student ID " + targetID + " appears only once.");
        }

        scanner.close();
    }

    // Linear Search Method – returns first position of target or -1
    public static int linearSearch(int[] array, int target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i; // Return position if found
            }
        }
        return -1; // Not found
    }

    // Count duplicates of the target in the array
    public static int countDuplicates(int[] array, int target) {
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                count++;
            }
        }
        return count;
    }
}
