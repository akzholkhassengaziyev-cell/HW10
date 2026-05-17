package com.narxoz.rpg.combatant;

public class Hero {

    private final String name;
    private final int level;
    private final String role;

    public Hero(String name,
                int level,
                String role) {

        this.name = name;
        this.level = level;
        this.role = role;
    }

    public String getSummary() {

        return name
                + " [level="
                + level
                + ", role="
                + role
                + "]";
    }
}