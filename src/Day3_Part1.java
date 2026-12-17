import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Day3_Part1 {
    public static void main(String[] args) throws IOException {
//        char[][] forest = new char[][]{
//                {'#', '.', '.', '.', '#'},
//                {'.', '#', '.', '#', '.'},
//                {'.', '.', '.', '.', '.'},
//                {'.', '#', '.', '#', '.'},
//                {'#', '.', '.', '.', '#'},
//        };

        List<String> forestInput = Files.readAllLines(Path.of("inputs/Day3_Inputs.txt"));
        int n = forestInput.getFirst().length();

        char[][] forest = new char[n][n];

        for(int row = 0; row < n; row++){
            forest[row] = forestInput.get(row).toCharArray();
        }

        int totalSquares = 0;

        for(int row = 0; row < n; row++){

            for(int col = 0; col < n; col++){
                int stepSize = 1;
                while(row+stepSize < n && col+stepSize < n){
                    if(forest[row][col] == '#' && forest[row][col+stepSize] == '#' && forest[row+stepSize][col] == '#' && forest[row+stepSize][col+stepSize] == '#'){
                        totalSquares++;
                    }
                    stepSize++;
                }
            }
        }

        System.out.println(totalSquares);
    }
}
