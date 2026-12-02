package datehelpertest.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class DateHelperCombinatorialTestGenerator {

    // All Combinations, Each Choice, Pair-wise, Base Choice
    public enum combinationTypes {ACoC, ECC, PW, BCC}

    private LinkedHashMap<Character, List<Block>> blockList;
    private ArrayList<ArrayList<Block>> testFrameSet;

    public DateHelperCombinatorialTestGenerator() {
        blockList = new LinkedHashMap<>();
        testFrameSet = new ArrayList<>();
    }

    public void generate(String input, combinationTypes type) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(input));
            // Line structure should be: Block Id, Properties, Constraints
            String line = reader.readLine();


            while ((line = reader.readLine()) != null) {
                String[] temp = line.split(",", -1); // added -1 delimiter to account for empty constraints.
                String id = "";
                ArrayList<String> properties = new ArrayList<>();
                ArrayList<String> constraints = new ArrayList<>();

                // Block ID
                id = temp[0];
                if(!blockList.containsKey(temp[0].charAt(0))){
                    blockList.put(temp[0].charAt(0), new ArrayList<Block>());
                }
                // Properties
                Collections.addAll(properties, temp[1].replace(" ","").split("[\\[\\]]+"));
                properties.removeIf(String::isEmpty);

                blockList.get(id.charAt(0)).add(new Block(id, properties, constraints));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Combine the various test frames generated based on the what typ of combination was inputted
        // TODO: Add combination functionality.
        switch (type) {
            case ACoC -> combineACoC('A', new ArrayList<>());
            case ECC -> combineECC();
            case PW -> combinePW();
            case BCC -> combineBCC();
        }

        // Base on the possible test frames, generate test cases.
        //TODO: add method to generate the test case and write to new file.

        // Loop through and generate actual values.

        // Write to CSV
    }

    // recursively get all possible combinations
    // I have no idea how else to do this.
    private void combineACoC(char key, ArrayList<Block> testFrame){
        // Base case
        if (key == blockList.size()) {
            testFrameSet.add(new ArrayList<>(testFrame));
            return;
        }

        // Get block list from characteristic
        List<Block> list = blockList.get(key);
        for ( Block block : list) {
            testFrame.add(block);
            combineACoC(key++, testFrame);
            testFrame.removeLast(); // remove last block so we can try a different combo
        }
    }

    private void combineECC(){
        // Form initial frame with only the first block of each characteristic
        ArrayList<Block> initialFrame = new ArrayList<>();
        for (List<Block> characteristicList : blockList.values()) {
            initialFrame.add(characteristicList.getFirst());
        }

        // Add to test frame set
        testFrameSet.add(initialFrame);

        int curr = 'A';
        int i = 0;
        int maxListSize = 0;

        // find longest list size
        for (List<Block> characteristicList : blockList.values()){
            if (maxListSize < characteristicList.size()){
                maxListSize = characteristicList.size();
            }
        }

        ArrayList<Block> testFrame = new ArrayList<>(initialFrame);
        for (int j = 0; j < maxListSize; j++) {
            for (List<Block> characteristicList : blockList.values()) {
                if (characteristicList.size() >= j) {
                    testFrame.set(i,characteristicList.get(j));

                    if (!testFrameSet.contains(testFrame)){
                        testFrameSet.add(testFrame);
                    }
                }
                i++;
            }
            i = 0;
        }
    }

    private void combinePW(){
        // With one characteristic, include each of its choices.
        if (blockList.size() == 1) {
            return;
        }

        char curr = 'A';
        for (List<Block> characteristicListI: blockList.values()) {
            for (Map.Entry<Character, List<Block>> entrySetJ: blockList.entrySet()){
                if (entrySetJ.getKey() <= curr){
                    continue;
                }
                for (Block block1: characteristicListI) {
                    for (Block block2 : entrySetJ.getValue()) {
                        ArrayList<Block> testFrame = new ArrayList<>();
                        testFrame.add(block1);
                        testFrame.add(block2);
                        if (!testFrameSet.contains(testFrame)){
                            testFrameSet.add(testFrame);
                        }
                    }
                }
            }
            curr++;
        }

    }

    private void combineBCC(){
        ArrayList<Block> basePath = new ArrayList<>();
        // Form base path
        for (List<Block> characteristicList : blockList.values()) {
            for (Block block : characteristicList) {
                if (block.getProperties().contains(DHProperties.BASE)) {
                    basePath.add(block);
                }
            }
        }
        testFrameSet.add(basePath);

        // Change a single block from base path and add it to the set.
        for (List<Block> characteristicList : blockList.values()) {
            for (Block b1 : characteristicList) {
                for (Block b2 : basePath) {
                    if (b1.getId().charAt(0) == b2.getId().charAt(0)) {
                        // Reset base path
                        ArrayList<Block> testFrame = new ArrayList<>(List.copyOf(basePath));
                        // Replace base block with new block
                        testFrame.set(testFrame.indexOf(b2), b1);
                        if (!testFrameSet.contains(testFrame)) {
                            testFrameSet.add(testFrame);
                        }
                    }
                }
            }
        }
    }
}

