package game.entity.plant.seedpacket;

import java.util.List;

// >>> Stores all selected seed packets.
public class SeedBank
{
    // -> Properties
    private List<SeedPacket> packets;
    private int capacity;


    // -> Methods

    // Returns all packets.
    public List<SeedPacket> getPackets()
    {
        // TODO: implement
        return packets;
    }

    // Adds new packet.
    public void addPacket(SeedPacket packet)
    {
        // TODO: implement
    }

    // Removes packet.
    public void removePacket(SeedPacket packet)
    {
        // TODO: implement
    }

    // Returns current packet count.
    public int getPacketCount()
    {
        // TODO: implement
        return 0;
    }

    // Checks whether bank is full.
    public boolean isFull()
    {
        // TODO: implement
        return false;
    }
}