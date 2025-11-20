package com.varshitha.build.assignment1;

import java.util.LinkedList;
import java.util.Queue;

/**
 * A simple bounded blocking queue implemented with intrinsic locks and
 * condition variables.
 */
public class BoundedBlockingQueue<T> {

    private final Queue<T> queue = new LinkedList<>(); // underlying storage
    private final int capacity; // maximum number of elements allowed

    /**
     * Construct a new bounded blocking queue with the specified capacity.
     *
     * @param capacity the maximum number of elements this queue may hold
     * @throws IllegalArgumentException if capacity <= 0
     */
    public BoundedBlockingQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.capacity = capacity;
    }

    /**
     * Inserts the given element into the queue, waiting if necessary for space
     * to become available.
     *
     * @param item the element to add
     * @throws InterruptedException if the current thread is interrupted while waiting
     */
    public synchronized void put(T item) throws InterruptedException {
        while (queue.size() == capacity) {
            wait(); // wait until a consumer removes an element
        }

        queue.add(item); // add element to queue
        notifyAll(); // notify waiting consumers/producers
    }

    /**
     * Retrieves and removes the head of this queue, waiting if necessary until
     * an element becomes available.
     *
     * @return the head element from the queue
     * @throws InterruptedException if the current thread is interrupted while waiting
     */
    public synchronized T take() throws InterruptedException {
        while (queue.isEmpty()) {
            wait(); // wait until a producer adds an element
        }

        T item = queue.remove(); // remove head element
        notifyAll(); // notify waiting producers/consumers
        return item;
    }

    /**
     * Returns the current number of elements in the queue. Primarily useful for tests.
     *
     * @return the size of the queue
     */
    public synchronized int size() {
        return queue.size();
    }
}
