public class Tile{
    private int value;
    private boolean isSelected;
    private boolean locked;

    /**
    *constructor that creates the new tiles with specific numeric values
    *@param v the number displayed on the tile (1-9)
    */
    Tile(int v){
        value = v;
        isSelected = false;
        locked = false;
    }

    /**
    *returns the numeric value of the tile
    *@return the tile's value
    */
    public int getValue(){
        return value;
    }

    /**
    *Checks hwether the tile has been shut for the rest of the turn
    *@return true: if the tile is shut; false: if the tile is still open
    */
    public boolean isShut(){
        return locked;
    } 

    /**
    *Checks whether the tiles is currently selected by the player
    *@return true: if the tile is selected; false: if the tile is not selected
    */
    public boolean isSelected(){
        return isSelected;
    }

    /**
    *Permanently shuts the tile for the remainder of the round
    */
    public void shut(){
        locked = true;
        isSelected = false;
    }
    /**
    *Allows player to select and deselect before locking in if its not already shut
    */
    public void selectionTime(){
        if(!locked){
            isSelected = !isSelected; 
        }
    }
    /**
    *resets the tile to open for a new round
    */
    public void reset(){
        locked = false;
        isSelected = false;
    }




}