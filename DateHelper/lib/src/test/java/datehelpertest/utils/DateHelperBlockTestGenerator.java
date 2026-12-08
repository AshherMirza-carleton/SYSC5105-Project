package datehelpertest.utils;

import datehelper.DateHelper;
import org.apache.commons.math3.FieldElement;

import java.io.*;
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
                    blockList.get(id.charAt(0)).add(new Block(id, properties, constraints, DateHelper.DateFormats.S_DDMMyyHHMMA));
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
        // Ensure blockList is not empty
        if (blockList.isEmpty()){
            return;
        }

        // With one characteristic, include each of its choices.
        if (blockList.size() == 1) {
            return;
        }

        // Create a 'base' frame
        // This is not reliant on the [BASE] enum
        ArrayList<Block> baseFrame = new ArrayList<>();
        for (Character c: blockList.keySet()) {
            // temp block solely to check if there are other non-error blocks
            Block tempBlock = null;
            for (Block b: blockList.get(c)) {
                if (!b.isConstraint(DHProperties.ERROR)) {
                    tempBlock = b;
                    break;
                }
            }
            // check if only error blocks
            if (tempBlock == null) {
                return;
            }
            baseFrame.add(tempBlock);
        }

        // Single list
        ArrayList<Block> singleList = new ArrayList<>();
        // Create list reference of the entryset for ease of use.
        List<Map.Entry<Character, List<Block>>> entryList = new ArrayList<>(blockList.entrySet());
        // For every pair of categories, try every pair of their choices.
        for (int i = 0; i < entryList.size(); i++) {
            for (int j = i + 1; j < entryList.size(); j++) {
                for (Block b1 : entryList.get(i).getValue()) {
                    for (Block b2 : entryList.get(j).getValue()) {
                        ArrayList<Block> frame = new ArrayList<>(baseFrame);
                        frame.set(i, b1);
                        frame.set(j, b2);

                        // Constraint checks
                        boolean isErrorFrame = false;
                        boolean isUsedSingle = false;
                        List<Block> DFPairCheck = new ArrayList<>();

                        for (Block block : frame) {
                            if (block.isConstraint(DHProperties.ERROR)) {
                                isErrorFrame = true;
                            }
                            if (singleList.contains(block)){
                                isUsedSingle = true;
                            }
                            if (block.isConstraint(DHProperties.DATE_FORMAT_PAIR)) {
                                DFPairCheck.add(block);
                            }
                        }

                        // DATE_FORMAT_PAIR check
                        if (!DFPairCheck.isEmpty()
                                && (DFPairCheck.size() != 2
                                || !dateFormatPairCheck(
                                DFPairCheck.get(0),
                                DFPairCheck.get(1)))) {
                            isErrorFrame = true;
                        }

                        // If single skip, otherwise continue as normal
                        if (isUsedSingle) {
                            continue;
                        }

                        if (isErrorFrame) {
                            if (!testErrorFrameSet.contains(frame)) {
                                testErrorFrameSet.add(frame);
                            }
                        } else {
                            if (!testFrameSet.contains(frame)) {
                                testFrameSet.add(frame);
                            }
                        }

                        // simple loop through to find single constraint.
                        for (Block block : frame) {
                            if (block.isConstraint(DHProperties.SINGLE)
                                    && !singleList.contains(block)) {
                                singleList.add(block);
                            }
                        }
                    }
                }
            }
        }

    }

    private void combineTW(){
        // With one characteristic, include each of its choices.
        if (blockList.size() == 1) {
            return;
        }

        // Create a 'base' frame
        // This is not reliant on the [BASE] enum
        ArrayList<Block> baseFrame = new ArrayList<>();
        for (Character c: blockList.keySet()) {
            // temp block solely to check if there are other non-error blocks
            Block tempBlock = null;
            for (Block b: blockList.get(c)) {
                if (!b.isConstraint(DHProperties.ERROR)) {
                    tempBlock = b;
                    break;
                }
            }
            // check if only error blocks
            if (tempBlock == null) {
                return;
            }
            baseFrame.add(tempBlock);
        }

        // Single list
        ArrayList<Block> singleList = new ArrayList<>();
        // Create list reference of the entryset for ease of use.
        List<Map.Entry<Character, List<Block>>> entryList = new ArrayList<>(blockList.entrySet());
        // For every pair of categories, try every pair of their choices.
        for (int i = 0; i < entryList.size(); i++) {
            for (int j = i + 1; j < entryList.size(); j++) {
                for (int k = j + 1; k < entryList.size(); k++) {
                    for (Block b1 : entryList.get(i).getValue()) {
                        for (Block b2 : entryList.get(j).getValue()) {
                            for (Block b3: entryList.get(k).getValue()) {
                                ArrayList<Block> frame = new ArrayList<>(baseFrame);
                                frame.set(i, b1);
                                frame.set(j, b2);
                                frame.set(k, b3);

                                // Constraint Checks
                                List<Block> DFPairCheck = new ArrayList<>();
                                boolean isErrorFrame = false;
                                boolean isUsedSingle = false;


                                for (Block block : frame) {
                                    if (block.isConstraint(DHProperties.ERROR)) {
                                        isErrorFrame = true;
                                    }
                                    if (singleList.contains(block)) {
                                        isUsedSingle = true;
                                    }
                                    if (block.isConstraint(DHProperties.DATE_FORMAT_PAIR)) {
                                        DFPairCheck.add(block);
                                    }
                                }

                                // DATE_FORMAT_PAIR check
                                if (!DFPairCheck.isEmpty()
                                        && (DFPairCheck.size() != 2
                                        || !dateFormatPairCheck(
                                        DFPairCheck.get(0),
                                        DFPairCheck.get(1)))) {
                                    isErrorFrame = true;
                                }

                                if (isUsedSingle) {
                                    continue;
                                }

                                if (isErrorFrame) {
                                    if (!testErrorFrameSet.contains(frame)) {
                                        testErrorFrameSet.add(frame);
                                    }
                                } else {
                                    if (!testFrameSet.contains(frame)) {
                                        testFrameSet.add(frame);
                                    }
                                }

                                // simple loop through to find single constraint.
                                for (Block block : frame) {
                                    if (block.isConstraint(DHProperties.SINGLE)
                                            && !singleList.contains(block)) {
                                        singleList.add(block);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

    }

    private void combineBCC(){
        ArrayList<Block> basePath = new ArrayList<>();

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

                        if (!testFrameSet.contains(testFrame) &&
                                !singleList.contains(b1) &&
                                !b1.isConstraint(DHProperties.ERROR)) {
                            testFrameSet.add(testFrame);
                        } else if (!testErrorFrameSet.contains(testFrame) &&
                                !singleList.contains(b1) &&
                                b1.isConstraint(DHProperties.ERROR)) {
                            testErrorFrameSet.add(testFrame);
                        }

                        // Check if DATE_FORMAT_PAIR exists
                        // If the pair is not correct then add it to the error set.
                        if (b1.isConstraint(DHProperties.DATE_FORMAT_PAIR)) {
                            for (Block other : testFrame) {
                                if (other != b1 && !dateFormatPairCheck(b1, other)) {
                                    testFrameSet.remove(testFrame);
                                    if (!testErrorFrameSet.contains(testFrame)) {
                                        testErrorFrameSet.add(new ArrayList<>(testFrame));
                                    }
                                    break;
                                }
                            }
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
                || !main.isConstraint(DHProperties.DATE_FORMAT_PAIR)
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

        // Check similiar date formats since the parsing in DateHelper isn't strict.
        // AI was used here to help write out the tedious copy-paste of similiar patterns of the enums.
        // The cases made by the AI were reviewed thoroughly by the group to catch mistakes.
        switch (mainFormat) {
            case "D_YYMMDD", "D_YYYYMMDD" -> {
                return pairFormat.equals("D_YYMMDD")
                        || pairFormat.equals("D_YYYYMMDD");
            }
            case "D_YYMMDD_N", "D_YYYYMMDD_N" -> {
                return pairFormat.equals("D_YYMMDD_N")
                        || pairFormat.equals("D_YYYYMMDD_N");
            }
            case "D_DDMMYY", "D_DDMMYYYY" -> {
                return pairFormat.equals("D_DDMMYY")
                        || pairFormat.equals("D_DDMMYYYY");
            }
            case "D_DDMMYY_N", "D_DDMMYYYY_N" -> {
                return pairFormat.equals("D_DDMMYY_N")
                        || pairFormat.equals("D_DDMMYYYY_N");
            }
            case "D_YYMMDDHHMMA_N", "D_YYYYMMDDHHMMA_N" -> {
                return pairFormat.equals("D_YYMMDDHHMMA_N")
                        || pairFormat.equals("D_YYYYMMDDHHMMA_N");
            }
            case "D_DDMMYYHHMMA_N", "D_DDMMYYYYHHMMA_N" -> {
                return pairFormat.equals("D_DDMMYYHHMMA_N")
                        || pairFormat.equals("D_DDMMYYYYHHMMA_N");
            }
            case "D_YYMMDDHHMMSSA_N", "D_YYYYMMDDHHMMSSA_N" -> {
                return pairFormat.equals("D_YYMMDDHHMMSSA_N")
                        || pairFormat.equals("D_YYYYMMDDHHMMSSA_N");
            }
            case "D_DDMMYYHHMMSSA_N", "D_DDMMYYYYHHMMSSA_N" -> {
                return pairFormat.equals("D_DDMMYYHHMMSSA_N")
                        || pairFormat.equals("D_DDMMYYYYHHMMSSA_N");
            }
            case "S_YYMMDD", "S_YYYYMMDD" -> {
                return pairFormat.equals("S_YYMMDD")
                        || pairFormat.equals("S_YYYYMMDD");
            }
            case "S_DDMMYY", "S_DDMMYYYY" -> {
                return pairFormat.equals("S_DDMMYY")
                        || pairFormat.equals("S_DDMMYYYY");
            }
            case "S_YYMMDDHHMMA", "S_YYYYMMDDHHMMA" -> {
                return pairFormat.equals("S_YYMMDDHHMMA")
                        || pairFormat.equals("S_YYYYMMDDHHMMA");
            }
            case "S_DDMMYYHHMMA", "S_DDMMYYYYHHMMA" -> {
                return pairFormat.equals("S_DDMMYYHHMMA")
                        || pairFormat.equals("S_DDMMYYYYHHMMA");
            }
            case "S_YYMMDDHHMMA_N", "S_YYYYMMDDHHMMA_N" -> {
                return pairFormat.equals("S_YYMMDDHHMMA_N")
                        || pairFormat.equals("S_YYYYMMDDHHMMA_N");
            }
            case "S_DDMMYYHHMMA_N", "S_DDMMYYYYHHMMA_N" -> {
                return pairFormat.equals("S_DDMMYYHHMMA_N")
                        || pairFormat.equals("S_DDMMYYYYHHMMA_N");
            }
            case "S_YYMMDDHHMMSSA", "S_YYYYMMDDHHMMSSA" -> {
                return pairFormat.equals("S_YYMMDDHHMMSSA")
                        || pairFormat.equals("S_YYYYMMDDHHMMSSA");
            }
            case "S_DDMMYYHHMMSSA", "S_DDMMYYYYHHMMSSA" -> {
                return pairFormat.equals("S_DDMMYYHHMMSSA")
                        || pairFormat.equals("S_DDMMYYYYHHMMSSA");
            }
            case "S_YYMMDDHHMMSSA_N", "S_YYYYMMDDHHMMSSA_N" -> {
                return pairFormat.equals("S_YYMMDDHHMMSSA_N")
                        || pairFormat.equals("S_YYYYMMDDHHMMSSA_N");
            }
            case "S_DDMMYYHHMMSSA_N", "S_DDMMYYYYHHMMSSA_N" -> {
                return pairFormat.equals("S_DDMMYYHHMMSSA_N")
                        || pairFormat.equals("S_DDMMYYYYHHMMSSA_N");
            }
            default -> {
                return false;
            }
        }
    }
}
