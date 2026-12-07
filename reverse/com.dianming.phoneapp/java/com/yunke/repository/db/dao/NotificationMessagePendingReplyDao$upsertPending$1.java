package com.yunke.repository.db.dao;
final class NotificationMessagePendingReplyDao$upsertPending$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    boolean Z$0;
    boolean Z$1;
    int label;
    synthetic Object result;

    NotificationMessagePendingReplyDao$upsertPending$1(kotlin.coroutines.Continuation p1)
    {
        super(p1);
        return;
    }

    public final Object invokeSuspend(Object p11)
    {
        this.result = p11;
        this.label = (this.label | -2147483648);
        return com.yunke.repository.db.dao.NotificationMessagePendingReplyDao$DefaultImpls.upsertPending(0, 0, 0, 0, 0, 0, 0, 0, 0, this);
    }
}
