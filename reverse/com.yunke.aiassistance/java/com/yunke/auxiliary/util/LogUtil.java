package com.yunke.auxiliary.util;
public final class LogUtil {
    public static final com.yunke.auxiliary.util.LogUtil INSTANCE;

    static LogUtil()
    {
        com.yunke.auxiliary.util.LogUtil.INSTANCE = new com.yunke.auxiliary.util.LogUtil();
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
        try {
            com.elvishew.xlog.XLog$Log.e(p1, p2);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            return;
        } catch (Object v1_3) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v1_3));
            return;
        }
    }

    public static final void i(String p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "msg");
        try {
            com.elvishew.xlog.XLog$Log.i(p1, p2);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            return;
        } catch (Object v1_3) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v1_3));
            return;
        }
    }

    public static final void w(String p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "msg");
        try {
            com.elvishew.xlog.XLog$Log.w(p1, p2);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            return;
        } catch (Object v1_3) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v1_3));
            return;
        }
    }
}
