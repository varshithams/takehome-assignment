package com.varshitha.build.assignment1;

import java.util.List;

/**
 * Consumer that reads integers from a shared {@link BoundedBlockingQueue} and
 * appends them to a provided destination container. Consumption stops when the
 * configured poison pill sentinel value is encountered.
 */
public class Consumer implements Runnable {

    private final List<Integer> destinationContainer; // where consumed values are stored
    private final BoundedBlockingQueue<Integer> queue; // shared queue to read from
    private final int poisonPill; // sentinel value that signals termination

    /**
     * Create a Consumer.
     *
     * @param destinationContainer the list to append consumed integers to
     * @param queue the shared blocking queue to consume from
     * @param poisonPill sentinel value indicating end-of-stream
     */
    public Consumer(List<Integer> destinationContainer,
                    BoundedBlockingQueue<Integer> queue,
                    int poisonPill) {
        this.destinationContainer = destinationContainer;
        this.queue = queue;
        this.poisonPill = poisonPill;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Integer value = queue.take(); // block until an item is available
                if (value == poisonPill) {
                    break; // terminate on poison pill
                }
                destinationContainer.add(value); // append consumed value
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // restore interrupt status
        }
    }
}
