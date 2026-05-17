package com.narxoz.rpg.quest;

import java.util.Comparator;
import java.util.List;

public class RewardSortedQuestIterator implements QuestIterator {

    private final List<Quest> quests;
    private int index = 0;

    public RewardSortedQuestIterator(List<Quest> quests) {
        this.quests = quests;
        this.quests.sort(Comparator.comparingInt(Quest::getReward).reversed());
    }

    @Override
    public boolean hasNext() {
        return index < quests.size();
    }

    @Override
    public Quest next() {
        return quests.get(index++);
    }
}
