public class Orchard {

    
    static int[] rowDir = { -1, -1, -1,  0,  0,  1,  1,  1 };
    static int[] colDir = { -1,  0,  1, -1,  1, -1,  0,  1 };

    
    static int dfs(char[][] matrix, boolean[][] visited, int row, int col) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        
        if (row < 0 || row >= rows ||
            col < 0 || col >= cols ||
            visited[row][col]      ||
            matrix[row][col] != 'T') {
            return 0;
        }

        visited[row][col] = true;

        int count = 1; 

       
        for (int d = 0; d < 8; d++) {
            int newRow = row + rowDir[d];
            int newCol = col + colDir[d];
            count += dfs(matrix, visited, newRow, newCol);
        }

        return count;
    }

    static void findOrchards(char[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        boolean[][] visited = new boolean[rows][cols];

        
        System.out.println("Input Matrix:");
        System.out.println("─────────────────");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("─────────────────");

        StringBuilder output = new StringBuilder("Output: ");
        int orchardCount = 0;


        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

               
                if (matrix[i][j] == 'T' && !visited[i][j]) {
                    int size = dfs(matrix, visited, i, j);

                    if (orchardCount > 0) {
                        output.append(", ");
                    }
                    output.append(size);
                    orchardCount++;
                }
            }
        }

        System.out.println(output.toString());  // Output: 5, 3
        System.out.println("─────────────────");
        System.out.println("Total Orchards: " + orchardCount);
    }


    public static void main(String[] args) {

        char[][] matrix = {
            {'O', 'T', 'O', 'O'},
            {'O', 'T', 'O', 'T'},
            {'T', 'T', 'O', 'T'},
            {'O', 'T', 'O', 'T'}
        };

        findOrchards(matrix);
    }
}