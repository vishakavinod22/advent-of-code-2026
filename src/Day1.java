import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Day1 {
    public static void main(String[] args) throws IOException {
        //int[] ids = new int[]{1, 2, 3, 5, 5, 5, 5, 5, 4, 4, 4, 4, 3, 3};
        // Read the input file
        List<String> inputItems = Files.readAllLines(Path.of("inputs/Day1_Inputs.txt"));
        List<Integer> ids = new ArrayList<>();
        for(String item : inputItems){
            ids.add(Integer.parseInt(item));
        }


        //Create the frequency Map
        Map<Integer, Integer> freqMap = new HashMap<>();
        for(int id: ids){
            freqMap.put(id, freqMap.getOrDefault(id, 0) + 1);
        }

        // The min heap
        PriorityQueue<Map.Entry<Integer, Integer>> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a.getValue(), b.getValue()));
        for(Map.Entry<Integer, Integer> map : freqMap.entrySet()) {
            minHeap.add(map);

            if(minHeap.size() > 3) minHeap.poll();
        }

        // Multiply
        long result = 1;
        for(Map.Entry<Integer, Integer> map : minHeap){
            result *= map.getKey();
        }

        System.out.println(result);


        // PART 2
        // The max heap
        PriorityQueue<Map.Entry<Integer, Integer>> maxHeap = new PriorityQueue<>(Collections.reverseOrder((a , b) -> Integer.compare(a.getValue(), b.getValue())));
        for(Map.Entry<Integer, Integer> map : freqMap.entrySet()){
            maxHeap.add(map);

            if(maxHeap.size() > 3) maxHeap.poll();
        }

        // Multiply
        long newResult = 1;
        for(Map.Entry<Integer, Integer> map : maxHeap){
            newResult *= map.getKey();
        }

        System.out.println(newResult);
    }
}