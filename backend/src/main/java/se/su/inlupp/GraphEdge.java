package se.su.inlupp;

//PROG2 VT2026, Inlämningsuppgift, del 2
//Grupp 46
//Alexander Furu alde8816
//Anna Widman anwi7015
//Victor Damberg vida4417

public class GraphEdge<T> implements Edge<T> {
    private final T destination;
    private final String name;
    private int weight;

    public GraphEdge(T destination, String name, int weight) {
        this.destination = destination;
        this.weight = weight;
        this.name = name;
    }

    @Override
    public int getWeight() {
        return weight;
    }

    @Override
    public void setWeight(int weight) {
        if (weight < 0) {
            throw new IllegalArgumentException();
        }

        this.weight = weight;
    }

    @Override
    public T getDestination() {
        return destination;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "till " + destination + " med " + name + " tar " + weight;
    }
}

