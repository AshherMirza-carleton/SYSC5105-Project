package datehelpertest.utils;

import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class DateHelperCategoryTestGenerator extends DateHelperTestGenerator{

    private enum properties{
        // Basic constraints and properties
        BASE,SINGLE,ERROR,
        // Long constraints and properties
        NON_ZERO,ZERO, POSITIVE,POSITIVE_EX,NEGATIVE,NEGATIVE_EX,
        // String constraints and properties
        NULL,NON_NUMERIC,NUMERIC,
        // Time constraints and properties
        TODAY_TIME,YESTERDAY_TIME,TOMORROW_TIME,
    }

    private ArrayList<Block> blockList;

    public DateHelperCategoryTestGenerator(){
        blockList = new ArrayList<>();
    }

    public void generate(String input) {
        // Read block input file
        try {
            //TODO: add file path to input
            BufferedReader reader = new BufferedReader(new FileReader(input));
            // Line structure should be: Block Id, Properties, Constraints
            String line;
            String id = "";
            ArrayList<String> properties = new ArrayList<>();
            ArrayList<String> constraints = new ArrayList<>();

            while((line = reader.readLine()) != null) {
                blockList.add(new Block(id,properties,constraints));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Read each block and generate test frames based on constraints
        for(Block block: blockList){
            // Holds test frames

            for (int i = 0; i < blockList.size(); i++) {
                // Check block ID that they are not part of the same characteristic

                // Form potential test frame
            }
        }

        // Base on the possible test frames, generate test cases.
        //TODO: add method to generate the test case and write to new file.

        // Loop through and check validity
        // Loop through and generate actual values.

        // Write to CSV
    }
}
