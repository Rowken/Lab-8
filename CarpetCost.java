/**
 * 
 *
 * @author Rowan Cutler
 * @version 2.0
 * @DATE 11/13/2025 2:48PM
 * AI USAGE NOTICE: Used AI to assist with language issues. My brain was the primary factor in this code, not AI's. 
 */
public class CarpetCost
{
    private RoomSize size;
    private double costPerSqFt;
    
    /** * Constructor: Initializes size using RoomSize's copy constructor 
     * for safe aggregation. (REQUIRED)
     */
    public CarpetCost(RoomSize area, double cost){
        // Safe Aggregation: Creates a deep copy of 'area'
        size = new RoomSize(area); 
        costPerSqFt = cost;    
    }    
    
    public double getCost(){
    return size.getArea()*costPerSqFt;
    }
    
    /** * toString method: Displays all RoomSize details, cost/sq ft, and total cost, 
     * all formatted to currency. (REQUIRED)
     */
    @Override
    public String toString(){
        // Use RoomSize toString() to display room details first (HINT)
        String output = size.toString() + "\n";
        
        // Format cost per sq ft
        output += "The cost per sq ft is: " + String.format("$%.2f", costPerSqFt) + "\n";
        
        // Calculate and format total cost with $ and comma separator
        output += "The total cost is: " + String.format("$%,.2f", getCost());
        
        return output;
    }
    
}