package com.yunke.live.interaction.frequency;
public final class BarrageFrequencyController {
    public static final com.yunke.live.interaction.frequency.BarrageFrequencyController$Companion Companion;
    public final long a;
    public final int b;
    public final long c;
    public final java.util.concurrent.ConcurrentHashMap d;
    public final java.util.ArrayDeque e;
    public final Object f;

    static BarrageFrequencyController()
    {
        com.yunke.live.interaction.frequency.BarrageFrequencyController.Companion = new com.yunke.live.interaction.frequency.BarrageFrequencyController$Companion(0);
        return;
    }

    public BarrageFrequencyController()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public BarrageFrequencyController(long p1, int p3, long p4)
    {
        this.a = p1;
        this.b = p3;
        this.c = p4;
        this.d = new java.util.concurrent.ConcurrentHashMap();
        this.e = new java.util.ArrayDeque();
        this.f = new Object();
        return;
    }

    public synthetic BarrageFrequencyController(long p7, int p9, long p10, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 1) != 0) {
            p7 = 5000;
        }
        if ((p12 & 2) != 0) {
            p9 = 5;
        }
        if ((p12 & 4) != 0) {
            p10 = 10000;
        }
        this(p7, p9, p10);
        return;
    }

    public final boolean a(com.yunke.rpa.model.db.BarrageEntity p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "barrage");
        timber.log.Timber$b v0_1 = p9.getNickname();
        if (kotlin.text.StringsKt__StringsKt.W(v0_1)) {
            v0_1 = 0;
        }
        if (v0_1 == null) {
            v0_1 = p9.getUid();
            if (v0_1 == null) {
                v0_1 = "";
            }
        }
        Object[] v1_0 = System.currentTimeMillis();
        Long v9_4 = ((Long) this.d.get(v0_1));
        if (v9_4 == null) {
            v9_4 = Long.valueOf(0);
        }
        kotlin.l v3_2 = (v1_0 - v9_4.longValue());
        if (v3_2 < this.a) {
            int v8_9 = timber.log.Timber.a.v("BarrageFreq");
            Long v9_9 = new StringBuilder();
            v9_9.append("频率拦截(单用户): ");
            v9_9.append(v0_1);
            v9_9.append(" 距上次 ");
            v9_9.append(v3_2);
            v9_9.append("ms");
            timber.log.Timber$b v0_2 = new Object[0];
            v8_9.p(v9_9.toString(), v0_2);
            return 0;
        }
        while (!this.e.isEmpty()) {
            kotlin.l v3_6 = kotlin.collections.CollectionsKt___CollectionsKt.b0(this.e);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "first(...)");
            if ((v1_0 - ((Number) v3_6).longValue()) <= this.c) {
                break;
            }
            this.e.removeFirst();
        }
        if (this.e.size() < this.b) {
            this.e.addLast(Long.valueOf(v1_0));
            this.d.put(v0_1, Long.valueOf(v1_0));
            return 1;
        } else {
            timber.log.Timber$b v0_4 = timber.log.Timber.a.v("BarrageFreq");
            int v8_4 = this.e.size();
            Object[] v1_4 = new StringBuilder();
            v1_4.append("频率拦截(全局): 当前窗内已 ");
            v1_4.append(v8_4);
            v1_4.append(" 条");
            Object[] v1_5 = new Object[0];
            v0_4.p(v1_4.toString(), v1_5);
            return 0;
        }
    }

    public final void b()
    {
        this.d.clear();
        try {
            this.e.clear();
            return;
        } catch (Throwable v1_2) {
            throw v1_2;
        }
    }
}
