public class Searchin2DMatrix {
    // public boolean searchinMatrix(int[][] matrix, int target) {
        // for(int i=0;i<matrix.length;i++){
            // int len= matrix[i].length-1;
            // if(matrix[i][len]>target){
                // for (int j = len; j>=0; j--){
                    // if (matrix[i][j]==target){
                        // return true;
                    // }
                // }
            // }
        // }
        // return false;
    // }
    public boolean searchMatrix(int[][] matrix, int target) {
        int si=0;
        int ei=matrix.length-1;
        while(ei>=si){
            int mid = (si + ei)/2;
            int i=0, top=matrix[mid].length-1;
            if(matrix[mid][i]<=target && matrix[mid][top]>=target){
                while(i<=top){
                    int center=(i+top)/2;
                    if(matrix[mid][center]==target){
                        return true;
                    }
                    else if(matrix[mid][center]>target){
                         top = center-1;
                    }
                    else{
                        i=center+1;
                    }
                }
                return false;
            }
            else if(matrix[mid][0]>target){
                ei=mid-1;
            }else{
                si=mid+1;
            }
        }
        return false;
    }
}

