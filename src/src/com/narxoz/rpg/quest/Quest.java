package com.narxoz.rpg.quest;

public class Quest {
    private final String title;
    private final QuestPriority priority;
    private final int reward;
    private final String location;

    public Quest(String title, QuestPriority priority, int reward, String location) {
        this.title = title;
        this.priority = priority;
        this.reward = reward;
        this.location = location;
    }

    public String getTitle() {
        return title;
    }

    public QuestPriority getPriority() {
        return priority;
    }

    public int getReward() {
        return reward;
    }

    public String getLocation() {
        return location;
    }

    public String getSummary() {
        return toString();
    }

    @Override
    public String toString() {
        return "[" + priority + "] "
                + title
                + " | Reward: "
                + reward
                + " | Location: "
                + location;
    }
}
