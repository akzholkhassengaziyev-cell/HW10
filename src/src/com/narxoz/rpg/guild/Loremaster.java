// ============================
// FILE: src/com/narxoz/rpg/guild/Loremaster.java
// ============================

package com.narxoz.rpg.guild;

public class Loremaster extends GuildMember {

    public Loremaster(String name,
                      GuildMediator mediator) {

        super(name, mediator);
    }

    public void revealLore(String lore) {

        getMediator().dispatch(
                "lore",
                this,
                lore
        );
    }

    @Override
    public void receive(String topic,
                        GuildMember from,
                        String payload) {

        System.out.println("Loremaster "
                + getName()
                + " records ancient knowledge.");
    }
}