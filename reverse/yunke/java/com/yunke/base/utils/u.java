package com.yunke.base.utils;
public final class u {
    public static final com.yunke.base.utils.u a;

    static u()
    {
        com.yunke.base.utils.u.a = new com.yunke.base.utils.u();
        return;
    }

    private u()
    {
        return;
    }

    public final boolean a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "url");
        return kotlin.text.t.D(p2, "http", 0);
    }
}
