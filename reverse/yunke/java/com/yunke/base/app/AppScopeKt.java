package com.yunke.base.app;
public abstract class AppScopeKt {
    public static final kotlin.c a;
    public static final kotlin.c b;
    public static final kotlin.c c;

    static AppScopeKt()
    {
        com.yunke.base.app.AppScopeKt.a = kotlin.d.a(com.yunke.base.app.AppScopeKt$ioScope$2.INSTANCE);
        com.yunke.base.app.AppScopeKt.b = kotlin.d.a(com.yunke.base.app.AppScopeKt$defaultScope$2.INSTANCE);
        com.yunke.base.app.AppScopeKt.c = kotlin.d.a(com.yunke.base.app.AppScopeKt$mainScope$2.INSTANCE);
        return;
    }

    public static final kotlinx.coroutines.m0 a()
    {
        return ((kotlinx.coroutines.m0) com.yunke.base.app.AppScopeKt.b.getValue());
    }

    public static final kotlinx.coroutines.m0 b()
    {
        return ((kotlinx.coroutines.m0) com.yunke.base.app.AppScopeKt.a.getValue());
    }

    public static final kotlinx.coroutines.m0 c()
    {
        return ((kotlinx.coroutines.m0) com.yunke.base.app.AppScopeKt.c.getValue());
    }
}
