package com.abstractfactory.furniture.parts.chair;

public abstract class Chair {
    private boolean sitting;
    private final String type;

    public Chair(String type) {
        this.sitting = false;
        this.type = type;
    }

    public void sitOn() {
        if (this.sitting) {
            System.out.printf("Already sitting on the %s chair...\n", this.type);
        } else {
            this.sitting = true;
            System.out.printf("Seated on %s chair...\n", this.type);
        }
    }

    public void getUp() {
        if (!this.sitting) {
            System.out.printf("Not sitting on %s chair...\n", this.type);
        } else {
            this.sitting = false;
            System.out.printf("Standing up from %s chair...\n", this.type);
        }
    }

    public abstract boolean hasLegs();
}
