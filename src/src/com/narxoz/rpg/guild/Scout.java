package com.narxoz.rpg.guild;

public class Scout extends GuildMember {

    public Scout(String name,
                 GuildMediator mediator) {

        super(name, mediator);
    }

    public void reportDanger(String report) {

        getMediator().dispatch(
                "scouting",
                this,
                report
        );
    }

    @Override
    public void receive(String topic,
                        GuildMember from,
                        String payload) {

        System.out.println("Scout "
                + getName()
                + " updates routes after "
                + payload);
    }
}