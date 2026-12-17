import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class Day2 {
    public static void main(String[] args) throws IOException {
        // Program
        //char[] program = new char[] {'v', 'r', 'v', 'b', 'v', 'g'};
        char[] program = Files.readString(Path.of("inputs/Day2_Inputs.txt")).toCharArray();
        String waypointPattern = "roygbv";

        // Freq array
        int[] freq = new int[6];

        for(char p : program){
            int index = waypointPattern.indexOf(p);
            freq[index]++;
        }

        int currentPosition = 0;
        int totalDistance = 0;

        for(int i = 0; i < program.length; i++){

            int maxDistance = 0;
            int selectedIndex = 0;

            for(int j = 0; j < 6; j++){
                if(freq[j] == 0) continue;

                int distance = (j - currentPosition + 6) % 6;

                if(distance == 0) distance = 6;

                if(maxDistance < distance){
                    maxDistance = distance;
                    selectedIndex = j;
                }
            }

            totalDistance += maxDistance;
            freq[selectedIndex]--;
            currentPosition = selectedIndex;
        }

        System.out.println(totalDistance);
    }

    private static void part1() throws IOException {
        char[] program = Files.readString(Path.of("inputs/Day2_Inputs.txt")).toCharArray();

        // Waypoint
        String waypointPattern = "roygbv";
        char[] waypoint = waypointPattern.repeat(program.length * 6).toCharArray();

        int currentPosition = 0;
        int distance = 0;

        while(currentPosition < program.length && distance < waypoint.length){
            distance++;

            if(waypoint[distance] == program[currentPosition]){
                currentPosition++;
            }
        }

        System.out.println(distance);
    }
}
