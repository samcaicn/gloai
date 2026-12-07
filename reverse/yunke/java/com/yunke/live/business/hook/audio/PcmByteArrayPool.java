package com.yunke.live.business.hook.audio;
public final class PcmByteArrayPool {
    public static final com.yunke.live.business.hook.audio.PcmByteArrayPool INSTANCE = None;
    private static final int MAX_POOL_TOTAL = 48;
    private static final int MAX_SINGLE_BYTES = 262144;
    private static final java.util.HashMap free;
    private static final Object lock;
    private static int poolTotal;

    static PcmByteArrayPool()
    {
        com.yunke.live.business.hook.audio.PcmByteArrayPool.INSTANCE = new com.yunke.live.business.hook.audio.PcmByteArrayPool();
        com.yunke.live.business.hook.audio.PcmByteArrayPool.lock = new Object();
        com.yunke.live.business.hook.audio.PcmByteArrayPool.free = new java.util.HashMap();
        return;
    }

    private PcmByteArrayPool()
    {
        return;
    }

    private final byte[] obtain(int p5)
    {
        if (p5 != 0) {
            kotlin.l v0_2 = com.yunke.live.business.hook.audio.PcmByteArrayPool.free;
            Integer v1 = Integer.valueOf(p5);
            java.util.ArrayDeque v2_0 = v0_2.get(v1);
            if (v2_0 == null) {
                v2_0 = new java.util.ArrayDeque(4);
                v0_2.put(v1, v2_0);
            }
            kotlin.l v0_1 = ((byte[]) ((java.util.ArrayDeque) v2_0).pollFirst());
            if (v0_1 == null) {
                byte[] v4_0 = new byte[p5];
                return v4_0;
            } else {
                com.yunke.live.business.hook.audio.PcmByteArrayPool.poolTotal = (com.yunke.live.business.hook.audio.PcmByteArrayPool.poolTotal - 1);
                return v0_1;
            }
        } else {
            byte[] v4_2 = new byte[0];
            return v4_2;
        }
    }

    public final void recycle(byte[] p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "arr");
        int v4_2 = p5.length;
        if ((v4_2 != 0) && (v4_2 <= 262144)) {
            if (com.yunke.live.business.hook.audio.PcmByteArrayPool.poolTotal < 48) {
                java.util.HashMap v1_0 = com.yunke.live.business.hook.audio.PcmByteArrayPool.free;
                int v4_1 = Integer.valueOf(v4_2);
                java.util.ArrayDeque v2_0 = v1_0.get(v4_1);
                if (v2_0 == null) {
                    v2_0 = new java.util.ArrayDeque(4);
                    v1_0.put(v4_1, v2_0);
                }
                ((java.util.ArrayDeque) v2_0).addLast(p5);
                com.yunke.live.business.hook.audio.PcmByteArrayPool.poolTotal = (com.yunke.live.business.hook.audio.PcmByteArrayPool.poolTotal + 1);
                return;
            } else {
                return;
            }
        } else {
            return;
        }
    }

    public final byte[] takeRemaining(java.nio.ByteBuffer p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "buffer");
        int v0_1 = p3.remaining();
        byte[] v2_1 = this.obtain(v0_1);
        p3.get(v2_1, 0, v0_1);
        return v2_1;
    }
}
