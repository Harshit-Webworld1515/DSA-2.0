import java.util.ArrayList;

public class Setmatrixzeroes {
    public void setZeroes(int[][] matrix) {
        ArrayList<Integer> row = new ArrayList<>();
        ArrayList<Integer> col = new ArrayList<>();
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                if(matrix[i][j]==0){
                    row.add(i);
                    col.add(j);
                }
            }
        }
        for(int i=0;i<matrix.length;i++){
            if(row.contains(i)){
            for(int j=0;j<matrix[i].length;j++){
                matrix[i][j]=0;
            }
            }
        }
        for(int j=0;j<matrix[0].length;j++){
            if(col.contains(j)){
                for(int i=0;i<matrix.length;i++){
                    matrix[i][j]=0;
                }
            }
        }
    }
}

