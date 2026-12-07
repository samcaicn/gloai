package com.yunke.helper.provider;
public final class ExternalTaskDispatcher$Companion {

    private ExternalTaskDispatcher$Companion()
    {
        return;
    }

    public synthetic ExternalTaskDispatcher$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static final synthetic boolean a(com.yunke.helper.provider.ExternalTaskDispatcher$Companion p0, String p1)
    {
        return p0.b(p1);
    }

    private final declared_synchronized boolean b(String p9)
    {
        Object v0_0 = android.os.SystemClock.elapsedRealtime();
        long v2_8 = com.yunke.helper.provider.ExternalTaskDispatcher.a().entrySet().iterator();
        while (v2_8.hasNext()) {
            long v3_2 = ((java.util.Map$Entry) v2_8.next()).getValue();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "iterator.next().value");
            if ((v0_0 - ((Number) v3_2).longValue()) > 2000) {
                v2_8.remove();
            }
        }
        long v2_2 = ((Long) com.yunke.helper.provider.ExternalTaskDispatcher.a().get(p9));
        if ((v2_2 == 0) || ((v0_0 - v2_2.longValue()) > 2000)) {
            com.yunke.helper.provider.ExternalTaskDispatcher.a().put(p9, Long.valueOf(v0_0));
            if (com.yunke.helper.provider.ExternalTaskDispatcher.a().size() > 100) {
                int v9_3 = com.yunke.helper.provider.ExternalTaskDispatcher.a();
                Object v0_4 = com.yunke.helper.provider.ExternalTaskDispatcher.a().keySet();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "recentSubmitCalls.keys");
                v9_3.remove(kotlin.collections.CollectionsKt.first(v0_4));
            }
            return 0;
        } else {
            return 1;
        }
    }
}
