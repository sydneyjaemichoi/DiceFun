public class Die {

    private int numSides;
    private int value;
    /**
    *Constructs a standard 6-sided die 
    */
    Die(){
        numSides = 6;
        value = 1;
    }

    /**
    *generates a random integer between 1 and the number of sides on the die
    */
    public void roll(){
        value = (int) (Math.random()*numSides)+1;
    }

    /**
    *returns the face-up value of the die
    *@returns the rolled value
    */
    public int getValue(){
        return value;
    }

    /**
    *Returns a string of the die's current face up value
    *@return the current value as a string
    */
    @Override
    public String toString(){
        return ""+ value;
    }
}