package datehelpertest.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class DateHelperCombinatorialTestGenerator {

    // All Combinations, Each Choice, Pair-wise, Base Choice
    private enum combinationTypes {ACoC, ECC, PW, BCC}

    public void generate() {
        // Read block input file
        ArrayList<String> blockString = new ArrayList<String>();
        try {
            BufferedReader reader = new BufferedReader(new FileReader("addinput.txt")); //TODO: add file path to input
            // Line structure should be: Block Id, Property
            String line;
            while((line = reader.readLine()) != null) {
                blockString.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Generate test cases based on constraints given in input file and write them to a new file

        for (String block: blockString){
            // Read each block and generate test cases based on constraints

        }
    }
}

