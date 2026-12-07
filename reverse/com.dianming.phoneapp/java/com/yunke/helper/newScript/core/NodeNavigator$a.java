package com.yunke.helper.newScript.core;
final class NodeNavigator$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    int c;
    int d;
    int e;
    synthetic Object f;
    final synthetic com.yunke.helper.newScript.core.NodeNavigator g;
    int h;

    NodeNavigator$a(com.yunke.helper.newScript.core.NodeNavigator p1, kotlin.coroutines.Continuation p2)
    {
        this.g = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.f = p2;
        this.h = (this.h | -2147483648);
        return this.g.a(0, this);
    }
}
