package app.model.user;

import game.world.seasons.Season;

import java.util.List;
import java.util.Map;

public class GameProgress {
    private Season currentSeason;
    private int currentLevel;
    private int currentWave;
    private int sunAmount;
    private List<String> selectedPlants;
    private Map<String, Integer> plantCooldowns;
    private Map<String, Object> gameState; // Serialized game state
    private String savePointId;
    private long saveTimestamp;

    public Season getCurrentSeason() {
        return currentSeason;
    }

    public int getCurrentLevel() {
        return currentLevel;
    }

    public int getCurrentWave() {
        return currentWave;
    }

    public int getSunAmount() {
        return sunAmount;
    }

    public List<String> getSelectedPlants() {
        return selectedPlants;
    }

    public Map<String, Integer> getPlantCooldowns() {
        return plantCooldowns;
    }

    public Map<String, Object> getGameState() {
        return gameState;
    }

    public String getSavePointId() {
        return savePointId;
    }

    public long getSaveTimestamp() {
        return saveTimestamp;
    }
}
