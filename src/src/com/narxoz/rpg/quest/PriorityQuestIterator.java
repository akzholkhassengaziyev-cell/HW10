package com.narxoz.rpg.quest;

import java.util.ArrayList;
import java.util.List;

public class PriorityQuestIterator implements QuestIterator {

    private final List<Quest> filtered = new ArrayList<>();
    private int index = 0;

    public PriorityQuestIterator(List<Quest> quests, QuestPriority threshold) {

        for (Quest q : quests) {
            if (q.getPriority().ordinal() >= threshold.ordinal()) {
                filtered.add(q);
            }
        }
    }

    @Override
    public boolean hasNext() {
        return index < filtered.size();
    }

    @Override
    public Quest next() {
        return filtered.get(index++);
    }
}