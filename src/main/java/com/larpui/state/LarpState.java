package com.larpui.state;

import java.util.ArrayDeque;
import java.util.Deque;

public final class LarpState {
    private static final Deque<Long> LEFT_CLICKS = new ArrayDeque<>();
    private static boolean rightShiftDown;
    private static boolean rDown;
    private static boolean attackDown;

    private LarpState() {}

    public static void registerLeftClick() {
        long now = System.currentTimeMillis();
        LEFT_CLICKS.addLast(now);
        prune(now);
    }

    public static int getLeftCps() {
        long now = System.currentTimeMillis();
        prune(now);
        return LEFT_CLICKS.size();
    }

    private static void prune(long now) {
        while (!LEFT_CLICKS.isEmpty() && now - LEFT_CLICKS.peekFirst() > 1000L) {
            LEFT_CLICKS.removeFirst();
        }
    }

    public static boolean consumeRightShift(boolean down) {
        boolean consumed = down && !rightShiftDown;
        rightShiftDown = down;
        return consumed;
    }

    public static boolean consumeR(boolean down) {
        boolean consumed = down && !rDown;
        rDown = down;
        return consumed;
    }

    public static boolean consumeAttackPress(boolean down) {
        boolean pressed = down && !attackDown;
        attackDown = down;
        return pressed;
    }
}
