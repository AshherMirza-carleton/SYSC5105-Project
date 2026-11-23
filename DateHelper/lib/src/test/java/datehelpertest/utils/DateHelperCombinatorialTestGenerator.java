package datehelpertest.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DateHelperCombinatorialTestGenerator {

    // All Combinations, Each Choice, Pair-wise, Base Choice
    public enum combinationTypes {ACoC, ECC, PW, BCC}

    private ArrayList<Block> blockList;
    private ArrayList<ArrayList<Block>> testFrameSet;

    public DateHelperCombinatorialTestGenerator() {
        blockList = new ArrayList<>();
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
                // Properties
                Collections.addAll(properties, temp[1].replace(" ","").split("[\\[\\]]+"));
                properties.removeIf(String::isEmpty);

                blockList.add(new Block(id, properties, constraints));
            }
        } catch (IOException e) {
            e.printStackTrace();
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

