package com.clickhouse.data.stream;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

@Deprecated
public interface AdaptiveQueue<E> {

    // too slow
    static final class JctoolsSpscQueue<E> implements AdaptiveQueue<E> {

        private final Queue<E> queue;

        JctoolsSpscQueue(E... array) {
            if (array == null || array.length == 0) {
                queue = new org.jctools.queues.SpscLinkedQueue<>();
            } else {
                queue = new org.jctools.queues.SpscArrayQueue<>(array.length);
                for (E e : array) {
                    queue.offer(e);
                }
            }
        }

        @Override
        public void add(E e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void clear() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean offer(E e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public E poll() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class DefaultQueue<E> implements AdaptiveQueue<E> {

        private final CapacityPolicy policy;

        private final LinkedList<E> queue;

        DefaultQueue(CapacityPolicy policy, E... array) {
            this.policy = policy;
            this.queue = array == null || array.length == 0 ? new LinkedList<>() : new LinkedList<>(Arrays.asList(array));
        }

        DefaultQueue(CapacityPolicy policy, List<E> list) {
            this.policy = policy;
            this.queue = new LinkedList<>(list);
        }

        public synchronized void add(E e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public synchronized void clear() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public synchronized boolean offer(E e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public synchronized E poll() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public synchronized int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static <E> AdaptiveQueue<E> create(CapacityPolicy policy, E... array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <E> AdaptiveQueue<E> create(CapacityPolicy policy, List<E> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(E e);

    public void clear();

    public boolean offer(E e);

    public E poll();

    public int size();
}
