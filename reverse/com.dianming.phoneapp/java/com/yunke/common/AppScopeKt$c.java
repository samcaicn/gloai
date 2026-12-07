package com.yunke.common;
final class AppScopeKt$c extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    public static final com.yunke.common.AppScopeKt$c a;

    static AppScopeKt$c()
    {
        com.yunke.common.AppScopeKt$c.a = new com.yunke.common.AppScopeKt$c();
        return;
    }

    AppScopeKt$c()
    {
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }

    public final kotlinx.coroutines.CoroutineScope invoke()
    {
        return kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0).plus(kotlinx.coroutines.Dispatchers.getMain()));
    }
}
