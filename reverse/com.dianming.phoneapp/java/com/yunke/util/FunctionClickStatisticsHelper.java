package com.yunke.util;
public final class FunctionClickStatisticsHelper {
    public static final com.yunke.util.FunctionClickStatisticsHelper a;

    static FunctionClickStatisticsHelper()
    {
        com.yunke.util.FunctionClickStatisticsHelper.a = new com.yunke.util.FunctionClickStatisticsHelper();
        return;
    }

    private FunctionClickStatisticsHelper()
    {
        return;
    }

    public static final synthetic com.yunke.repository.db.dao.FunctionClickStatisticsDao a(com.yunke.util.FunctionClickStatisticsHelper p0, android.content.Context p1)
    {
        return p0.e(p1);
    }

    public static final void b(android.content.Context p9, long p10, String p12, com.yunke.util.FunctionClickStatisticsHelper$IntCallback p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "callback");
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.util.FunctionClickStatisticsHelper$a(p9, p10, p12, p13, 0), 3, 0);
        return;
    }

    public static final void c(android.content.Context p7, com.yunke.util.FunctionClickStatisticsHelper$ListCallback p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "callback");
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.util.FunctionClickStatisticsHelper$b(p7, p8, 0), 3, 0);
        return;
    }

    public static final String d()
    {
        String v0_2 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(new java.util.Date());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "SimpleDateFormat(\"yyyy-M…Default()).format(Date())");
        return v0_2;
    }

    private final com.yunke.repository.db.dao.FunctionClickStatisticsDao e(android.content.Context p2)
    {
        return com.yunke.repository.db.AppDB.Companion.get(p2).getFunctionClickStatisticsDao();
    }

    public static final void g(android.content.Context p9, long p10, String p12, com.yunke.util.FunctionClickStatisticsHelper$IntCallback p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "callback");
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.util.FunctionClickStatisticsHelper$d(p9, p10, p12, p13, 0), 3, 0);
        return;
    }

    public static final void h(android.content.Context p9, int p10, String p11, String p12, com.yunke.util.FunctionClickStatisticsHelper$Callback p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "functionKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "callback");
        com.yunke.util.FunctionClickStatisticsHelper.j(p9, p10, p11, 0, p12, p13, 8, 0);
        return;
    }

    public static final void i(android.content.Context p8, int p9, String p10, String p11, String p12, com.yunke.util.FunctionClickStatisticsHelper$Callback p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "functionKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "callback");
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.util.FunctionClickStatisticsHelper$e(p11, p8, p9, p10, p12, p13, 0), 3, 0);
        return;
    }

    public static synthetic void j(android.content.Context p6, int p7, String p8, String p9, String p10, com.yunke.util.FunctionClickStatisticsHelper$Callback p11, int p12, Object p13)
    {
        if ((p12 & 8) != 0) {
            p9 = 0;
        }
        com.yunke.util.FunctionClickStatisticsHelper.i(p6, p7, p8, p9, p10, p11);
        return;
    }

    public static final void k(android.content.Context p7, com.yunke.repository.db.table.FunctionClickStatisticsModel p8, com.yunke.util.FunctionClickStatisticsHelper$Callback p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "callback");
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.util.FunctionClickStatisticsHelper$f(p7, p8, p9, 0), 3, 0);
        return;
    }

    public static final void l(android.content.Context p8, int p9, int p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "userId");
        String v0_4 = new StringBuilder();
        v0_4.append("---pushFunctionResult--key--");
        v0_4.append(p9);
        v0_4.append("--type--");
        v0_4.append(p10);
        com.yunke.util.j.d(v0_4.toString());
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.util.FunctionClickStatisticsHelper$g(p8, p11, p9, p10, 0), 3, 0);
        return;
    }

    public static final void m(android.content.Context p7, int p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "userId");
        int v0_5 = new StringBuilder();
        v0_5.append("---pushScriptLibraryResult----type--");
        v0_5.append(p8);
        com.yunke.util.j.d(v0_5.toString());
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.util.FunctionClickStatisticsHelper$h(p7, p9, p8, 0), 3, 0);
        return;
    }

    public static final void n(android.content.Context p8, int p9, String p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "functionKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "userId");
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.util.FunctionClickStatisticsHelper$i(p9, p10, p8, p11, 0), 3, 0);
        return;
    }

    public static final com.yunke.common.net.request.UsageStatsBody r(com.yunke.repository.db.table.FunctionClickStatisticsModel p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "model");
        return new com.yunke.common.net.request.UsageStatsBody(p10.getRecordDate(), p10.getClickType(), p10.getFunctionKey(), p10.getClickCount(), (p10.getTaskOnCancel() + (p10.getTaskOnSuccess() + p10.getTaskOnError())), p10.getTaskOnCancel(), p10.getTaskOnSuccess(), p10.getTaskOnError());
    }

    public static final java.util.List s(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "models");
        java.util.ArrayList v0_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p2, 10));
        java.util.Iterator v2_1 = p2.iterator();
        while (v2_1.hasNext()) {
            v0_2.add(com.yunke.util.FunctionClickStatisticsHelper.r(((com.yunke.repository.db.table.FunctionClickStatisticsModel) v2_1.next())));
        }
        return v0_2;
    }

    public final Object f(android.content.Context p4, Integer p5, String p6, kotlin.coroutines.Continuation p7)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.util.FunctionClickStatisticsHelper$c(p4, p5, p6, 0), p7);
    }

    public final Object o(android.content.Context p8, int p9, String p10, String p11, kotlin.coroutines.Continuation p12)
    {
        kotlin.Unit v8_1 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.util.FunctionClickStatisticsHelper$j(p9, p10, p8, p11, 0), p12);
        if (v8_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v8_1;
        }
    }

    public final Object p(android.content.Context p8, int p9, String p10, String p11, kotlin.coroutines.Continuation p12)
    {
        kotlin.Unit v8_1 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.util.FunctionClickStatisticsHelper$k(p9, p10, p8, p11, 0), p12);
        if (v8_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v8_1;
        }
    }

    public final Object q(android.content.Context p8, int p9, String p10, String p11, kotlin.coroutines.Continuation p12)
    {
        kotlin.Unit v8_1 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.util.FunctionClickStatisticsHelper$l(p9, p10, p8, p11, 0), p12);
        if (v8_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v8_1;
        }
    }
}
