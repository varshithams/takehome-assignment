package com.varshitha.build.assignment1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BoundedBlockingQueueTest {

    @Test
    // Verify that putting an element and then taking it returns the same value
    void putAndTakeShouldTransferSingleElement() throws InterruptedException {
        BoundedBlockingQueue<Integer> queue = new BoundedBlockingQueue<>(1);

        queue.put(42);
        assertEquals(1, queue.size());

        Integer value = queue.take();
        assertEquals(42, value);
        assertEquals(0, queue.size());
    }

    @Test
    // Verify multiple producer/consumer threads transfer all elements and queue ends empty
    void multipleProducersAndConsumersShouldHandleAllElements() throws InterruptedException {
        BoundedBlockingQueue<Integer> queue = new BoundedBlockingQueue<>(2);

        Thread producer = new Thread(() -> {
            try {
                for (int i = 0; i < 10; i++) {
                    queue.put(i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 0; i < 10; i++) {
                    queue.take();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
        producer.join();
        consumer.join();

        assertEquals(0, queue.size());
    }
}
