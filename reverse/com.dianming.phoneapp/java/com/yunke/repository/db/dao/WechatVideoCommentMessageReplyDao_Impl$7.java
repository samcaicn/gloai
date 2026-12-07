package com.yunke.repository.db.dao;
 class WechatVideoCommentMessageReplyDao_Impl$7 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao_Impl this$0;
    final synthetic String val$messageId;
    final synthetic int val$newStatus;

    WechatVideoCommentMessageReplyDao_Impl$7(com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao_Impl p1, int p2, String p3)
    {
        this.this$0 = p1;
        this.val$newStatus = p2;
        this.val$messageId = p3;
        return;
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }

    public kotlin.Unit call()
    {
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao_Impl.e(this.this$0).acquire();
        v0_2.bindLong(1, ((long) this.val$newStatus));
        Throwable v1_8 = this.val$messageId;
        if (v1_8 != null) {
            v0_2.bindString(2, v1_8);
        } else {
            v0_2.bindNull(2);
        }
        com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao_Impl.b(this.this$0).beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao_Impl.b(this.this$0).setTransactionSuccessful();
            com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao_Impl.b(this.this$0).endTransaction();
            com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao_Impl.e(this.this$0).release(v0_2);
            return kotlin.Unit.INSTANCE;
        } catch (Throwable v1_5) {
            com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao_Impl.b(this.this$0).endTransaction();
            com.yunke.repository.db.dao.WechatVideoCommentMessageReplyDao_Impl.e(this.this$0).release(v0_2);
            throw v1_5;
        }
    }
}
