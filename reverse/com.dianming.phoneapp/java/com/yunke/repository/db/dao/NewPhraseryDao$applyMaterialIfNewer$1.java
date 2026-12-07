package com.yunke.repository.db.dao;
final class NewPhraseryDao$applyMaterialIfNewer$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    synthetic Object result;

    NewPhraseryDao$applyMaterialIfNewer$1(kotlin.coroutines.Continuation p1)
    {
        super(p1);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return com.yunke.repository.db.dao.NewPhraseryDao$DefaultImpls.applyMaterialIfNewer(0, 0, 0, this);
    }
}
