package com.naveen.oop.concurrency;

import java.util.Comparator;
import java.util.Random;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;

/**
 * <b>Stock-exchange order book simulation (threads + priority queues).</b>
 *
 * <ul>
 *   <li>Buy orders are kept in a max-heap by price (highest bid first) and sell orders in a
 *       min-heap (lowest ask first), both {@link PriorityBlockingQueue}s so several threads
 *       can add orders safely.</li>
 *   <li>A trade happens while the best bid &gt;= the best ask.</li>
 *   <li>A separate thread publishes random price ticks at the same time.</li>
 * </ul>
 * The demo runs a fixed number of rounds and ticks, then stops the background thread and
 * exits.
 */
public class StockMarketSimulation {

    private static final int ROUNDS = 3;
    private static final int PRICE_TICKS = 5;
    private static final long TICK_MILLIS = 150;
    private static final long ROUND_MILLIS = 250;

    static class Order {
        final String tradeId;
        final String symbol;
        final int price;
        final boolean buy;

        Order(String tradeId, String symbol, int price, boolean buy) {
            this.tradeId = tradeId;
            this.symbol = symbol;
            this.price = price;
            this.buy = buy;
        }

        @Override
        public String toString() {
            return tradeId + " " + (buy ? "BUY" : "SELL") + " " + symbol + " @" + price;
        }
    }

    static class OrderBook {
        private final BlockingQueue<Order> buyOrders =
                new PriorityBlockingQueue<>(10, Comparator.comparingInt((Order o) -> o.price).reversed());
        private final BlockingQueue<Order> sellOrders =
                new PriorityBlockingQueue<>(10, Comparator.comparingInt((Order o) -> o.price));

        void addOrder(Order order) {
            if (order.buy) {
                buyOrders.add(order);
            } else {
                sellOrders.add(order);
            }
        }

        /** Matches orders while the highest bid covers the lowest ask. */
        synchronized void processOrders() {
            while (!buyOrders.isEmpty() && !sellOrders.isEmpty()) {
                Order bestBid = buyOrders.peek();
                Order bestAsk = sellOrders.peek();
                if (bestBid.price >= bestAsk.price) {
                    System.out.println("  matched: " + buyOrders.poll() + " <--> " + sellOrders.poll());
                } else {
                    break;
                }
            }
            System.out.println("  open orders: buy=" + buyOrders.size() + ", sell=" + sellOrders.size());
        }
    }

    /** Publishes a bounded number of random price ticks. */
    static class StockPriceUpdater implements Runnable {
        private final Random random = new Random();

        @Override
        public void run() {
            for (int i = 1; i <= PRICE_TICKS; i++) {
                int price = 100 + random.nextInt(50);
                System.out.println("[ticker] tick " + i + ": price $" + price);
                try {
                    Thread.sleep(TICK_MILLIS);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt(); // restore the flag and stop
                    return;
                }
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        OrderBook book = new OrderBook();
        Thread ticker = new Thread(new StockPriceUpdater(), "price-ticker");
        ticker.start();

        Order[][] rounds = {
            {new Order("t1", "ACME", 150, true), new Order("t2", "ACME", 50, false)},
            {new Order("t3", "ACME", 150, true), new Order("t4", "ACME", 1500, false)},
            {new Order("t5", "ACME", 160, false), new Order("t6", "ACME", 1600, true)},
        };

        for (int round = 0; round < ROUNDS; round++) {
            System.out.println("round " + (round + 1));
            for (Order o : rounds[round]) {
                book.addOrder(o);
            }
            book.processOrders();
            Thread.sleep(ROUND_MILLIS);
        }

        ticker.join(); // wait for the ticker to finish its bounded run
        System.out.println("market closed");
    }
}
