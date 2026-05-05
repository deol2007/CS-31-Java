/**
 * Sarika Deol
 * Train - Represents a train in the station simulator.
 * 
 * Each train has:
 * - An ID (unique identifier)
 * - An arrival time (when it entered the system)
 * - A priority flag (whether it carries priority cargo)
 * 
 */
public class Train {
    // unique identifier for the train
    private String id;       
    // time when train arrived (lower = earlier)      
    private int arrivalTime;     
    // whether this train carries priority cargo    
    private boolean priorityCargo;   

    /**
     * constructs a Train with the given properties.
     * 
     * @param id the unique identifier for this train
     * @param arrivalTime the arrival time (integer, lower = earlier)
     * @param priorityCargo true if this train carries priority cargo, false otherwise
     */
    public Train(String id, int arrivalTime, boolean priorityCargo) {
        this.id = id;
        this.arrivalTime = arrivalTime;
        this.priorityCargo = priorityCargo;
    }

    /**
     * gets the ID of this train.
     * 
     * @return the train's unique identifier
     */
    public String getId() {
        return id;
    }

    /**
     * gets the arrival time of this train.
     * 
     * @return the time when this train arrived
     */
    public int getArrivalTime() {
        return arrivalTime;
    }

    /**
     * checks if this train carries priority cargo.
     * 
     * @return true if the train has priority cargo, false otherwise
     */
    public boolean hasPriorityCargo() {
        return priorityCargo;
    }

    /**
     * returns a string representation of the train.
     * format: ID(time=X, priority=Y)
     * 
     * @return a string showing the train's ID, arrival time, and priority status
     */
    @Override
    public String toString() {
        return id + "(time=" + arrivalTime + ", priority=" + priorityCargo + ")";
    }
}

