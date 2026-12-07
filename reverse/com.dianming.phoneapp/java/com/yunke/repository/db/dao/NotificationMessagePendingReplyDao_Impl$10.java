package com.yunke.repository.db.dao;
 class NotificationMessagePendingReplyDao_Impl$10 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl this$0;
    final synthetic java.util.List val$models;

    NotificationMessagePendingReplyDao_Impl$10(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl p1, java.util.List p2)
    {
        this.this$0 = p1;
        this.val$models = p2;
        return;
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }

    public java.util.List call()
    {
        com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0).beginTransaction();
        try {
            Throwable v0_5 = com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.c(this.this$0).insertAndReturnIdsList(this.val$models);
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0).setTransactionSuccessful();
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0).endTransaction();
            return v0_5;
        } catch (Throwable v0_1) {
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0).endTransaction();
            throw v0_1;
        }
    }
}
