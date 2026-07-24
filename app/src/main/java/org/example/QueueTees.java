package org.example;

import java.util.ArrayList;

public class QueueTees {
    private ArrayList<Cutie> cuties;
    private int maximumSize;

    public QueueTees() {
        cuties = new ArrayList<>();
        maximumSize = 10;
    }

    public QueueTees(int maximumSize) {
        cuties = new ArrayList<>();
        this.maximumSize = maximumSize;
    }

    public void enqueue(Cutie cutie) {
        if (cuties.size() == maximumSize) {
            System.out.println("The queue is full.");
            return;
        }

        cuties.add(cutie);
    }

    public Cutie dequeue() {
        if (cuties.size() == 0) {
            System.out.println("The queue is empty.");
            return null;
        }

        return cuties.remove(0);
    }

    public int size() {
        return cuties.size();
    }
}