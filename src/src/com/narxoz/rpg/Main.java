package com.narxoz.rpg;

import com.narxoz.rpg.quest.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== Homework 10 Demo: Iterator + Mediator ===");

        QuestLog log = new QuestLog();

        log.addQuest(new Quest(
                "Goblin Camp",
                QuestPriority.NORMAL,
                150,
                "Forest"));

        log.addQuest(new Quest(
                "Dragon Hunt",
                QuestPriority.URGENT,
                1000,
                "Mountain"));

        log.addQuest(new Quest(
                "Escort Caravan",
                QuestPriority.LOW,
                90,
                "Road"));

        log.addQuest(new Quest(
                "Necromancer",
                QuestPriority.HIGH,
                700,
                "Ruins"));

        System.out.println("\n=== ORDERED ===");

        QuestIterator ordered = log.orderedIterator();

        while (ordered.hasNext()) {
            System.out.println(ordered.next());
        }

        System.out.println("\n=== REVERSE ===");

        QuestIterator reverse = log.reverseIterator();

        while (reverse.hasNext()) {
            System.out.println(reverse.next());
        }

        System.out.println("\n=== HIGH+ ===");

        QuestIterator high = log.priorityIterator(QuestPriority.HIGH);

        while (high.hasNext()) {
            System.out.println(high.next());
        }

        System.out.println("\n=== REWARD SORTED ===");

        QuestIterator reward = log.rewardIterator();

        while (reward.hasNext()) {
            System.out.println(reward.next());
        }
    }
}