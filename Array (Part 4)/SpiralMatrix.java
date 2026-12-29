import java.util.*;
public class SpiralMatrix {

    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> list = new ArrayList<>();
        int startrow = 0;
        int endrow = matrix.length - 1;
        int startcol = 0;
        int endcol = matrix[0].length - 1;
        if (startrow == endrow) {
            for (int i = 0; i < matrix[0].length; i++) {
                if(matrix[0].length==1){
                    list.add(matrix[0][i]);
                    break;
                }
                list.add(matrix[startrow][i]);
            }
            return list;
        }
        if (startcol == endcol) {
            for (int i = 0; i < matrix.length; i++) {
                list.add(matrix[i][startcol]);
            }
            return list;
        }
        while (startrow <= endrow && startcol <= endcol) {
            for (int i = startcol; i <= endcol; i++) {
                list.add(matrix[startrow][i]);
            }
            startrow++;
            for (int i = startrow; i <= endrow; i++) {
                list.add(matrix[i][endcol]);
            }
            endcol--;
            for (int i = endcol; i >= startcol; i--) {
                list.add(matrix[endrow][i]);
            }
            endrow--;
            for (int i = endrow; i >= startrow; i--) {
                list.add(matrix[i][startcol]);
            }
            startcol++;
            if (startrow == endrow) {
                for (int i = startcol; i <= endcol; i++) {
                    list.add(matrix[startrow][i]);
                }
                break;
            }
            if (startcol == endcol) {
                for (int i = startrow; i <= endrow; i++) {
                    list.add(matrix[i][endcol]);
                }
                break;
            }

        }
        return list;
    }

}
