package com.narxoz.rpg.quest;

import java.util.ArrayList;
import java.util.List;

public class QuestLog {

    private final List<Quest> quests = new ArrayList<>();

    public void addQuest(Quest quest) {
        quests.add(quest);
    }

    List<Quest> snapshot() {
        return new ArrayList<>(quests);
    }

    public QuestIterator orderedIterator() {
        return new OrderedQuestIterator(snapshot());
    }

    public QuestIterator ordered() {
        return orderedIterator();
    }

    public QuestIterator reverseIterator() {
        return new ReverseQuestIterator(snapshot());
    }

    public QuestIterator reverse() {
        return reverseIterator();
    }

    public QuestIterator priorityIterator(QuestPriority threshold) {
        return new PriorityQuestIterator(snapshot(), threshold);
    }

    public QuestIterator priorityAtLeast(QuestPriority threshold) {
        return priorityIterator(threshold);
    }

    public QuestIterator rewardIterator() {
        return new RewardSortedQuestIterator(snapshot());
    }

    public QuestIterator rewardSorted() {
        return rewardIterator();
    }
}
