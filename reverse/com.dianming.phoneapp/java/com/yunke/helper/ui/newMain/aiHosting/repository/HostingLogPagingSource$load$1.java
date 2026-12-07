package com.yunke.helper.ui.newMain.aiHosting.repository;
final class HostingLogPagingSource$load$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    int c;
    int d;
    synthetic Object e;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.repository.HostingLogPagingSource f;
    int g;

    HostingLogPagingSource$load$1(com.yunke.helper.ui.newMain.aiHosting.repository.HostingLogPagingSource p1, kotlin.coroutines.Continuation p2)
    {
        this.f = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.e = p2;
        this.g = (this.g | -2147483648);
        return this.f.load(0, this);
    }
}
