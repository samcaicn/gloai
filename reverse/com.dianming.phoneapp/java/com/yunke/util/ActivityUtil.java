package com.yunke.util;
public final class ActivityUtil {
    public static final com.yunke.util.ActivityUtil a;

    static ActivityUtil()
    {
        com.yunke.util.ActivityUtil.a = new com.yunke.util.ActivityUtil();
        return;
    }

    private ActivityUtil()
    {
        return;
    }

    public final void a(android.content.Context p2, android.content.Intent p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "intent");
        if (!(p2 instanceof android.app.Activity)) {
            p3.addFlags(268435456);
        }
        p2.startActivity(p3);
        return;
    }
}
