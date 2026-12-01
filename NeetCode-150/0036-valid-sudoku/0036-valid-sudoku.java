import java.util.*;
class Solution {
    public boolean isValidSudoku(char[][] board)
     {

        HashSet<String> seen = new HashSet<>();

        for(int row =0;row<9;row++)
        {
            for(int col =0;col<9;col++)
            {
                char num = board[row][col];

                if(num == '.')
                {
                    continue;
                }

                String rowkey = num + "row" + row;
                String colkey = num + "col" + col;
                String box = num + "box" + (row/3) + (col/3);

                if(seen.contains(rowkey) || seen.contains(colkey) || seen.contains(box))
                {
                    return false;
                }

                seen.add(rowkey);
                seen.add(colkey);
                seen.add(box);


            }
        }
        return true;
        
    
    }
}