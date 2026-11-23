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
        ArrayList<Block> initialPath = new ArrayList<>();
        // Form base path
        char curr = 'A';
        for (Block block : blockList) {
            if (block.getId().charAt(0) == curr) {
                initialPath.add(block);
                curr++;
            }
        }
        testFrameSet.add(initialPath);

        // Change a single block from base path and add it to the set.
        ArrayList<Block> testFrame = new ArrayList<>(List.copyOf(initialPath));
        for (Block b1 : blockList) {
            curr = b1.getId().charAt(0);
            for (Block b2 : initialPath) {
                if ((b1.getId().charAt(0) == b2.getId().charAt(0))
                && (Integer.parseInt(String.valueOf(b1.getId().charAt(1)))
                        > Integer.parseInt(String.valueOf(b2.getId().charAt(1))))) {
                    // Replace initial block with new block
                    testFrame.set(testFrame.indexOf(b2), b1);
                    if (!testFrameSet.contains(testFrame)) {
                        testFrameSet.add(testFrame);
                    }
                }
            }
        }
    }

    private void combinePW(){

    }

    private void combineBCC(){
        ArrayList<Block> basePath = new ArrayList<>();
        // Form base path
        for (Block block : blockList) {
            if (block.getProperties().contains(DHProperties.BASE)) {
                basePath.add(block);
            }
        }
        testFrameSet.add(basePath);

        // Change a single block from base path and add it to the set.
        for (Block b1 : blockList) {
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

