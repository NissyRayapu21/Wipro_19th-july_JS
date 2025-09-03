package corejavaone;
import java.util.ArrayList;
import java.util.Scanner;

public class MyClass {

    public static int findLargestSublistSum(ArrayList<Integer> nums) {
        // WRITE YOUR LOGIC HERE
        int maxEndingHere = nums.get(0);
        int maxSoFar = nums.get(0);

        for (int i = 1; i < nums.size(); i++) {
            int num = nums.get(i);
            maxEndingHere = Math.max(num, maxEndingHere + num);
            maxSoFar = Math.max(maxSoFar, maxEndingHere);
        }

        return maxSoFar;
    }

    // Non editable starts here
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        int length = scanner.nextInt();
        scanner.nextLine();

        ArrayList<Integer> nums = new ArrayList<>();

        for (int i = 0; i < length; i++) {
            int value = scanner.nextInt();
            nums.add(value);
        }

        int result = findLargestSublistSum(nums);
        System.out.println(result);
    }
}