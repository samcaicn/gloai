package com.yunke.helper.ui.newMain.repository;
final class HomeRecommendPagingSource$load$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    int b;
    synthetic Object c;
    final synthetic com.yunke.helper.ui.newMain.repository.HomeRecommendPagingSource d;
    int e;

    HomeRecommendPagingSource$load$1(com.yunke.helper.ui.newMain.repository.HomeRecommendPagingSource p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return this.d.load(0, this);
    }
}
