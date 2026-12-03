import java.util.Arrays;

public class ArrayDemo {
    public static void main(String[] args) {
        int[] nums = {5, 3, 9, 1, 7};
        System.out.println(Arrays.toString(nums));

        Arrays.sort(nums);
        System.out.println("sorted: " + Arrays.toString(nums));
        System.out.println("index of 7: " + Arrays.binarySearch(nums, 7));

        int[] copy = Arrays.copyOf(nums, 7);
        System.out.println("copy: " + Arrays.toString(copy));

        int sum = 0;
        for (int n : nums) sum += n;
        System.out.println("sum=" + sum + " avg=" + (double) sum / nums.length);

        int[][] matrix = new int[3][3];
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                matrix[i][j] = i * 3 + j + 1;
        System.out.println(Arrays.deepToString(matrix));

        try {
            System.out.println(nums[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
