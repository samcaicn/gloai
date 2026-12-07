package com.yunke.live.business.hook.audio;
public final class SimLabAudioTap {
    public static final com.yunke.live.business.hook.audio.SimLabAudioTap INSTANCE = None;
    private static final int MAX_BUFFERED = 192000;
    private static final java.util.concurrent.ConcurrentLinkedQueue queue;
    private static long totalDequeued;
    private static long totalEnqueued;

    static SimLabAudioTap()
    {
        com.yunke.live.business.hook.audio.SimLabAudioTap.INSTANCE = new com.yunke.live.business.hook.audio.SimLabAudioTap();
        com.yunke.live.business.hook.audio.SimLabAudioTap.queue = new java.util.concurrent.ConcurrentLinkedQueue();
        return;
    }

    private SimLabAudioTap()
    {
        return;
    }

    public final long bufferedBytes()
    {
        return (com.yunke.live.business.hook.audio.SimLabAudioTap.totalEnqueued - com.yunke.live.business.hook.audio.SimLabAudioTap.totalDequeued);
    }

    public final void clear()
    {
        com.yunke.live.business.hook.audio.SimLabAudioTap.queue.clear();
        com.yunke.live.business.hook.audio.SimLabAudioTap.totalEnqueued = 0;
        com.yunke.live.business.hook.audio.SimLabAudioTap.totalDequeued = 0;
        return;
    }

    public final kotlin.Pair dequeue()
    {
        int v4_3 = ((kotlin.Pair) com.yunke.live.business.hook.audio.SimLabAudioTap.queue.poll());
        if (v4_3 != 0) {
            com.yunke.live.business.hook.audio.SimLabAudioTap.totalDequeued = (((Number) v4_3.getSecond()).longValue() + com.yunke.live.business.hook.audio.SimLabAudioTap.totalDequeued);
            return v4_3;
        } else {
            return 0;
        }
    }

    public final void enqueue(byte[] p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "pcm");
        if ((com.yunke.live.business.hook.audio.SimLabAudioTap.totalEnqueued - com.yunke.live.business.hook.audio.SimLabAudioTap.totalDequeued) <= 192000) {
            byte[] v5_1 = java.util.Arrays.copyOf(p5, p6);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "copyOf(...)");
            com.yunke.live.business.hook.audio.SimLabAudioTap.queue.offer(new kotlin.Pair(v5_1, Integer.valueOf(p6)));
            com.yunke.live.business.hook.audio.SimLabAudioTap.totalEnqueued = (com.yunke.live.business.hook.audio.SimLabAudioTap.totalEnqueued + ((long) p6));
            return;
        } else {
            return;
        }
    }
}
