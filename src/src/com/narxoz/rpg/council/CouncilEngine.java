package com.narxoz.rpg.council;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.guild.*;
import com.narxoz.rpg.quest.*;

import java.util.List;

public class CouncilEngine {

    public CouncilRunResult runCouncil(
            List<Hero> heroes,
            QuestLog questLog,
            GuildHall guildHall
    ) {

        int questsReviewed = 0;

        System.out.println();
        System.out.println("=== HEROES ===");

        for (Hero hero : heroes) {

            System.out.println(hero.getSummary());
        }

        System.out.println();
        System.out.println("=== ORDERED ITERATOR ===");

        QuestIterator ordered =
                questLog.ordered();

        while (ordered.hasNext()) {

            Quest quest = ordered.next();

            questsReviewed++;

            System.out.println(
                    quest.getSummary()
            );
        }

        System.out.println();
        System.out.println("=== REVERSE ITERATOR ===");

        QuestIterator reverse =
                questLog.reverse();

        while (reverse.hasNext()) {

            Quest quest = reverse.next();

            questsReviewed++;

            System.out.println(
                    quest.getSummary()
            );
        }

        System.out.println();
        System.out.println("=== PRIORITY ITERATOR ===");

        QuestIterator priority =
                questLog.priorityAtLeast(
                        QuestPriority.HIGH
                );

        while (priority.hasNext()) {

            Quest quest = priority.next();

            questsReviewed++;

            System.out.println(
                    quest.getSummary()
            );
        }

        System.out.println();
        System.out.println("=== REWARD SORTED ITERATOR ===");

        QuestIterator reward =
                questLog.rewardSorted();

        while (reward.hasNext()) {

            Quest quest = reward.next();

            questsReviewed++;

            System.out.println(
                    quest.getSummary()
            );
        }

        Captain captain =
                new Captain("Aric", guildHall);

        Scout scout =
                new Scout("Nyra", guildHall);

        Quartermaster quartermaster =
                new Quartermaster("Borin", guildHall);

        Healer healer =
                new Healer("Selene", guildHall);

        Loremaster loremaster =
                new Loremaster("Eldrin", guildHall);

        System.out.println();
        System.out.println("=== MEDIATOR DEMO ===");

        captain.issueOrder(
                "Prepare for battle."
        );

        scout.reportDanger(
                "Undead spotted in northern ruins."
        );

        quartermaster.requestSupplies(
                "Need silver weapons."
        );

        healer.prepareHealing(
                "Prepare antidotes."
        );

        loremaster.revealLore(
                "Ancient curse discovered."
        );

        captain.urgentAlert(
                "Urgent meeting now."
        );

        return new CouncilRunResult(
                questsReviewed,
                guildHall.getMessagesRouted(),
                guildHall.getMembersNotified()
        );
    }
}