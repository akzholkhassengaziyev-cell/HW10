package com.narxoz.rpg.guild;

public class Quartermaster extends GuildMember {

    public Quartermaster(String name,
                         GuildMediator mediator) {

        super(name, mediator);
    }

    public void requestSupplies(String request) {

        getMediator().dispatch(
                "supplies",
                this,
                request
        );
    }

    @Override
    public void receive(String topic,
                        GuildMember from,
                        String payload) {

        System.out.println("Quartermaster "
                + getName()
                + " prepares equipment.");
    }
}