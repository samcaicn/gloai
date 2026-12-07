package com.yunke.module_auxiliary.util;
final class ContactsDataSource$getLastCallLog$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    synthetic Object result;
    final synthetic com.yunke.module_auxiliary.util.ContactsDataSource this$0;

    public ContactsDataSource$getLastCallLog$1(com.yunke.module_auxiliary.util.ContactsDataSource p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return this.this$0.getLastCallLog(0, this);
    }
}
