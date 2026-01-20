package com.java.lambda;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class QueueDSA {
    public static void main(String[] args) {
        QueueDSA queueDSA = new QueueDSA();
        queueDSA.timeRequiredToBuy(new int[]{5, 1, 1 ,1}, 0);
        queueDSA.timeRequiredToBuy(new int[]{2, 3, 2}, 2);
        queueDSA.deckRevealedIncreasing(new int[]{17,13,11,2,3,5,7});
    }

    public int timeRequiredToBuy(int[] tickets, int k) {
        Queue<Integer> queue = new LinkedList<>();

        int time = 0;
        for (int i = 0; i < tickets.length; i++) {
            queue.add(i);
        }
        while (!queue.isEmpty()) {
            int index = queue.poll();
            if (tickets[index] > 0){
                tickets[index] = tickets[index] - 1;
                if (tickets[index] > 0) {
                    queue.add(index);
                }
                time ++;
                if (tickets[k] == 0) return time+1;
            }
        }
        return 0;
    }
    public int[] deckRevealedIncreasing(int[] deck) {
        Queue<Integer> queue = new LinkedList<>();
        Arrays.sort(deck);
        System.out.println(Arrays.toString(deck));
        for (int i = 0; i < deck.length; i++) {
            queue.add(i);
        }
        int[] result = new int[deck.length];
        int i=0;
        while (!queue.isEmpty() && queue.size() > 2) {
            int peekIndex = queue.poll();
            result[peekIndex] = deck[i++];
            int nextIndex = queue.poll();
            queue.add(nextIndex);
        }
        while (!queue.isEmpty()) {
            int peekIndex = queue.poll();
            result[peekIndex] = deck[i++];
        }
        return result;
    }
}
