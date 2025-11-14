/**
 * 
 *
 * @author Rowan Cutler
 * @version 2.0
 * @DATE 11/13/2025 2:48PM
 * AI USAGE NOTICE: Used AI to assist with language issues. My brain was the primary factor in this code, not AI's. 
 */
public class RoomSize
{
    
    private String name;
    private double length; 
    private double width; 
    //Class variables above    
    
    public RoomSize(String inName, double inLen, double inWidth){
     name = inName;
     length = inLen;
     width = inWidth;
    
    }
    
    /** * Copy Constructor: Creates a deep copy of the passed-in object 
     * to ensure safe aggregation. (REQUIRED)
     */
    public RoomSize(RoomSize object2) {
      this.name = object2.name; // String is immutable
      this.length = object2.length;
      this.width = object2.width;
    }
    
    public double getArea(){
    return length*width;
    }
    
    /** * toString method: Displays room name, length, width, and formatted area. (REQUIRED)
     */
    @Override
    public String toString() {
     return "Room Name: " + name + "\n" +
            "Length: " + String.format("%.1f", length) + "\n" +
            "Width: " + String.format("%.1f", width) + "\n" +
            "Area: " + String.format("%.2f", getArea());
    }
    //constructors don't return stuff methods do
    //constructor above
    
}