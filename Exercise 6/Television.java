// Sarika Deol, 10/2/2025
// The purpose of this class is to model the television

public class Television {
    //our constants, written in all caps to show they are constants
    private final String MANUFACTURER;
    private final int SCREEN_SIZE;

    //our variables, values that the user can change
    private boolean powerOn;
    private int channel;
    private int volume;

    /**
     * constructor, called when we create a new Television object
     * @param brand The manufacturer of the television
     * @param size The screen size of the television
     */

    public Television(String brand, int size) {
        MANUFACTURER = brand;
        SCREEN_SIZE = size;
        // the power is initally turned off
        powerOn = false;
        // channel is initially set to 2, and volume to 20
        channel = 2;
        volume = 20;
    }

    /**
     * getVolume,
     * @return returns the value stored for the volume
    */
    public int getVolume() {
        return volume;
    }
    /**
     * getChannel,
     * @return returns the value stored for the channel
    */
    public int getChannel() {
        return channel;
    }

    /**
     * getManufacturer,
     * @return returns the value stored for the manufacturer
    */
    public String getManufacturer(){
        return MANUFACTURER;
    }

    /**
     * getScreenSize,
     * @return returns the value stored for the screen size
    */
    public int getScreenSize(){
        return SCREEN_SIZE;
    }
    /**
     * setChannel, sets the channel to the value passed by user
     * @param station The channel to set the television to
    */
    public void setChannel(int station) {
        channel = station;
    }

    /**
     * power, switches to power to opposite of current state
     * no return or parameters
    */
    public void power() {
        powerOn = !powerOn; // Toggle power state
    }       

    
    /**
     * increaseVolume, increases the volume by 1 if the volume is not at max (100)
     * no return or parameters
    */
    public void increaseVolume() {
        if (volume < 100) { // Assuming max volume is 100
            volume++;
        }
    }
    
    /**
     * decreaseVolume, decreases the volume by 1 if the volume is not at 0
     * no return or parameters
    */
    public void decreaseVolume() {
        if (volume > 0) { // Assuming min volume is 0
            volume--;
        }
    }
}
