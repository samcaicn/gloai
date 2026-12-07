package com.yunke.helper.compose.components;
final class PagingComponentsKt$b$b$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    final synthetic com.yunke.helper.compose.components.PagingComponentsKt$b$b c;
    int d;

    PagingComponentsKt$b$b$a(com.yunke.helper.compose.components.PagingComponentsKt$b$b p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.d = (this.d | -2147483648);
        return this.c.a(0, this);
    }
}
