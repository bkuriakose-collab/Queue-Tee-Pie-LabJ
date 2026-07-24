package org.example;

public class App {

    public static void main(String[] args) {
        Puppy puppy = new Puppy();
        Kitty kitty = new Kitty();
        PygmyMarmoset marmoset = new PygmyMarmoset();

        QueueTees queue = new QueueTees();

        System.out.println("Starting size: " + queue.size());

        queue.enqueue(puppy);
        queue.enqueue(kitty);
        queue.enqueue(marmoset);

        System.out.println("Size after enqueuing: " + queue.size());

        Cutie firstCutie = queue.dequeue();
        System.out.println("First cutie removed: " + firstCutie.description());

        Cutie secondCutie = queue.dequeue();
        System.out.println("Second cutie removed: " + secondCutie.description());

        Cutie thirdCutie = queue.dequeue();
        System.out.println("Third cutie removed: " + thirdCutie.description());

        System.out.println("Final size: " + queue.size());
    }
}
