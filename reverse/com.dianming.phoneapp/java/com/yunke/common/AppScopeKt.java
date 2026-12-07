package com.yunke.common;
public final class AppScopeKt {
    private static final kotlin.Lazy defaultScope$delegate;
    private static final kotlin.Lazy ioScope$delegate;
    private static final kotlin.Lazy mainScope$delegate;

    static AppScopeKt()
    {
        com.yunke.common.AppScopeKt.ioScope$delegate = kotlin.LazyKt.lazy(com.yunke.common.AppScopeKt$b.a);
        com.yunke.common.AppScopeKt.defaultScope$delegate = kotlin.LazyKt.lazy(com.yunke.common.AppScopeKt$a.a);
        com.yunke.common.AppScopeKt.mainScope$delegate = kotlin.LazyKt.lazy(com.yunke.common.AppScopeKt$c.a);
        return;
    }

    public static final kotlinx.coroutines.CoroutineScope getDefaultScope()
    {
        return ((kotlinx.coroutines.CoroutineScope) com.yunke.common.AppScopeKt.defaultScope$delegate.getValue());
    }

    public static final kotlinx.coroutines.CoroutineScope getIoScope()
    {
        return ((kotlinx.coroutines.CoroutineScope) com.yunke.common.AppScopeKt.ioScope$delegate.getValue());
    }

    public static final kotlinx.coroutines.CoroutineScope getMainScope()
    {
        return ((kotlinx.coroutines.CoroutineScope) com.yunke.common.AppScopeKt.mainScope$delegate.getValue());
    }
}
