class Solution {
    public int[] findPeakGrid(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;
        int left = 0;
        int right = cols - 1;
        while (left <= right) {
            int midCol = left + (right - left) / 2;
            int maxRow = 0;
            for (int r = 1; r < rows; r++) {
                if (mat[r][midCol] > mat[maxRow][midCol]) {
                    maxRow = r;
                }
            }
            int currVal = mat[maxRow][midCol];
            int leftVal = (midCol > 0) ? mat[maxRow][midCol - 1] : -1;
            int rightVal = (midCol < cols - 1) ? mat[maxRow][midCol + 1] : -1;
            if (currVal > leftVal && currVal > rightVal) {
                return new int[]{maxRow, midCol};
            } else if (leftVal > currVal) {
                right = midCol - 1;
            } else {
                left = midCol + 1;
            }
        }
        return new int[]{-1, -1};
    }
}