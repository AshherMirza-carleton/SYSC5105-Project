package datehelpertest.utils;

import datehelper.DateHelper;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class DateHelperBlockTestGenerator {

    // All Combinations, Each Choice, Base Choice, Pair-Wise, Triple-Wise
    public enum combinationTypes {ACoC, ECC, BCC, PW, TW}

    private LinkedHashMap<Character, List<Block>> blockList;
    private ArrayList<ArrayList<Block>> testFrameSet;
    private ArrayList<ArrayList<Block>> testErrorFrameSet;
    public DateHelperBlockTestGenerator(){
        this.blockList = new LinkedHashMap<>();
        this.testFrameSet = new ArrayList<>();
        this.testErrorFrameSet = new ArrayList<>();
    }

    public void reset(){
        this.blockList = new LinkedHashMap<>();
        this.testFrameSet = new ArrayList<>();
        this.testErrorFrameSet = new ArrayList<>();
    }

    public void generate(String input, String output, combinationTypes combo) {
        // Default combinationType is BCC, combinatorial will provide additional input
        combinationTypes type = combo;

        // Fix path issues, AI was used here to help resolve path issues.
        Path resources = Path.of("src", "test", "resources").toAbsolutePath();
        Path inputPath = resources.resolve("test-inputs").resolve(input);
        Path outputPath = resources.resolve("test-outputs").resolve(output);

        // Read block input file
        try {
            BufferedReader reader = new BufferedReader(new FileReader(inputPath.toFile()));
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
                // Constraints if applicable
                if (!temp[2].isEmpty()) {
                    Collections.addAll(constraints, temp[2].replace(" ", "").split("[\\[\\]]+"));
                    constraints.removeIf(String::isEmpty);
                }
                //System.out.println(id);
                //System.out.println(properties);
                //System.out.println(constraints);
                if (properties.contains("ALL_DATE_FORMATS") || properties.contains("ALL_VALID_DATE")) {
                    // Loop to add all DateFormat enums to test
                    // This is mainly to avoid needing to re-represent DateFormats in DHProperties.
                    for (int i = 0; i < DateHelper.DateFormats.values().length; i++) {
                        DateHelper.DateFormats format = DateHelper.DateFormats.values()[i];
                        blockList.get(id.charAt(0)).add(new Block(id, properties, constraints, format));
                    }
                } else {
                    blockList.get(id.charAt(0)).add(new Block(id, properties, constraints, null));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println(this.blockList.entrySet());

        // Read each block and generate test frames based on constraints
        // Test frames specifically for category partitioning will only follow the 'happy path'
        switch (type) {
            case BCC -> combineBCC();
            case ACoC -> combineACoC('A', new ArrayList<>());
            case ECC -> combineECC();
            case PW -> combinePW();
            case TW -> combineTW();
        }

        // Generate VALID test set
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(outputPath.toString().replaceFirst("\\.txt$", "_ValidSet.txt")))) {
            // Header for the csv file to list all the inputs, i.e A,B,C
            StringJoiner header = new StringJoiner(",");
            for (Character key : blockList.keySet()) {
                header.add(key.toString());
            }
            writer.write(header.toString());
            writer.newLine();

            // Generating and writing values based on blocks.
            for (ArrayList<Block> testCaseList : testFrameSet) {
                StringJoiner row = new StringJoiner(",");

                for (Block block : testCaseList) {
                    String val = block.generateValues();

                    if (val.contains(",")) {
                        val = "\"" + val.replace("\"", "\"\"") + "\"";
                    }

                    row.add(val);
                }

                writer.write(row.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Failed to write to output CSV.");
            e.printStackTrace();
        }

        if (!testErrorFrameSet.isEmpty()){
            // Generate ERROR test set
            try (BufferedWriter writer = new BufferedWriter(
                    new FileWriter(outputPath.toString().replaceFirst("\\.txt$", "_ErrorSet.txt")))) {
                // Header for the csv file to list all the inputs, i.e A,B,C
                StringJoiner header = new StringJoiner(",");
                for (Character key : blockList.keySet()) {
                    header.add(key.toString());
                }
                writer.write(header.toString());
                writer.newLine();

                // Generating and writing values based on blocks.
                for (ArrayList<Block> testCaseList : testErrorFrameSet) {
                    StringJoiner row = new StringJoiner(",");

                    for (Block block : testCaseList) {
                        String val = block.generateValues();

                        if (val.contains(",")) {
                            val = "\"" + val.replace("\"", "\"\"") + "\"";
                        }

                        row.add(val);
                    }

                    writer.write(row.toString());
                    writer.newLine();
                }
            } catch (IOException e) {
                System.out.println("Failed to write to output CSV.");
                e.printStackTrace();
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
        // Form initial frame with only the first block of each param
        ArrayList<Block> initialFrame = new ArrayList<>();
        for (List<Block> paramList : blockList.values()) {
            initialFrame.add(paramList.getFirst());
        }
        // Add to test frame set
        testFrameSet.add(initialFrame);


        // find longest list size
        int maxListSize = 0;
        for (List<Block> list : blockList.values()){
            if (maxListSize < list.size()){
                maxListSize = list.size();
            }
        }

        // loop through, adding new blocks for each param until it's not possible.
        // if the max number of blocks for a param is less than max list, then it moves to the next param.
        ArrayList<Block> testFrame = new ArrayList<>(initialFrame);
        ArrayList<Block> singleList = new ArrayList<>();
        int i = 0;
        for (int j = 0; j < maxListSize; j++) {
            for (List<Block> valuesList : blockList.values()) {
                if (valuesList.size() >= j) {
                    testFrame.set(i,valuesList.get(j));

                    if (!testFrameSet.contains(testFrame)
                            && !singleList.contains(valuesList.get(i))) {
                        testFrameSet.add(testFrame);
                    }
                    // Check for single constraint and add it to the list
                    // Prevents multiple test frames with single constraint
                    // **May not need this check, doublecheck later.
                    if (valuesList.get(i).isConstraint(DHProperties.SINGLE)){
                        singleList.add(valuesList.get(i));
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
        ArrayList<Block> singleList = new ArrayList<>();
        for (List<Block> listI: blockList.values()) {
            for (Map.Entry<Character, List<Block>> entrySetJ: blockList.entrySet()){
                if (entrySetJ.getKey() <= curr){
                    continue;
                }
                for (Block b1: listI) {
                    for (Block b2 : entrySetJ.getValue()) {
                        ArrayList<Block> testFrame = new ArrayList<>();
                        testFrame.add(b1);
                        testFrame.add(b2);
                        if (!testFrameSet.contains(testFrame)
                                && !singleList.contains(b1) && !singleList.contains(b2)){
                            testFrameSet.add(testFrame);
                        }
                        // Check for single constraint and add it to the list
                        // Prevents multiple test frames with single constraint
                        if (b1.isConstraint(DHProperties.SINGLE)){
                            singleList.add(b1);
                        }
                        if (b2.isConstraint(DHProperties.SINGLE)){
                            singleList.add(b2);
                        }
                    }
                }
            }
            curr++;
        }

    }

    private void combineTW(){
        // With one characteristic, include each of its choices.
        if (blockList.size() == 1) {
            return;
        }

        char curr = 'A';
        ArrayList<Block> singleList = new ArrayList<>();
        for (List<Block> listI: blockList.values()) {
            for (Map.Entry<Character, List<Block>> entrySetJ: blockList.entrySet()){
                if (entrySetJ.getKey() <= curr){
                    continue;
                }
                for (Map.Entry<Character, List<Block>> entrySetK: blockList.entrySet()){
                    if (entrySetK.getKey() <= curr || entrySetK.getKey() == entrySetJ.getKey()){
                        continue;
                    }
                    for (Block b1: listI) {
                        for (Block b2 : entrySetJ.getValue()) {
                            for (Block b3 : entrySetK.getValue()) {
                                ArrayList<Block> testFrame = new ArrayList<>();
                                testFrame.add(b1);
                                testFrame.add(b2);
                                testFrame.add(b3);
                                if (!testFrameSet.contains(testFrame)
                                        && !singleList.contains(b1)
                                        && !singleList.contains(b2)
                                        && !singleList.contains(b3)){
                                    testFrameSet.add(testFrame);
                                }
                                // Check for single constraint and add it to the list
                                // Prevents multiple test frames with single constraint
                                if (b1.isConstraint(DHProperties.SINGLE)){
                                    singleList.add(b1);
                                }
                                if (b2.isConstraint(DHProperties.SINGLE)){
                                    singleList.add(b2);
                                }
                                if (b3.isConstraint(DHProperties.SINGLE)){
                                    singleList.add(b3);
                                }
                            }
                        }
                    }
                }
            }
            curr++;
        }

    }

    private void combineBCC(){
        ArrayList<Block> basePath = new ArrayList<>();

        // Check if ALL_VALID_DATE and ALL_DATE_FORMATS pair exists


        // Form base path
        for (List<Block> list : blockList.values()) {
            for (Block block : list) {
                if (block.getProperties().contains(DHProperties.BASE)) {
                    basePath.add(block);
                    break; // one base block per
                }
            }
        }
        testFrameSet.add(basePath);

        // Single list
        ArrayList<Block> singleList = new ArrayList<>();
        // Change a single block from base path and add it to the set.
        for (List<Block> list : blockList.values()) {
            for (Block b1 : list) {
                for (Block b2 : basePath) {
                    if (b1.getId().charAt(0) == b2.getId().charAt(0)) {
                        // Reset base path
                        ArrayList<Block> testFrame = new ArrayList<>(List.copyOf(basePath));

                        // Replace base block with new block
                        testFrame.set(testFrame.indexOf(b2), b1);

                        // Check if DATE_FORMAT_PAIR exists
                        if (!dateFormatPairCheck(b1, b2) && b1.isConstraint(DHProperties.DATE_FORMAT_PAIR)) {
                            b1.addConstraint(DHProperties.ERROR);
                        }

                        if (!testFrameSet.contains(testFrame) &&
                                !singleList.contains(b1) &&
                                !b1.isConstraint(DHProperties.ERROR)) {
                            testFrameSet.add(testFrame);
                        } else if (!testErrorFrameSet.contains(testFrame) &&
                                !singleList.contains(b1) &&
                                b1.isConstraint(DHProperties.ERROR)) {
                            testErrorFrameSet.add(testFrame);
                        }

                        // Check for single constraint and add it to the list
                        // Prevents multiple test frames with single constraint
                        if (b1.isConstraint(DHProperties.SINGLE)){
                            singleList.add(b1);
                        }
                    }
                }
            }
        }
    }

    private boolean dateFormatPairCheck(Block main, Block pairWith){
        // Fake DATE_FORMAT_PAIR use.
        if (main == pairWith
                || !pairWith.isConstraint(DHProperties.DATE_FORMAT_PAIR)
                || main.getFormat() == null || pairWith.getFormat() == null) {
            return false;
        }

        // Check if another DATE_FORMAT_PAIR exists and if they have the same format.
        // If pair exists and is valid then exit loop, else add the test frame to error set.
        if (main.getFormat() == pairWith.getFormat()) {
            return true;
        }

        // Uppercase helps deal with the DDMMyy enums
        String mainFormat = main.getFormat().name().toUpperCase();
        String pairFormat = pairWith.getFormat().name().toUpperCase();

        // Check similiar slash dates
        if ((mainFormat.startsWith("S_YYMMDD") && pairFormat.startsWith("S_DDMMYY"))
                || (mainFormat.startsWith("S_YYYYMMDD") && pairFormat.startsWith("S_DDMMYYYY"))){
            return true;
        }
        if ((mainFormat.startsWith("S_DDMMYY") && pairFormat.startsWith("S_YYMMDD"))
                || (mainFormat.startsWith("S_DDMMYYYY") && pairFormat.startsWith("S_YYYYMMDD"))) {
            return true;
        }

        // Check similiar dash dates, YYYY-MM-DD can return a valid date from DD-MM-YYYY
        if ((mainFormat.startsWith("D_YYMMDD") && pairFormat.startsWith("D_DDMMYY"))
                || (mainFormat.startsWith("D_YYYYMMDD") && pairFormat.startsWith("D_DDMMYYYY"))){
            return true;
        }
        if ((mainFormat.startsWith("D_DDMMYY") && pairFormat.startsWith("D_YYMMDD"))
                || (mainFormat.startsWith("D_DDMMYYYY") && pairFormat.startsWith("D_YYYYMMDD"))) {
            return true;
        }

        return false;
    }
}
