package Recursion;

import java.util.*;

public class RecursionCombos {
    public static void main(String[] args) {
//        int n = 4;
//        for(List<String> board: NQueens(n))
//        {
//            for (String row:board)
//            {
//                System.out.println(row);
//            }
//            System.out.println();
//        }

//        char[][] board = {
//                {'9', '5', '7', '.', '1', '3', '.', '8', '4'},
//                {'4', '8', '3', '.', '5', '7', '1', '.', '6'},
//                {'.', '1', '2', '.', '4', '9', '5', '3', '7'},
//                {'1', '7', '.', '3', '.', '4', '9', '.', '2'},
//                {'5', '.', '4', '9', '7', '.', '3', '6', '.'},
//                {'3', '.', '9', '5', '.', '8', '7', '.', '1'},
//                {'8', '4', '5', '7', '9', '.', '6', '1', '3'},
//                {'.', '9', '1', '.', '3', '6', '.', '7', '5'},
//                {'7', '.', '6', '1', '8', '5', '4', '.', '9'}
//        };
//
//        sudokuSolver(board);
//
//        for(int i=0; i<9; i++)
//        {
//            for(int j=0; j<9; j++)
//            {
//                System.out.print(board[i][j] + " ");
//            }
//            System.out.println();
//        }

//        System.out.println(palindromePartitioning("aabb"));

//        int[][] maze = {
//                {1, 0, 0, 0},
//                {1, 1, 0, 1},
//                {1, 1, 0, 0},
//                {0, 1, 1, 1}
//        };
//        int n = maze.length;
//
//        List<String> paths = ratInMaze(maze, n);
//
//        for (String p : paths) {
//            System.out.println(p + " ");
//        }

        int n = 4;
        int k = 17;
        System.out.println(KthPermutationSequence(n, k));
    }

    //Approach 1:

    //tc: O(n!*n) try all permutations to place a Q and N for safety check
    //sc: O()

//    private static List<List<String>> NQueens(int n) {
//        List<List<String >> ans = new ArrayList<>();
//        char[][] board = new char[n][n];
//
//        for(int i=0; i<n; i++)
//        {
//            Arrays.fill(board[i], '.');
//        }
//
//        helperNQueens(0, n, board, ans);
//        return ans;
//    }
//
//    private static void helperNQueens(int col, int n, char[][] board, List<List<String>> ans)
//    {
//        //base case
//        if(col == n)
//        {
//            List<String> temp = new ArrayList<>();
//            for (int i = 0; i < n; i++) {
//                temp.add(new String(board[i]));
//            }
//            ans.add(temp);
//            return;
//        }
//
//        for(int row=0; row<n; row++)
//        {
//            if(isSafe(col, row, board, n))
//            {
//                //if safe place a queen
//                board[row][col] = 'Q';
//                //go ahead for next col
//                helperNQueens(col+1, n, board, ans);
//
//                //backtrack: remove Q before backtracking
//                board[row][col] = '.';
//            }
//        }
//    }
//
//    private static boolean isSafe(int col, int row, char[][] board, int n)
//    {
//        //left diagonal on same row
//        for(int i = 0; i<col; i++)
//        {
//            if(board[row][i] == 'Q') return false;
//        }
//
//        //upperLeft diagonal
//        for(int i=row, j=col; i>=0 && j>=0; i--,j--)
//        {
//            if(board[i][j] == 'Q') return false;
//        }
//
//        //lowerLeft diagonal
//        for(int i=row, j=col; i<n && j>=0; i++, j--)
//        {
//            if (board[i][j] == 'Q') return false;
//        }
//
//        return true;
//    }

    //Approach 2:
    private static List<List<String>> NQueens(int n)
    {
        List<List<String >> answer = new ArrayList<>();
        char[][] board = new char[n][n];
        for(int i=0; i<n; i++)
        {
            Arrays.fill(board[i],'.');
        }
        int[] leftRow = new int[n];
        int[] upperDiagonal = new int[2*n-1];
        int[] lowerDiagonal = new int[2*n-1];
        helperNQueens(0, n, board, leftRow, upperDiagonal, lowerDiagonal, answer);

        return answer;
    }

    private static void helperNQueens(int col, int n, char[][] board,int[] leftRow, int[] upperDiagonal,
                                      int[] lowerDiagonal, List<List<String>> answer)
    {
        if(col == n)
        {
            List<String> temp = new ArrayList<>();
            for(char[] i:board)
            {
                temp.add(new String(i));
            }
            answer.add(temp);
            return;
        }

        for(int row=0; row<n; row++)
        {
            //safety check
            if(leftRow[row] == 0 && upperDiagonal[n-1+col-row] ==0 && lowerDiagonal[row+col] ==0)
            {
                //place queen and hash the positions.
                board[row][col] = 'Q';
                leftRow[row] = 1;
                lowerDiagonal[row+col] = 1;
                upperDiagonal[n-1+col-row] = 1;

                helperNQueens(col+1, n, board, leftRow, upperDiagonal, lowerDiagonal, answer);

                //backtrack: remove queen and uncheck the hashes.
                board[row][col] = '.';
                leftRow[row] = 0;
                lowerDiagonal[row+col] = 0;
                upperDiagonal[n-1+col-row] = 0;
            }
        }
    }

    //tc: O(9^81) or O(9^n^2) and sc: O(1)
    static boolean sudokuSolver(char[][] board)
    {
        for(int i=0; i<9; i++)
        {
            for(int j=0; j<9; j++)
            {
                //check for an empty spot
                if(board[i][j] == '.')
                {
                    for(char c='1'; c<='9'; c++)
                    {
                        //check if some char fits the empty spot.
                        if(isValid(board, i, j, c))
                        {
                            //only if it's a valid char, place it
                            board[i][j] = c;

                            //after first placement the updated board is sent for further recursion
                            //after placing all it keeps returning true and the ultimate head returns true;
                            if(sudokuSolver(board)) return true;

                            //backtrack
                            //after placing one position, if in the second recursion if nothing 1-9
                            //is valid, this loop ends and that child recursion would have return false
                            //that is whn backtrack happens.
                            board[i][j] = '.';
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
    static boolean isValid(char[][] board, int row, int col, char c)
    {
        //for the sub-grid check
        int subGridRowStart = 3*(row/3);
        int subGridColStart = 3*(col/3);

        for(int i=0; i<9; i++)
        {
            //col check for duplicates
            if(board[i][col] == c) return false;

            //check row for duplicates
            if(board[row][i] == c) return false;

            //check for duplicates in the local 3x3 sub-grid
            if(board[subGridRowStart + i/3][subGridColStart + i%3] == c) return false;
        }
        return true;
    }

    //tc: n*2^n
    //sc: n*2^n + n for recursion stack, n
    static List<List<String>> palindromePartitioning(String s)
    {
        List<List<String>> answer = new ArrayList<>();

        helperPalindromePartitioning(s, 0, answer, new ArrayList<>());

        return answer;
    }

    static void helperPalindromePartitioning(String s, int index, List<List<String >> answer, List<String> current)
    {
        //base case
        if(index == s.length())
        {
            answer.add(new ArrayList<>(current));
            return;
        }

        for(int i=index; i<s.length(); i++)
        {
            if(isPalindrome(s, index, i))
            {
                current.add(s.substring(index, i+1));
                helperPalindromePartitioning(s, i+1, answer, current);
                current.remove(current.size()-1);
            }
        }
    }

    static boolean isPalindrome(String s, int start, int end)
    {
        while(start<=end)
        {
            if(s.charAt(start) != s.charAt(end))
            {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    //approach 1:
    //tc: 4^(n^2) : trying 4 directions per coordinate in maze;
    //sc: O(n^2): n^2 for stack space and n^2 for visited
    //approach 2:
    static List<String> ratInMaze(int[][] maze, int n)
    {
        //approach 1:
//        List<String> answer = new ArrayList<>();
//        int[][] visited = new int[n][n];
//        //check for possibility at start point
//        if(maze[0][0] ==1)
//        {
//            helperRatInMaze(0, 0, "", maze, n, visited, answer);
//        }

        //approach 2:
        List<String > answer = new ArrayList<>();
        //direction (x,y) coordinated in the order of
        int[] dx = {1, 0, 0, -1};
        int[] dy = {0, -1, 1, 0};

        helperRatInMaze(0,0, n, dx, dy, "", maze, answer);

        return answer;
    }

    //approach 1:
//    static void helperRatInMaze(int row, int col, String current, int[][] maze, int n, int[][] visited,List<String> answer)
//    {
//        //base
//        if(row == n-1 && col == n-1)
//        {
//            answer.add(current);
//            return;
//        }
//
//        //down
//        if(isSafe(row+1, col, n, maze, visited))
//        {
//            visited[row+1][col] = 1;
//            helperRatInMaze(row+1, col, current+"D" , maze, n, visited, answer);
//            visited[row+1][col] = 0;
//        }
//
//        //left
//        if(isSafe(row, col-1, n, maze, visited))
//        {
//            visited[row][col-1] = 1;
//            helperRatInMaze(row, col-1, current+"L", maze, n, visited, answer);
//            visited[row][col-1] = 0;
//        }
//
//        //right
//        if(isSafe(row, col+1, n, maze, visited))
//        {
//            visited[row][col+1] = 1;
//            helperRatInMaze(row, col+1, current+"R", maze, n, visited, answer);
//            visited[row][col+1] = 0;
//        }
//
//        //up
//        if(isSafe(row-1, col, n, maze, visited))
//        {
//            visited[row-1][col] = 1;
//            helperRatInMaze(row-1, col, current+"U", maze, n, visited, answer);
//            visited[row-1][col] = 0;
//        }
//    }
//
//    static boolean isSafe(int row, int col, int n, int[][] maze, int[][] visited)
//    {
//        //check for row and col are in between 0 to n-1
//        //check if maze[row][col] is 0 or 1 => 1 is allowed to move
//        //check if visited[row][col] is 0 or 1 => 1 is visited and 0 is not visited.
//        return (row>=0 && row<n && col >=0 && col<n && maze[row][col] ==1 && visited[row][col]==0);
//    }

    //approach 2:
    static void helperRatInMaze(int row, int col, int n, int[] dx, int[] dy, String current, int[][] maze, List<String> answer)
    {
        if(row == n-1 && col == n-1)
        {
            answer.add(current);
            return;
        }

        String dir = "DLRU";
        maze[row][col] = 0;

        //explore 4 directions
        for(int i=0; i<4; i++)
        {
            int newRow = row + dx[i];
            int newCol = col + dy[i];

            if(newRow>=0 && newRow<n && newCol >=0 && newCol<n && maze[newRow][newCol] ==1)
            {
                helperRatInMaze(newRow, newCol, n, dx, dy, current+dir.charAt(i), maze, answer);
            }
        }
        maze[row][col] = 1;
    }

    /*Math behind the question
    * permutation of 4: [1,2,3,4] is the first permutation. To find the k = 16th one:
    *k-1 = 16;
    * factorial of n-1 = 3! = 6;
    *
    * 16/6 = 2 (indexed val of first permutation is the 1st val of kth permutation) = "3"
    *
    * remove 3 from the first permutation => [1,2,4]
    *
    * k = 16/6 = 2;
    * factorial 6/3 = 2;
    *
    * repeat the process of find 2nd permutation.
    *
    *
    * intuition: for [1,2,3,4]
    * fix 1, find permutation for [2,3,4] => 6 blocks=> fix 2 find [3,4] ; fix 3 find [2,4]; fix 4 find [2,3] ....continues.
    * fix 2, find permutation for [1,3,4] => 6 blocks
    * fix 3, find permutation for [1,2,4] => 6 blocks
    * fix 4, find permutation for [1,2,3] => 6 blocks
    *
    *
    * if we observe when we started with 4 elements and fix the first one, we get 6 permutations.
    * therefore when we look for 17th permutation (16th with 0 based indexing) we find it in the 3rd block
    * i.e. block starting with 3. That's how out answer starts with "3___"
    * */
    static String KthPermutationSequence(int n, int k)
    {
        StringBuilder ans = new StringBuilder();
        List<Integer> numbers = new ArrayList<>();
        int factorial = 1;

        //compute factorial and get the 1-(n-1) numbers
        for(int i=1; i<n; i++)
        {
            factorial = factorial * i;
            numbers.add(i);
        }
        //since loop will only add till n-1
        numbers.add(n);
        //since we do 0-based indexing;
        k = k-1;

        while(true)
        {
            //add the first element from the block aka k/factorial th index from numbers
            ans.append(numbers.get(k / factorial));
            numbers.remove(k/factorial);

            if(numbers.isEmpty()) break;

            k = k%factorial;
            factorial = factorial/numbers.size();
        }

        return ans.toString();
    }

}

