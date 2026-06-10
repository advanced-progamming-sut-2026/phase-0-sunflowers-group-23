package app.model.user;

import app.model.Collection;
import app.model.News;
import game.service.quest.QuestManager;
import game.world.seasons.Season;

import java.util.List;
import java.util.Map;

public class User {
    private String username;
    private String nickname;
    private int gamesPlayed;
    private int coins;
    private int gems;
    private int maxMeowPoint;
    private List<News> newsList;
    private Collection collection;
    private QuestManager questManager;

    private Map<Season, Integer> seasonProgress;            // Season -> highest level completed
    private List<String> unlockedSeasons;                   // Seasons unlocked by user
    private List<String> completedSpecialLevels;            // Special level IDs completed
    private List<String> completedMiniGames;                // Mini-game IDs completed
    private int totalStarsEarned;                           // Total stars across all levels
    private Map<String, Integer> levelStars;                // Level ID -> stars earned (0-3)
    private Map<String, Boolean> chapterCompletion;         // Chapter ID -> completed status
    private GameProgress currentProgress;                   // Current game progress (save point)

    public String getUsername() {
        return username;
    }

    public String getNickname() {
        return nickname;
    }

    public int getGamesPlayed() {
        return gamesPlayed;
    }

    public int getCoins() {
        return coins;
    }

    public int getGems() {
        return gems;
    }

    public int getMaxMeowPoint() {
        return maxMeowPoint;
    }

    public List<News> getNewsList() {
        return newsList;
    }

    public Collection getCollection() {
        return collection;
    }

    public Map<Season, Integer> getSeasonProgress() {
        return seasonProgress;
    }

    public List<String> getUnlockedSeasons() {
        return unlockedSeasons;
    }

    public List<String> getCompletedSpecialLevels() {
        return completedSpecialLevels;
    }

    public List<String> getCompletedMiniGames() {
        return completedMiniGames;
    }

    public int getTotalStarsEarned() {
        return totalStarsEarned;
    }

    public Map<String, Integer> getLevelStars() {
        return levelStars;
    }

    public Map<String, Boolean> getChapterCompletion() {
        return chapterCompletion;
    }

    public GameProgress getCurrentProgress() {
        return currentProgress;
    }

    public QuestManager getQuestManager() {
        return questManager;
    }

    public void setQuestManager(QuestManager questManager) {
        this.questManager = questManager;
    }
}
