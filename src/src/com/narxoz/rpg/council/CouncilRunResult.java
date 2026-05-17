package com.narxoz.rpg.council;

public class CouncilRunResult {

    private final int questsReviewed;
    private final int messagesRouted;
    private final int membersNotified;

    public CouncilRunResult(int questsReviewed,
                            int messagesRouted,
                            int membersNotified) {

        this.questsReviewed = questsReviewed;
        this.messagesRouted = messagesRouted;
        this.membersNotified = membersNotified;
    }

    public String getSummary() {

        return "questsReviewed="
                + questsReviewed
                + ", messagesRouted="
                + messagesRouted
                + ", membersNotified="
                + membersNotified;
    }
}