package game.entity.plant;


// >>> Represents plant progression and upgrade data.
public class PlantLevel
{
    // -> Properties
    private int level; // Current level
    private int seedPackets; // Owned seed packets
    private int requiredSeedPackets; // Needed packets for next level
    private int requiredCoins; // Needed coins for next level

    // -> Methods
    // Returns current level.
    public int getLevel()
    {
        // TODO: implement
        return 0;
    }

    // Returns owned packets.
    public int getSeedPackets()
    {
        // TODO: implement
        return 0;
    }

    // Adds seed packets.
    public void addSeedPackets(int amount)
    {
        // TODO: implement
    }

    // Checks upgrade availability.
    public boolean canUpgrade()
    {
        // TODO: implement
        return false;
    }

    // Upgrades plant level.
    public void levelUp()
    {
        // TODO: implement
    }

    // Returns required packets.
    public int getRequiredSeedPackets()
    {
        // TODO: implement
        return 0;
    }

    // Returns required coins.
    public int getRequiredCoins()
    {
        // TODO: implement
        return 0;
    }
}