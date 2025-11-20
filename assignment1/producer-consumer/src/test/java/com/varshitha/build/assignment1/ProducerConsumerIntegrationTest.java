package com.varshitha.build.assignment1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

/**
 * Integration test verifying data flows from source container → queue → destination container.
 */
class ProducerConsumerIntegrationTest {

    private static final int QUEUE_CAPACITY = 2;
    private static final int POISON_PILL = Integer.MIN_VALUE;

    @Test
    // Integration test: ensure items flow from source → queue → destination in order
    void producerAndConsumerTransferAllItems() throws InterruptedException {
        List<Integer> source = Arrays.asList(10, 20, 30, 40, 50);
        List<Integer> destination = new ArrayList<>();

        BoundedBlockingQueue<Integer> queue = new BoundedBlockingQueue<>(QUEUE_CAPACITY);

        Producer producer = new Producer(source, queue, POISON_PILL);
        Consumer consumer = new Consumer(destination, queue, POISON_PILL);

        Thread producerThread = new Thread(producer);
        Thread consumerThread = new Thread(consumer);

        producerThread.start();
        consumerThread.start();

        producerThread.join();
        consumerThread.join();

        assertEquals(source, destination);
    }
}
