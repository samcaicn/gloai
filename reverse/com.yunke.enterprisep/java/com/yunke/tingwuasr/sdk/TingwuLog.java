package com.yunke.tingwuasr.sdk;
public final class TingwuLog {
    public static final com.yunke.tingwuasr.sdk.TingwuLog INSTANCE;
    private static com.yunke.tingwuasr.sdk.TingwuLogCallback callback;

    public static TingwuLog()
    {
        com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE = new com.yunke.tingwuasr.sdk.TingwuLog();
        return;
    }

    private TingwuLog()
    {
        return;
    }

    public final void d(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "msg");
        com.yunke.tingwuasr.sdk.TingwuLogCallback v0_2 = com.yunke.tingwuasr.sdk.TingwuLog.callback;
        if (v0_2 != null) {
            v0_2.d(p2, p3);
        }
        return;
    }

    public final void e(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "msg");
        com.yunke.tingwuasr.sdk.TingwuLogCallback v0_2 = com.yunke.tingwuasr.sdk.TingwuLog.callback;
        if (v0_2 != null) {
            v0_2.e(p2, p3);
        }
        return;
    }

    public final void e(String p2, String p3, Throwable p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "msg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "tr");
        com.yunke.tingwuasr.sdk.TingwuLogCallback v0_3 = com.yunke.tingwuasr.sdk.TingwuLog.callback;
        if (v0_3 != null) {
            v0_3.e(p2, p3, p4);
        }
        return;
    }

    public final com.yunke.tingwuasr.sdk.TingwuLogCallback getCallback()
    {
        return com.yunke.tingwuasr.sdk.TingwuLog.callback;
    }

    public final void i(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "msg");
        com.yunke.tingwuasr.sdk.TingwuLogCallback v0_2 = com.yunke.tingwuasr.sdk.TingwuLog.callback;
        if (v0_2 != null) {
            v0_2.i(p2, p3);
        }
        return;
    }

    public final void setCallback(com.yunke.tingwuasr.sdk.TingwuLogCallback p1)
    {
        com.yunke.tingwuasr.sdk.TingwuLog.callback = p1;
        return;
    }

    public final void v(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "msg");
        com.yunke.tingwuasr.sdk.TingwuLogCallback v0_2 = com.yunke.tingwuasr.sdk.TingwuLog.callback;
        if (v0_2 != null) {
            v0_2.v(p2, p3);
        }
        return;
    }

    public final void w(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "msg");
        com.yunke.tingwuasr.sdk.TingwuLogCallback v0_2 = com.yunke.tingwuasr.sdk.TingwuLog.callback;
        if (v0_2 != null) {
            v0_2.w(p2, p3);
        }
        return;
    }
}
