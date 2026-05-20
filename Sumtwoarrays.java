public class Sumtwoarrays {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {4, 5, 6};
        int[] sumArray = new int[arr1.length];
        for (int i = 0; i < arr1.length; i++) {
            sumArray[i] = arr1[i] + arr2[i];
        }
        System.out.println("Sum of the two arrays:");
        for (int num : sumArray) {
            System.out.print(num + " ");
        }
    }
    
}
