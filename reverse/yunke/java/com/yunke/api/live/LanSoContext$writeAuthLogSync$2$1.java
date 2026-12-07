package com.yunke.api.live;
final class LanSoContext$writeAuthLogSync$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    public static final com.yunke.api.live.LanSoContext$writeAuthLogSync$2$1 INSTANCE;

    static LanSoContext$writeAuthLogSync$2$1()
    {
        com.yunke.api.live.LanSoContext$writeAuthLogSync$2$1.INSTANCE = new com.yunke.api.live.LanSoContext$writeAuthLogSync$2$1();
        return;
    }

    public LanSoContext$writeAuthLogSync$2$1()
    {
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.l.a;
    }

    public final void invoke(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        Object[] v0_2 = new Object[0];
        timber.log.Timber.a.v("copyLanSo").k(p2, v0_2);
        return;
    }
}
