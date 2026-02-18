package javadev.multithreading;

import java.util.concurrent.locks.ReentrantReadWriteLock;

class SharedData {
    private int value = 0;
    private ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

    public void read() {
        lock.readLock().lock();
        try {
            System.out.println(Thread.currentThread().getName() +
                    " Reading: " + value);
            Thread.sleep(1000);
        } catch (Exception e) {}
        finally {
            lock.readLock().unlock();
        }
    }

    public void write(int newValue) {
        lock.writeLock().lock();
        try {
            value = newValue;
            System.out.println(Thread.currentThread().getName() +
                    " Writing: " + value);
            Thread.sleep(1000);
        } catch (Exception e) {}
        finally {
            lock.writeLock().unlock();
        }
    }

    public static void main(String[] args) {

        SharedData data = new SharedData();

        Thread r1 = new Thread(() -> data.read(), "Reader-1");
        Thread r2 = new Thread(() -> data.read(), "Reader-2");
        Thread w1 = new Thread(() -> data.write(10), "Writer-1");

        r1.start();
        r2.start();
        w1.start();
    }
}

