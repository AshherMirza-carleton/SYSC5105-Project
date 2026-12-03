package datehelpertest.utils;

import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.*;

public class DateHelperCategoryTestGenerator {

    private ArrayList<Block> blockList;
    private ArrayList<ArrayList<Block>> testFrameSet;
    private ArrayList<ArrayList<Block>> errorTestFrameSet;

    public DateHelperCategoryTestGenerator(){
        blockList = new ArrayList<>();
        testFrameSet = new ArrayList<>();
        errorTestFrameSet = new ArrayList<>();
    }

    public void generate(String input) {
        // Read block input file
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
                blockList.add(new Block(id, properties, constraints));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Read each block and generate test frames based on constraints
        // Test frames specifically for category partitioning will only follow the 'happy path'
        ArrayList<Block> basePath = new ArrayList<>();
        // Form base path
        for (Block block : blockList) {
            if (block.getProperties().contains(DHProperties.BASE)) {
                basePath.add(block);
            }
        }
        testFrameSet.add(basePath);
        //System.out.println(basePath);

        // Change a single block from base path and add it to the set.
        for (Block b1 : blockList) {
            for (Block b2 : basePath) {
                // Check for single constraint
                if (b1.isConstraint(DHProperties.SINGLE)){
                    ArrayList<Block> testFrame = new ArrayList<>();
                    testFrame.add(b2);
                    if (!testFrameSet.contains(testFrame)) {
                        testFrameSet.add(testFrame);
                    }
                }
                // Everything else
                else if (b1.getId().charAt(0) == b2.getId().charAt(0)) {
                    // Reset base path
                    ArrayList<Block> testFrame = new ArrayList<>(List.copyOf(basePath));
                    // Replace base block with new block
                    testFrame.set(testFrame.indexOf(b2), b1);
                    // Check if non-error path?
                    if (!testFrameSet.contains(testFrame) && !b1.isConstraint(DHProperties.ERROR)) {
                        testFrameSet.add(testFrame);
                    }
                    else if (!testFrameSet.contains(errorTestFrameSet) && b1.isConstraint(DHProperties.ERROR)) {
                        errorTestFrameSet.add(testFrame);
                    }
                }
            }
        }

        // Base on the possible test frames, generate test cases.
        // Loop through and generate test cases from valid test frame.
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
        // Loop through and generate test cases from error test frame.
        for (ArrayList<Block> testCaseList : errorTestFrameSet){
            //TODO: add test case generation for valid test frame
            for (Block b: testCaseList){
                for (DHProperties properties : b.getProperties()) {
                    //TODO: add test case generation for valid test frame

                    //TODO: write to csv
                }
            }
        }
    }
}
