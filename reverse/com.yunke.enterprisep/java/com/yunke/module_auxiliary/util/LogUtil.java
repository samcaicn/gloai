package com.yunke.module_auxiliary.util;
public final class LogUtil {
    public static final com.yunke.module_auxiliary.util.LogUtil INSTANCE = None;
    private static final String TAG = "LogUtil";
    private static final boolean isDebug = True;

    public static LogUtil()
    {
        com.yunke.module_auxiliary.util.LogUtil.INSTANCE = new com.yunke.module_auxiliary.util.LogUtil();
        return;
    }

    private LogUtil()
    {
        return;
    }

    public static final void e(String p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "msg");
        return;
    }

    public static final void i(String p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "msg");
        return;
    }

    public static final void w(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "msg");
        StringBuilder v0_3 = new StringBuilder("[");
        v0_3.append(p2);
        v0_3.append("] ");
        v0_3.append(p3);
        com.elvishew.xlog.XLog$Log.i("LogUtil", v0_3.toString());
        return;
    }
}
