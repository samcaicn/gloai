package com.yunke.live.business.avsync;
final class AvSyncLog$writeEvent$detail$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    public static final com.yunke.live.business.avsync.AvSyncLog$writeEvent$detail$1 INSTANCE;

    static AvSyncLog$writeEvent$detail$1()
    {
        com.yunke.live.business.avsync.AvSyncLog$writeEvent$detail$1.INSTANCE = new com.yunke.live.business.avsync.AvSyncLog$writeEvent$detail$1();
        return;
    }

    public AvSyncLog$writeEvent$detail$1()
    {
        super(1);
        return;
    }

    public final CharSequence invoke(kotlin.Pair p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        String v1_3 = p2.getFirst();
        String v2_1 = p2.getSecond();
        if (v2_1 == null) {
            v2_1 = "-";
        }
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append(v1_3);
        v0_1.append("=");
        v0_1.append(v2_1);
        return v0_1.toString();
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.Pair) p1));
    }
}
