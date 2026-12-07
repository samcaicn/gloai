package com.yunke.repository.db.dao;
final class NewPhraseryDao$clearByUserId$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    synthetic Object result;

    NewPhraseryDao$clearByUserId$1(kotlin.coroutines.Continuation p1)
    {
        super(p1);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return com.yunke.repository.db.dao.NewPhraseryDao$DefaultImpls.clearByUserId(0, 0, this);
    }
}
