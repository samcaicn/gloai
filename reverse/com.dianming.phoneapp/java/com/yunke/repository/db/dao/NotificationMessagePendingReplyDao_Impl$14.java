package com.yunke.repository.db.dao;
 class NotificationMessagePendingReplyDao_Impl$14 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl this$0;
    final synthetic boolean val$isCloneApp;
    final synthetic String val$senderName;
    final synthetic String val$userId;

    NotificationMessagePendingReplyDao_Impl$14(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl p1, String p2, String p3, boolean p4)
    {
        this.this$0 = p1;
        this.val$userId = p2;
        this.val$senderName = p3;
        this.val$isCloneApp = p4;
        return;
    }

    public Integer call()
    {
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.h(this.this$0).acquire();
        Throwable v1_8 = this.val$userId;
        if (v1_8 != null) {
            v0_2.bindString(1, v1_8);
        } else {
            v0_2.bindNull(1);
        }
        Throwable v1_0 = this.val$senderName;
        if (v1_0 != null) {
            v0_2.bindString(2, v1_0);
        } else {
            v0_2.bindNull(2);
        }
        v0_2.bindLong(3, ((long) this.val$isCloneApp));
        com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0).beginTransaction();
        try {
            Throwable v1_6 = Integer.valueOf(v0_2.executeUpdateDelete());
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0).setTransactionSuccessful();
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0).endTransaction();
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.h(this.this$0).release(v0_2);
            return v1_6;
        } catch (Throwable v1_7) {
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0).endTransaction();
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.h(this.this$0).release(v0_2);
            throw v1_7;
        }
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }
}
