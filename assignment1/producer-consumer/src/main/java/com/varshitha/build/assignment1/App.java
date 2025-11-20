package com.varshitha.build.assignment1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Application entry point for the producer–consumer demonstration.
 * It sets up the source and destination containers, the shared bounded
 * blocking queue, and starts the producer and consumer threads.
 */
public class App {

    /**
     * Capacity of the shared bounded blocking queue used by producer and consumer.
     * A small value is chosen intentionally to force blocking behaviour and
     * exercise the concurrency logic in the queue implementation.
     */
    private static final int QUEUE_CAPACITY = 3;

    /**
     * Sentinel value used to signal end-of-stream from producer to consumer.
     * The consumer treats this value specially and will stop processing when
     * it is encountered.
     */
    private static final int POISON_PILL = Integer.MIN_VALUE;

    /**
     * Main entry point which prepares the in-memory source and destination
     * containers, creates and starts the producer and consumer threads, and
     * waits for their completion.
     *
     * @param args runtime arguments (not used)
     * @throws InterruptedException if the current thread is interrupted while
     *     waiting for the producer or consumer threads to finish using {@code join()}
     */
    public static void main(String[] args) throws InterruptedException {
        // Source container with sample integers to be produced (fixed-size list).
        List<Integer> sourceContainer = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Destination container where the Consumer will append consumed values 
        // (dynamic list).
        List<Integer> destinationContainer = new ArrayList<>();

        // Shared bounded blocking queue enforcing the capacity constraint.
        BoundedBlockingQueue<Integer> queue = new BoundedBlockingQueue<>(QUEUE_CAPACITY);

        // Create producer and consumer workers sharing the poison pill sentinel.
        Producer producer = new Producer(sourceContainer, queue, POISON_PILL);
        Consumer consumer = new Consumer(destinationContainer, queue, POISON_PILL);

        // Wrap workers in named threads for easier debugging.
        Thread producerThread = new Thread(producer, "Producer-Thread");
        Thread consumerThread = new Thread(consumer, "Consumer-Thread");

        // Start threads: producer enqueues items (and poison pill), 
        // consumer dequeues until poison pill.
        producerThread.start();
        consumerThread.start();

        // Wait for threads to finish to ensure final printout happens 
        // after workers complete.
        producerThread.join();
        consumerThread.join();

        // Print containers so the user can verify produced items reached 
        // destination.
        System.out.println("Source container:      " + sourceContainer);
        System.out.println("Destination container: " + destinationContainer);
    }
}
