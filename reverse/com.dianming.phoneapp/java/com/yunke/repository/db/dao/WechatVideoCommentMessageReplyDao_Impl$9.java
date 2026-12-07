package com.yunke.repository.db.dao;
 class WechatVideoCommentMessageReplyDao_Impl$9 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao_Impl this$0;
    final synthetic java.util.List val$messageIds;
    final synthetic int val$newStatus;

    WechatVideoCommentMessageReplyDao_Impl$9(com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao_Impl p1, java.util.List p2, int p3)
    {
        this.this$0 = p1;
        this.val$messageIds = p2;
        this.val$newStatus = p3;
        return;
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }

    public kotlin.Unit call()
    {
        Throwable v0_0 = androidx.room.util.StringUtil.newStringBuilder();
        v0_0.append("UPDATE wechat_video_comment_message_reply_table SET status = ");
        v0_0.append("?");
        v0_0.append(" WHERE id IN (");
        androidx.room.util.StringUtil.appendPlaceholders(v0_0, this.val$messageIds.size());
        v0_0.append(")");
        Throwable v0_2 = com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao_Impl.b(this.this$0).compileStatement(v0_0.toString());
        v0_2.bindLong(1, ((long) this.val$newStatus));
        androidx.room.RoomDatabase v1_8 = this.val$messageIds.iterator();
        int v2 = 2;
        while (v1_8.hasNext()) {
            String v3_3 = ((String) v1_8.next());
            if (v3_3 != null) {
                v0_2.bindString(v2, v3_3);
            } else {
                v0_2.bindNull(v2);
            }
            v2++;
        }
        com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao_Impl.b(this.this$0).beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao_Impl.b(this.this$0).setTransactionSuccessful();
            com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao_Impl.b(this.this$0).endTransaction();
            return kotlin.Unit.INSTANCE;
        } catch (Throwable v0_6) {
            com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao_Impl.b(this.this$0).endTransaction();
            throw v0_6;
        }
    }
}
