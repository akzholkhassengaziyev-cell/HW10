package com.narxoz.rpg.guild;

public class Captain extends GuildMember {

    public Captain(String name,
                   GuildMediator mediator) {

        super(name, mediator);
    }

    public void issueOrder(String order) {

        getMediator().dispatch(
                "orders",
                this,
                order
        );
    }

    public void urgentAlert(String alert) {

        getMediator().dispatch(
                "urgent",
                this,
                alert
        );
    }

    @Override
    public void receive(String topic,
                        GuildMember from,
                        String payload) {

        System.out.println("Captain "
                + getName()
                + " received "
                + topic
                + " from "
                + from.getName()
                + ": "
                + payload);
    }
}