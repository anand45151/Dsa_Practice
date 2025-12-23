import java.util.Arrays;

class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        int[] arr = new int[nums1.length + nums2.length];
        int k = 0;
        for (int x : nums1) arr[k++] = x;
        for (int y : nums2) arr[k++] = y;
        Arrays.sort(arr);
        int n = arr.length;
        if (n % 2 == 0) {
            return arr[n / 2];
        } else {
            return (arr[n / 2 - 1] + arr[n / 2]) / 2.0;

        }

    }
}

public class NeetCode {
    public static void main(String[] args) {
        Solution obj = new Solution();
        int[] m;
        int[] n;
        m = new int[]{1, 2};
        n = new int[]{3, 4};
        System.out.println(obj.findMedianSortedArrays(m, n));

    }
}
