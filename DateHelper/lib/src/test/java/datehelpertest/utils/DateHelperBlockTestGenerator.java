package datehelpertest.utils;

import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.*;

public class DateHelperBlockTestGenerator {

    // All Combinations, Each Choice, Base Choice, Pair-Wise, Triple-Wise
    public enum combinationTypes {ACoC, ECC, BCC, PW, TW}

    private LinkedHashMap<Character, List<Block>> blockList;
    private ArrayList<ArrayList<Block>> testFrameSet;
    public DateHelperBlockTestGenerator(){
        blockList = new LinkedHashMap<>();
        testFrameSet = new ArrayList<>();
    }

    public void generate(String input, String output) {
        // Default combinationType is BCC, combinatorial will provide additional input
        combinationTypes type = combinationTypes.BCC;

        // Read block input file
        try {
            BufferedReader reader = new BufferedReader(new FileReader(input));
            // Line structure should be: Block Id, Properties, Constraints
            String line = reader.readLine();

            // Check for combinatorial
            // TODO: decide csv format for combinatorial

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
                // Constraints if applicable
                if (!temp[2].isEmpty()) {
                    Collections.addAll(constraints, temp[2].replace(" ","").split("[\\[if\\]]+"));
                    constraints.removeIf(String::isEmpty);
                }
                // Create and store block
                //System.out.println(id);
                //System.out.println(properties);
                //System.out.println(constraints);
                blockList.get(id.charAt(0)).add(new Block(id, properties, constraints));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Read each block and generate test frames based on constraints
        // Test frames specifically for category partitioning will only follow the 'happy path'
        switch (type) {
            case BCC -> combineBCC();
            case ACoC -> combineACoC('A', new ArrayList<>());
            case ECC -> combineECC();
            case PW -> combinePW();
        }

        // Base on the possible test frames, generate test cases.
        for (ArrayList<Block> testCaseList : testFrameSet){
            //TODO: add test case generation for valid test frame
            StringBuilder casePrint = new StringBuilder();
            for (Block b: testCaseList){
                for (DHProperties properties : b.getProperties()) {
                    //TODO: add test case generation for valid test frame

                    //TODO: write to csv
                }
            }
        }
    }


    //------------------------------ Test Frame Combination Type ----------------------------------------
    // TODO: Fix constraint handling for non BCC combinations

    // recursively get all possible combinations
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
        for (List<Block> listI: blockList.values()) {
            for (Map.Entry<Character, List<Block>> entrySetJ: blockList.entrySet()){
                if (entrySetJ.getKey() <= curr){
                    continue;
                }
                for (Block block1: listI) {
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
        for (List<Block> list : blockList.values()) {
            for (Block block : list) {
                if (block.getProperties().contains(DHProperties.BASE)) {
                    basePath.add(block);
                }
            }
        }
        testFrameSet.add(basePath);

        // Change a single block from base path and add it to the set.
        for (List<Block> list : blockList.values()) {
            for (Block b1 : list) {
                for (Block b2 : basePath) {
                    // Check for single constraint
                    if (b1.isConstraint(DHProperties.SINGLE)){
                        ArrayList<Block> testFrame = new ArrayList<>();
                        testFrame.add(b2);
                        if (!testFrameSet.contains(testFrame)) {
                            testFrameSet.add(testFrame);
                        }
                    }

                    else if (b1.getId().charAt(0) == b2.getId().charAt(0)) {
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
