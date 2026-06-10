package game.entity.quest;

import app.enums.quest.QuestCategory;
import app.enums.quest.QuestPriority;

public class Quest {
    private String id;
    private String title;
    private String description;
    private int requiredProgress;
    private int currentProgress;
    private QuestCategory category;
    private QuestPriority priority;
    private QuestReward reward;
    private boolean completed;
    private boolean daily;

    public Quest(String id, String title, String description, int requiredProgress,
                 QuestCategory category, QuestPriority priority, QuestReward reward) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.requiredProgress = requiredProgress;
        this.currentProgress = 0;
        this.category = category;
        this.priority = priority;
        this.reward = reward;
        this.completed = false;
        this.daily = false;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getRequiredProgress() {
        return requiredProgress;
    }

    public int getCurrentProgress() {
        return currentProgress;
    }

    public void setCurrentProgress(int currentProgress) {
        this.currentProgress = currentProgress;
    }

    public void addProgress(int amount) {
        this.currentProgress += amount;
    }

    public QuestCategory getCategory() {
        return category;
    }

    public QuestPriority getPriority() {
        return priority;
    }

    public QuestReward getReward() {
        return reward;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public boolean isDaily() {
        return daily;
    }

    public void setDaily(boolean daily) {
        this.daily = daily;
    }

    public boolean isReadyToComplete() {
        return !completed && currentProgress >= requiredProgress;
    }
}