package com.varshitha.build.assignment1;

import java.util.List;

/**
 * Producer that reads integers from a provided source container and places them
 * into a shared {@link BoundedBlockingQueue}. After all items are published the
 * producer places a poison-pill sentinel value to indicate completion.
 */
public class Producer implements Runnable {

    private final List<Integer> sourceContainer; // source of integers to publish
    private final BoundedBlockingQueue<Integer> queue; // shared queue to publish into
    private final int poisonPill; // sentinel value to indicate end-of-stream

    /**
     * Construct a Producer.
     *
     * @param sourceContainer the list of integers to publish
     * @param queue the shared blocking queue to publish into
     * @param poisonPill sentinel value indicating end-of-stream
     */
    public Producer(List<Integer> sourceContainer,
                    BoundedBlockingQueue<Integer> queue,
                    int poisonPill) {
        this.sourceContainer = sourceContainer;
        this.queue = queue;
        this.poisonPill = poisonPill;
    }

    @Override
    public void run() {
        try {
            for (Integer value : sourceContainer) {
                queue.put(value); // publish each value, blocking if queue is full
            }
            queue.put(poisonPill); // signal completion to consumer
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // restore interrupt status
        }
    }
}
