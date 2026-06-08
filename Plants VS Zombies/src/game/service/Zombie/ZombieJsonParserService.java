package game.service.Zombie;

import game.entity.zombie.ArmorTemplate;
import game.entity.zombie.ZombieDefinition;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class ZombieJsonParserService {

    public Map<String, ZombieDefinition> parseAll(String jsonFilePath) throws IOException {return null;}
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
    private List<ArmorTemplate> parseArmorEntries(JsonArray armorEntries){return null;}
    private ZombieDefinition parseZombieEntry(
            JsonObject entry,
            Map<String, ArmorTemplate> armors){
        return null;
    }
}
