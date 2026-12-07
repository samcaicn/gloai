package com.yunke.auxiliary.util;
final class ContactsDataSource$getLastCallLog$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    synthetic Object result;
    final synthetic com.yunke.auxiliary.util.ContactsDataSource this$0;

    ContactsDataSource$getLastCallLog$1(com.yunke.auxiliary.util.ContactsDataSource p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.result = p3;
        this.label = (this.label | -2147483648);
        return this.this$0.getLastCallLog(0, ((kotlin.coroutines.Continuation) this));
    }
}
