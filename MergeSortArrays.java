import java.util.Arrays;
public class MergeSortArrays {
    public static void main(String[] args) {
        int[] a = {5, 1, 9};
        int[] b = {2, 7, 4};
        int[] merged = new int[a.length + b.length];
        System.arraycopy(a, 0, merged, 0, a.length);
        System.arraycopy(b, 0, merged, a.length, b.length);
        Arrays.sort(merged);
        System.out.println("Merged & sorted: " + Arrays.toString(merged));
    }
}