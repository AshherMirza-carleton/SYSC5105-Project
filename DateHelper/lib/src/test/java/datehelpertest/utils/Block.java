package datehelpertest.utils;

import datehelper.DateHelper;

import java.util.ArrayList;

public class Block {
    private String id;
    private ArrayList<DHProperties> properties;
    private ArrayList<DHProperties> constraints;

    public Block(String id, ArrayList<String> properties, ArrayList<String> constraints) {
        this.id = id;
        this.properties = new ArrayList<>();
        this.constraints = new ArrayList<>();
        for ( String p: properties) {
            this.properties.add(DHProperties.valueOf(p.trim().toUpperCase()));
        }
        for ( String c: constraints) {
            this.constraints.add(DHProperties.valueOf(c.trim().toUpperCase()));
        }
    }

    public boolean isConstraint(DHProperties c){
        return constraints.contains(c);
    }

    public ArrayList<DHProperties> getProperties() {
        return properties;
    }

    public ArrayList<DHProperties> getConstraints() {
        return constraints;
    }

    public String getId() {
        return id;
    }

    public String generateValues() {
        return  "";
    }
}
