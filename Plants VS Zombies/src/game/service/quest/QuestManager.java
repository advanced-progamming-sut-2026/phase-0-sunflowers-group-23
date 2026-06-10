package game.service.quest;

import app.enums.quest.QuestCategory;
import game.entity.quest.Quest;
import java.util.ArrayList;
import java.util.List;

public class QuestManager {
    private List<Quest> activeQuests;
    private List<Quest> completedQuests;

    public QuestManager() {
        this.activeQuests = new ArrayList<>();
        this.completedQuests = new ArrayList<>();
    }

    public void addQuest(Quest quest) {
        activeQuests.add(quest);
    }

    public void updateProgress(String questId, int amount) {
        for (Quest q : activeQuests) {
            if (q.getId().equals(questId) && !q.isCompleted()) {
                q.addProgress(amount);
                if (q.isReadyToComplete()) {
                    completeQuest(q);
                }
                break;
            }
        }
    }

    private void completeQuest(Quest quest) {
        quest.setCompleted(true);
        activeQuests.remove(quest);
        completedQuests.add(quest);
    }

    public List<Quest> getActiveQuests() {
        return activeQuests;
    }

    public List<Quest> getCompletedQuests() {
        return completedQuests;
    }

    public List<Quest> getQuestsByPriority() {
        return null;
    }

    public List<Quest> getQuestsByCategory(QuestCategory category) {
        return null;
    }

    public void resetDailyQuests() {
    }
}