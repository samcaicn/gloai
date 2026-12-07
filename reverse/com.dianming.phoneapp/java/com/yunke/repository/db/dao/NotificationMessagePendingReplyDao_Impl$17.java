package com.yunke.repository.db.dao;
 class NotificationMessagePendingReplyDao_Impl$17 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl this$0;
    final synthetic boolean val$isCloneApp;
    final synthetic boolean val$isMatch;
    final synthetic long val$now;
    final synthetic String val$senderName;
    final synthetic String val$userId;

    NotificationMessagePendingReplyDao_Impl$17(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl p1, long p2, boolean p4, String p5, String p6, boolean p7)
    {
        this.this$0 = p1;
        this.val$now = p2;
        this.val$isMatch = p4;
        this.val$userId = p5;
        this.val$senderName = p6;
        this.val$isCloneApp = p7;
        return;
    }

    public Integer call()
    {
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.e(this.this$0).acquire();
        v0_2.bindLong(1, this.val$now);
        v0_2.bindLong(2, ((long) this.val$isMatch));
        Throwable v1_0 = this.val$userId;
        if (v1_0 != null) {
            v0_2.bindString(3, v1_0);
        } else {
            v0_2.bindNull(3);
        }
        Throwable v1_1 = this.val$senderName;
        if (v1_1 != null) {
            v0_2.bindString(4, v1_1);
        } else {
            v0_2.bindNull(4);
        }
        v0_2.bindLong(5, ((long) this.val$isCloneApp));
        com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0).beginTransaction();
        try {
            Throwable v1_7 = Integer.valueOf(v0_2.executeUpdateDelete());
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0).setTransactionSuccessful();
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0).endTransaction();
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.e(this.this$0).release(v0_2);
            return v1_7;
        } catch (Throwable v1_8) {
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0).endTransaction();
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.e(this.this$0).release(v0_2);
            throw v1_8;
        }
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }
}
