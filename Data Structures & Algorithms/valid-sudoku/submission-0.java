class Solution {
    public boolean isValidSudoku(char[][] board) {
        // HashSet<Integer> r = new HashSet<>();
        // HashSet<Integer> c = new HashSet<>();
        // HashSet<Integer> g = new HashSet<>();
        HashSet<Character> row [] = new HashSet[9];
        HashSet<Character> col [] = new HashSet[9];
        HashSet<Character> grid [] = new HashSet[9];
        for (int i = 0; i < 9; i++) {
            row[i] = new HashSet<>();
            col[i] = new HashSet<>();
            grid[i] = new HashSet<>();
        }

        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j]!='.'){
                    // character found
                    //row check
                    Character curr = board[i][j];
                    if(row[i].contains(curr)){
                        return false;
                    }
                    else{
                        row[i].add(curr);
                    }
                    //col check
                    if(col[j].contains(curr)){
                        return false;
                    }
                    else{
                        col[j].add(curr);
                    }
                    //grid check
                    int g = (i / 3) * 3 + (j / 3);
                    if(grid[g].contains(curr)){
                        return false;
                    }
                    else{
                        grid[g].add(curr);
                    }

                }
            }
        }
        return true;
    }
}