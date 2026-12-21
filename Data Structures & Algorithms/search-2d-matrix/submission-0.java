class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int low=0;
        
        int row= matrix.length;
        int col=matrix[0].length;
        int high= row*col-1;

        while(low<=high){
            int mid=(low+high)/2;
            int midval=matrix[mid/col][mid%col];
            if(midval==target){
                return true;
            }
            else if(midval>target){
                high=mid-1;
                
            }
            else{
                low=mid+1;
            }
        }
        return false;
    }
}
