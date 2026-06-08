package se.su.inlupp;

//PROG2 VT2026, Inlämningsuppgift, del 2
//Grupp 46
//Alexander Furu alde8816
//Anna Widman anwi7015
//Victor Damberg vida4417

import javafx.scene.paint.Color;

//Det finns förbereda linjer att välja mellan, namnet på linjen används i modellen medan färgen används i vyn
public class TransitLine {
    private final String name;
    private final Color color;

    public TransitLine(String name, Color color) {
        this.name = name;
        this.color = color;
    }

    public String getName() {
        return name;
    }

    public Color getColor() {
        return color;
    }

    @Override
    public String toString() {
        return name;
    }
}
