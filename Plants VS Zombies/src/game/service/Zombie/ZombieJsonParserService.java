package game.service.Zombie;

import game.entity.zombie.data.properties.armor.ArmorProperty;
import game.entity.zombie.data.properties.OrdinaryZombieProperty;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class ZombieJsonParserService {

    public Map<String, OrdinaryZombieProperty> parseAll(String jsonFilePath) throws IOException {return null;}
    /*
        >>> JSON Zombie parser :
        this class will read the whole JSON file,
        then separate entries by their classes,
        then builds a map<String, Armor> for armors,
        then for each zombie entries it parses them into ZombieDefinition
        then it attaches armor from map to them ,
        and finally it returns a map of ZombieDefinitions
     */

    // >>> helper functions for parsing :
    private List<ArmorProperty> parseArmorEntries(JsonArray armorEntries){return null;}
    private OrdinaryZombieProperty parseZombieEntry(
            JsonObject entry,
            Map<String, ArmorProperty> armors){
        return null;
    }
}
