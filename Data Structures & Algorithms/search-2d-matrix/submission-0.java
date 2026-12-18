class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length;
        int columns = matrix[0].length;

        int top = 0;
        int bot = rows - 1;

        while(top <= bot){
            int row = (top + bot) / 2;
            if(target > matrix[row][columns - 1]){
                top = row + 1;
            }else if(target < matrix[row][0]){
                bot = row - 1;
            }else{
                break;
            }
        }

        if(!(top <= bot)){
            return false;
        }

        int row = (top + bot) / 2;
        int left = 0;
        int right = columns - 1;
        while(left <= right){
            int m = (left + right) / 2;
            if( target > matrix[row][m]){
                left = m + 1;
            }else if(target < matrix[row][m]){
                right = m - 1;
            }else{
                return true;
            }
        }

        return false;
    }
}
