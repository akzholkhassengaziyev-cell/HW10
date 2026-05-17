package com.narxoz.rpg.guild;

import java.util.*;

public class GuildHall implements GuildMediator {

    private final Map<String, List<GuildMember>> subscribers =
            new HashMap<>();

    private int messagesRouted = 0;
    private int membersNotified = 0;

    @Override
    public void register(GuildMember member) {

        if (member instanceof Captain) {

            subscribe("orders", member);
            subscribe("urgent", member);
        }

        if (member instanceof Scout) {

            subscribe("scouting", member);
            subscribe("urgent", member);
        }

        if (member instanceof Quartermaster) {

            subscribe("supplies", member);
            subscribe("orders", member);
        }

        if (member instanceof Healer) {

            subscribe("healing", member);
            subscribe("urgent", member);
        }

        if (member instanceof Loremaster) {

            subscribe("lore", member);
            subscribe("curse", member);
        }

        System.out.println(member.getName()
                + " joined GuildHall.");
    }

    private void subscribe(String topic,
                           GuildMember member) {

        subscribers
                .computeIfAbsent(topic,
                        key -> new ArrayList<>())
                .add(member);
    }

    @Override
    public void dispatch(String topic,
                         GuildMember from,
                         String payload) {

        messagesRouted++;

        System.out.println();
        System.out.println("[GuildHall]"
                + " topic=" + topic
                + ", sender=" + from.getName()
                + ", message=" + payload);

        List<GuildMember> listeners =
                subscribers.getOrDefault(
                        topic,
                        Collections.emptyList()
                );

        for (GuildMember member : listeners) {

            if (member != from) {

                member.receive(topic, from, payload);
                membersNotified++;
            }
        }
    }

    public int getMessagesRouted() {
        return messagesRouted;
    }

    public int getMembersNotified() {
        return membersNotified;
    }
}