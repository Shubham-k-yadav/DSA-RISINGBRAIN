class Solution {
    public int kthSmallest(int[][] m, int k) {
        int n = m.length;

        int low = m[0][0];
        int high = m[n - 1][n - 1];

        while (low < high) {
            int mid = low + (high - low) / 2;
            int count = countLessEqual(m, mid);

            if (count < k) {
                low = mid + 1;
            } else {
                high = mid;
            }

        }
        return low;
    }

    private int countLessEqual(int[][] m, int mid) {

        int n = m.length;
        int r = n - 1;
        int c = 0;
        int count = 0;

        while (r >= 0 && c < n) {

            if (m[r][c] <= mid) {
                count += r + 1;
                c++;
            } else {
                r--;
            }
        }

        return count;
    }
}