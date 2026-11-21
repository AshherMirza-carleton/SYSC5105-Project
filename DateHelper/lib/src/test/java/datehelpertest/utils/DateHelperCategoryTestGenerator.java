package datehelpertest.utils;

import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class DateHelperCategoryTestGenerator extends DateHelperTestGenerator{

    public DateHelperCategoryTestGenerator(){}

    public void generate() {
        // Read block input file
        ArrayList<String> blockString = new ArrayList<String>();
        try {
            //TODO: add file path to input
            BufferedReader reader = new BufferedReader(new FileReader("addinput.txt"));
            // Line structure should be: Block Id, Boundary, Characteristics, Constraints
            String line;

            while((line = reader.readLine()) != null) {
                blockString.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Read each block and generate test frames based on constraints
        for(String block: blockString){

        }

        // Base on the possible test frames, generate test cases.
        //TODO: add method to generate the test case and write to new file.
    }
}
