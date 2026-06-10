package game.entity.quest;

import app.enums.quest.RewardType;

public class QuestReward {
    private RewardType type;
    private int amount;
    private String targetId;

    public QuestReward(RewardType type, int amount, String targetId) {
        this.type = type;
        this.amount = amount;
        this.targetId = targetId;
    }

    public RewardType getType() {
        return type;
    }

    public int getAmount() {
        return amount;
    }

    public String getTargetId() {
        return targetId;
    }
}