package com.yunke.repository.db.dao;
final class FunctionClickStatisticsDao$incrementClickCount$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    synthetic Object result;

    FunctionClickStatisticsDao$incrementClickCount$1(kotlin.coroutines.Continuation p1)
    {
        super(p1);
        return;
    }

    public final Object invokeSuspend(Object p8)
    {
        this.result = p8;
        this.label = (this.label | -2147483648);
        return com.yunke.repository.db.dao.FunctionClickStatisticsDao$DefaultImpls.incrementClickCount(0, 0, 0, 0, 0, this);
    }
}
