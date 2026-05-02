package sudoku;
import java.util.HashSet;
import java.util.HashMap;

class Sudoku {
    int[][] grid; // [0] Zeile, [1] Spalte
    // private int gridLen = grid[0].length;

    Sudoku(int[][] grid) {
        this.grid = grid;
    }

    // private static boolean check_blocks(HashMap<int[], HashSet<int>> blocks, int fixedValI, int unsureValI){
    //     int unsureFixedVal = ((curColumnI + 1) - ((curColumnI+ 1) % 3)) - 1;
    //     return blocks.get([fixedValI, unsureFixedVal])
 
    public boolean checkGrid() {
        // HashMap<int[], HashSet<int>> blocks = new HashMap<>();

        // Zeilen Loop
        for (int rowI = 0; rowI < 9; rowI++) {
            HashSet<Integer> occuredRowVals = new HashSet<>();

            // Spalten Loop
            for (int columnI = 0; columnI < 9; columnI++) {
                int num = grid[rowI][columnI];
                if (occuredRowVals.contains(num)) {
                    return false;
                }
                occuredRowVals.add(num);
            }
        }
        // Spalten Loop
        for (int columnI = 0; columnI < 9; columnI++) {
            HashSet<Integer> occuredColumnVals = new HashSet<>();
            
            // Zeilen Loop
            for (int rowI = 0; rowI < 9; rowI++) {
                int num = grid[columnI][rowI];
                
                if (occuredColumnVals.contains(num)) {
                    return false;
                }
                occuredColumnVals.add(num);
            } 
        }
        // checking blocks
        for (int rowI = 0; rowI < 3; rowI++) {
            for (int columnI = 0; columnI < 3; columnI++) {
                HashSet<Integer> occuredBlockVals = new HashSet<>();

                for (int innerRowI = 0; innerRowI < 3; innerRowI++) {
                    for (int innerColumnI = 0; innerColumnI < 3; innerColumnI++) {
                        int blockRowI = rowI * 3 + innerRowI;
                        int blockColumnI = columnI * 3 + innerColumnI;
                        
                        int num = grid[blockRowI][blockColumnI];
                        if (occuredBlockVals.contains(num)) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
}