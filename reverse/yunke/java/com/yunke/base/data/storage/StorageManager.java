package com.yunke.base.data.storage;
public final class StorageManager {
    public static final com.yunke.base.data.storage.StorageManager$Companion Companion;
    public final android.app.Application a;
    public final a0.a b;
    public final kotlin.c c;
    public final kotlin.c d;
    public final kotlin.c e;

    static StorageManager()
    {
        com.yunke.base.data.storage.StorageManager.Companion = new com.yunke.base.data.storage.StorageManager$Companion(0);
        return;
    }

    public StorageManager(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        this.a = p2;
        this.b = new a0.a();
        this.c = kotlin.d.a(new com.yunke.base.data.storage.StorageManager$_userAssociated$2(this));
        this.d = kotlin.d.a(new com.yunke.base.data.storage.StorageManager$_stable$2(this));
        this.e = kotlin.d.a(new com.yunke.base.data.storage.StorageManager$_common$2(this));
        return;
    }

    public static final synthetic android.app.Application a(com.yunke.base.data.storage.StorageManager p0)
    {
        return p0.a;
    }

    public static final synthetic a0.a b(com.yunke.base.data.storage.StorageManager p0)
    {
        return p0.b;
    }

    public final y.d c()
    {
        return this.d();
    }

    public final y.d d()
    {
        y.d v1_2 = this.e.getValue();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getValue(...)");
        return ((y.d) v1_2);
    }

    public final y.d e()
    {
        y.d v1_2 = this.d.getValue();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getValue(...)");
        return ((y.d) v1_2);
    }

    public final y.d f()
    {
        y.d v1_2 = this.c.getValue();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getValue(...)");
        return ((y.d) v1_2);
    }

    public final y.d g()
    {
        return this.e();
    }

    public final y.d h()
    {
        return this.f();
    }
}
