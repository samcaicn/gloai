package com.yunke.helper.provider;
public final class ExternalTaskProvider extends android.content.ContentProvider {
    public static final int b = 8;
    private final kotlin.Lazy a;

    static ExternalTaskProvider()
    {
        return;
    }

    public ExternalTaskProvider()
    {
        this.a = kotlin.LazyKt.lazy(com.yunke.helper.provider.ExternalTaskProvider$a.a);
        return;
    }

    private final com.yunke.helper.provider.ExternalTaskDispatcher a()
    {
        return ((com.yunke.helper.provider.ExternalTaskDispatcher) this.a.getValue());
    }

    public android.os.Bundle call(String p4, String p5, android.os.Bundle p6)
    {
        String v0_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "method");
        if (p6 == null) {
            v0_2 = 0;
        } else {
            v0_2 = p6.keySet();
        }
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("call() received → method=");
        v1_1.append(p4);
        v1_1.append(", arg=");
        v1_1.append(p5);
        v1_1.append(", extras=");
        v1_1.append(v0_2);
        com.yunke.util.j.c("ExternalTaskProvider", v1_1.toString());
        return this.a().c(p4, p6);
    }

    public int delete(android.net.Uri p1, String p2, String[] p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "uri");
        return 0;
    }

    public String getType(android.net.Uri p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "uri");
        return 0;
    }

    public android.net.Uri insert(android.net.Uri p1, android.content.ContentValues p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "uri");
        return 0;
    }

    public boolean onCreate()
    {
        return 1;
    }

    public android.database.Cursor query(android.net.Uri p1, String[] p2, String p3, String[] p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "uri");
        return 0;
    }

    public int update(android.net.Uri p1, android.content.ContentValues p2, String p3, String[] p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "uri");
        return 0;
    }
}
