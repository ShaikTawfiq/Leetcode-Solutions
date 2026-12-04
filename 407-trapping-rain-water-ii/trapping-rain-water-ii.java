import java.util.PriorityQueue;
class Solution {
    private static class Cell implements Comparable<Cell> {
        int row;
        int col;
        int height; 
        Cell(int row, int col, int height) {
            this.row = row;
            this.col = col;
            this.height = height;
        }
        @Override
        public int compareTo(Cell other) {
            return Integer.compare(this.height, other.height);
        }
    }
    private static final int[][] DIRS = {
        {1, 0}, {-1, 0}, {0, 1}, {0, -1}
    };
    public int trapRainWater(int[][] heightMap) {
        int m = heightMap.length;
        int n = heightMap[0].length;
        if (m < 3 || n < 3) {
            return 0;
        }
        boolean[][] visited = new boolean[m][n];
        PriorityQueue<Cell> minHeap = new PriorityQueue<>();
        for (int r = 0; r < m; r++) {
            offerBoundary(heightMap, visited, minHeap, r, 0);
            offerBoundary(heightMap, visited, minHeap, r, n - 1);
        }
        for (int c = 1; c < n - 1; c++) {
            offerBoundary(heightMap, visited, minHeap, 0, c);
            offerBoundary(heightMap, visited, minHeap, m - 1, c);
        }
        int trappedWater = 0;
        while (!minHeap.isEmpty()) {
            Cell curr = minHeap.poll();
            for (int[] dir : DIRS) {
                int nr = curr.row + dir[0];
                int nc = curr.col + dir[1];
                if (nr < 0 || nr >= m || nc < 0 || nc >= n || visited[nr][nc]) {
                    continue;
                }
                visited[nr][nc] = true;
                int neighborHeight = heightMap[nr][nc];
                if (curr.height > neighborHeight) {
                    trappedWater += curr.height - neighborHeight;
                }
                int effectiveHeight = Math.max(neighborHeight, curr.height);
                minHeap.offer(new Cell(nr, nc, effectiveHeight));
            }
        }
        return trappedWater;
    }
    private void offerBoundary(int[][] heightMap, boolean[][] visited,
                               PriorityQueue<Cell> minHeap, int r, int c) {
        if (visited[r][c]) {
            return;
        }
        visited[r][c] = true;
        minHeap.offer(new Cell(r, c, heightMap[r][c]));
    }
}