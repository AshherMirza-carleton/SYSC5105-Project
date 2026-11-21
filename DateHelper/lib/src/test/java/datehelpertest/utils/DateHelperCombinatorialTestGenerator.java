package datehelpertest.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class DateHelperCombinatorialTestGenerator extends DateHelperTestGenerator{

    // All Combinations, Each Choice, Pair-wise, Base Choice
    private enum combinationTypes {ACoC, ECC, PW, BCC}

    public void generate() {
        // Read block input file
        ArrayList<String> blockString = new ArrayList<String>();
        // Default pair-wise
        combinationTypes type = combinationTypes.PW;
        try {
            //TODO: add file path to input
            BufferedReader reader = new BufferedReader(new FileReader("addinput.txt")); //TODO: add file path to input
            // Line structure should be: Block Id, Boundary, Characteristics, Constraints
            String line;

            while((line = reader.readLine()) != null) {
                blockString.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Create test frames for each block.
        for (String block: blockString){
            // Read each block and generate test cases based on constraints

        }

        // Combine the various test frames generated based on the what typ of combination was inputted
        // TODO: Add combination functionality.
        switch (type) {
            case ACoC -> combineACoC();
            case ECC -> combineECC();
            case PW -> combinePW();
            case BCC -> combineBCC();
        }
    }

    private void combineACoC(){

    }

    private void combineECC(){

    }

    private void combinePW(){

    }

    private void combineBCC(){

    }
}

