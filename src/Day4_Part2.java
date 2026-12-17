import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day4_Part2 {
    static void main(String[] args) throws IOException {
        List<String> barcodes = Files.readAllLines(Path.of("inputs/Day4_Inputs.txt"));

        // Combine into single String
        String barcode = String.join("", barcodes);

        int totalInstructionLength = 0;
        int initialPatternLength;

        // Get initial pattern length
        Set<Character> uniqueBarcodeCharacters = new HashSet<>();

        for(char currentChar: barcode.toCharArray()){
            if(currentChar != '?') uniqueBarcodeCharacters.add(currentChar);
        }

        initialPatternLength = uniqueBarcodeCharacters.size();

        if(initialPatternLength == 0) {
            System.out.println(1);
            return;
        }

        // Calculate the instruction length
        for(int patternLength = initialPatternLength; patternLength <= barcode.length(); patternLength++){
            boolean isPatternValid = true;
            char[] pattern = new char[patternLength];

            for(int i =0; i < barcode.length(); i++){
                char currentChar = barcode.charAt(i);

                if(currentChar == '?') continue;

                int patternIndex = i % patternLength;

                if(pattern[patternIndex] == '\u0000'){
                    pattern[patternIndex] = currentChar;
                } else if(pattern[patternIndex] != currentChar){
                    isPatternValid = false;
                    break;
                }
            }

            if(isPatternValid){
                System.out.println(patternLength);
                break;
            }
        }



    }
}
