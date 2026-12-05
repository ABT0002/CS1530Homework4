package edu.pitt.se;

public class PhysicianNotesStrategy implements DataProcessingStrategy {
    
    public String process(String text){
        String result = text;

        result = result.replace(" uhm", "");
        result = result.replace(" basically", "");

        //For abbreviations
        result = result.replace("pt", "patient");
        result = result.replace("bp", "blood pressure");
        
        return "[NOTES] " + result;
    }

}
