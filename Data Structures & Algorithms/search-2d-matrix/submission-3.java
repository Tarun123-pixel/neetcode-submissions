class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length ;
        int cols = matrix[0].length;
        int low =0;
        int high = rows * cols -1;
        while(low <= high){
            int mid = low + (high-low )/2;
            int row = mid / cols ;
            int col = mid % cols ;
            int midval = matrix[row][col];

            if(midval < target){
                low = mid +1 ;
            }
            else if (midval == target){
                return true  ;
            }
            else {
                high = mid -1;
            }
        }
        return false;
    }
}
