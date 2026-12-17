import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Day3_Part2 {
    public static void main(String[] args) throws IOException {

        List<String> forestInput = Files.readAllLines(Path.of("inputs/Day3_Inputs.txt"));
        int n = forestInput.getFirst().length();

        char[][] forest = new char[n][n];

        for(int row = 0; row < n; row++){
            forest[row] = forestInput.get(row).toCharArray();
        }

        int totalSquares = 0;

        for(int row = 0; row < n; row++){
            for(int col = 0; col < n; col++){

                if(forest[row][col] != '#') continue;

                for(int rowDist = -n; rowDist < n; rowDist++){
                    for(int colDist = -n; colDist < n; colDist++){

                        if(rowDist == 0 && colDist == 0) continue;

                        int r1 = row + rowDist;
                        int c1 = col + colDist;

                        int r2 = row + rowDist + colDist;
                        int c2 = col + colDist - rowDist;

                        int r3 = row + colDist;
                        int c3 = col - rowDist;

                        if(
                            (r1 >= 0 && r1 < n && c1 >=0 && c1 < n && forest[r1][c1] == '#')
                            && (r2 >= 0 && r2 < n && c2 >= 0 && c2 < n && forest[r2][c2] == '#')
                            && (r3 >= 0 && r3 < n && c3 >= 0 && c3 < n && forest[r3][c3] == '#' )
                        ) {
                            totalSquares++;
                        }

                    }
                }
            }
        }

        System.out.println(totalSquares/4);
    }
}
