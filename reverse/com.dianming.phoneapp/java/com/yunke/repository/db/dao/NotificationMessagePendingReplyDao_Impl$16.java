package com.yunke.repository.db.dao;
 class NotificationMessagePendingReplyDao_Impl$16 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl this$0;
    final synthetic int val$id;
    final synthetic boolean val$isMatchKeyword;
    final synthetic long val$updateTime;

    NotificationMessagePendingReplyDao_Impl$16(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl p1, long p2, boolean p4, int p5)
    {
        this.this$0 = p1;
        this.val$updateTime = p2;
        this.val$isMatchKeyword = p4;
        this.val$id = p5;
        return;
    }

    public Integer call()
    {
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.i(this.this$0).acquire();
        v0_2.bindLong(1, this.val$updateTime);
        v0_2.bindLong(2, ((long) this.val$isMatchKeyword));
        v0_2.bindLong(3, ((long) this.val$id));
        com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0).beginTransaction();
        try {
            Throwable v1_5 = Integer.valueOf(v0_2.executeUpdateDelete());
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0).setTransactionSuccessful();
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0).endTransaction();
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.i(this.this$0).release(v0_2);
            return v1_5;
        } catch (Throwable v1_6) {
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0).endTransaction();
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.i(this.this$0).release(v0_2);
            throw v1_6;
        }
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }
}
