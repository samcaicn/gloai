package com.yunke.common;
final class AppScopeKt$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    public static final com.yunke.common.AppScopeKt$a a;

    static AppScopeKt$a()
    {
        com.yunke.common.AppScopeKt$a.a = new com.yunke.common.AppScopeKt$a();
        return;
    }

    AppScopeKt$a()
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
        return kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0).plus(kotlinx.coroutines.Dispatchers.getDefault()));
    }
}
