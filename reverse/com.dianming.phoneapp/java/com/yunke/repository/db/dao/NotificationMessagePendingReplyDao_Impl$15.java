package com.yunke.repository.db.dao;
 class NotificationMessagePendingReplyDao_Impl$15 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl this$0;
    final synthetic boolean val$isCloneApp;
    final synthetic String val$senderName;
    final synthetic long val$updateTime;
    final synthetic String val$userId;

    NotificationMessagePendingReplyDao_Impl$15(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl p1, long p2, String p4, String p5, boolean p6)
    {
        this.this$0 = p1;
        this.val$updateTime = p2;
        this.val$userId = p4;
        this.val$senderName = p5;
        this.val$isCloneApp = p6;
        return;
    }

    public Integer call()
    {
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.f(this.this$0).acquire();
        v0_2.bindLong(1, this.val$updateTime);
        Throwable v1_9 = this.val$userId;
        if (v1_9 != null) {
            v0_2.bindString(2, v1_9);
        } else {
            v0_2.bindNull(2);
        }
        Throwable v1_0 = this.val$senderName;
        if (v1_0 != null) {
            v0_2.bindString(3, v1_0);
        } else {
            v0_2.bindNull(3);
        }
        v0_2.bindLong(4, ((long) this.val$isCloneApp));
        com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0).beginTransaction();
        try {
            Throwable v1_6 = Integer.valueOf(v0_2.executeUpdateDelete());
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0).setTransactionSuccessful();
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0).endTransaction();
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.f(this.this$0).release(v0_2);
            return v1_6;
        } catch (Throwable v1_7) {
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0).endTransaction();
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.f(this.this$0).release(v0_2);
            throw v1_7;
        }
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }
}
