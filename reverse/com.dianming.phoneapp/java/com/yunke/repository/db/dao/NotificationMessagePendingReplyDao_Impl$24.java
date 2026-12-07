package com.yunke.repository.db.dao;
 class NotificationMessagePendingReplyDao_Impl$24 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl this$0;
    final synthetic java.util.List val$ids;

    NotificationMessagePendingReplyDao_Impl$24(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl p1, java.util.List p2)
    {
        this.this$0 = p1;
        this.val$ids = p2;
        return;
    }

    public Integer call()
    {
        Throwable v0_0 = androidx.room.util.StringUtil.newStringBuilder();
        v0_0.append("DELETE FROM notification_message_pending_reply_table WHERE id in (");
        androidx.room.util.StringUtil.appendPlaceholders(v0_0, this.val$ids.size());
        v0_0.append(")");
        Throwable v0_2 = com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0).compileStatement(v0_0.toString());
        androidx.room.RoomDatabase v1_3 = this.val$ids.iterator();
        int v3 = 1;
        while (v1_3.hasNext()) {
            v0_2.bindLong(v3, ((long) ((Integer) v1_3.next()).intValue()));
            v3++;
        }
        com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0).beginTransaction();
        try {
            Throwable v0_4 = Integer.valueOf(v0_2.executeUpdateDelete());
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0).setTransactionSuccessful();
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0).endTransaction();
            return v0_4;
        } catch (Throwable v0_5) {
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao_Impl.b(this.this$0).endTransaction();
            throw v0_5;
        }
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }
}
