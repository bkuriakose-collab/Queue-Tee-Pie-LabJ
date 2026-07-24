package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QueueTeesTest {

    @Test
    void testNewQueueStartsEmpty() {
        QueueTees queue = new QueueTees();

        assertEquals(0, queue.size());
    }

    @Test
    void testEnqueueAddsCutie() {
        QueueTees queue = new QueueTees();
        Puppy puppy = new Puppy();

        queue.enqueue(puppy);

        assertEquals(1, queue.size());
    }

    @Test
    void testDequeueReturnsFirstCutieAdded() {
        QueueTees queue = new QueueTees();
        Puppy puppy = new Puppy();
        Kitty kitty = new Kitty();

        queue.enqueue(puppy);
        queue.enqueue(kitty);

        Cutie result = queue.dequeue();

        assertSame(puppy, result);
        assertEquals(1, queue.size());
    }

    @Test
    void testQueueUsesFirstInFirstOutOrder() {
        QueueTees queue = new QueueTees();
        Puppy puppy = new Puppy();
        Kitty kitty = new Kitty();
        PygmyMarmoset marmoset = new PygmyMarmoset();

        queue.enqueue(puppy);
        queue.enqueue(kitty);
        queue.enqueue(marmoset);

        assertSame(puppy, queue.dequeue());
        assertSame(kitty, queue.dequeue());
        assertSame(marmoset, queue.dequeue());
    }

    @Test
    void testEnqueueWhenFullDoesNotChangeQueue() {
        QueueTees queue = new QueueTees(2);
        Puppy puppy = new Puppy();
        Kitty kitty = new Kitty();
        PygmyMarmoset marmoset = new PygmyMarmoset();

        queue.enqueue(puppy);
        queue.enqueue(kitty);
        queue.enqueue(marmoset);

        assertEquals(2, queue.size());
        assertSame(puppy, queue.dequeue());
        assertSame(kitty, queue.dequeue());
    }

    @Test
    void testDequeueFromEmptyQueueReturnsNull() {
        QueueTees queue = new QueueTees();

        assertNull(queue.dequeue());
        assertEquals(0, queue.size());
    }
}
