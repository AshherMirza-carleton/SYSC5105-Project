package datehelpertest.utils;

import java.util.ArrayList;

public class Block {
    private String id;
    private ArrayList<String> properties;
    private ArrayList<String> constraints;

    public Block(String id, ArrayList<String> properties, ArrayList<String> constraints) {
        this.id = id;
        this.properties = properties;
        this.constraints = constraints;
    }

    public boolean isConstraint(String c){
        return constraints.contains(c);
    }

    public ArrayList<String> getProperties() {
        return properties;
    }

    public ArrayList<String> getConstraints() {
        return constraints;
    }
}
