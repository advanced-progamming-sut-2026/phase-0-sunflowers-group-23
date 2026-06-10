package app.model.user;

import app.model.Collection;
import app.model.News;

import java.util.List;

public class User {
    private String username;
    private String nickname;
    private int gamesPlayed;
    private int coins;
    private int gems;
    private int maxMeowPoint;
    private List<News> newsList;
    private Collection collection;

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
}
