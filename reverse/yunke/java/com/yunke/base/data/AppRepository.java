package com.yunke.base.data;
public final class AppRepository {
    public final kotlin.c a;

    public AppRepository()
    {
        this.a = kotlin.d.a(com.yunke.base.data.AppRepository$appApi$2.INSTANCE);
        return;
    }

    public static final synthetic com.yunke.base.data.a a(com.yunke.base.data.AppRepository p0)
    {
        return p0.b();
    }

    public final com.yunke.base.data.a b()
    {
        return ((com.yunke.base.data.a) this.a.getValue());
    }

    public final Object c(kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.base.data.AppRepository$getSTSCredentials$2(this, 0), p4);
    }
}
