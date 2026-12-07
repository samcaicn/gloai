package com.yunke.repository.db.dao;
 class TiktokVideoCommentMessageReplyDao_Impl$6 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl this$0;
    final synthetic long val$minutes;

    TiktokVideoCommentMessageReplyDao_Impl$6(com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl p1, long p2)
    {
        this.this$0 = p1;
        this.val$minutes = p2;
        return;
    }

    public Integer call()
    {
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl.d(this.this$0).acquire();
        v0_2.bindLong(1, this.val$minutes);
        com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl.b(this.this$0).beginTransaction();
        try {
            Throwable v1_2 = Integer.valueOf(v0_2.executeUpdateDelete());
            com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl.b(this.this$0).setTransactionSuccessful();
            com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl.b(this.this$0).endTransaction();
            com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl.d(this.this$0).release(v0_2);
            return v1_2;
        } catch (Throwable v1_3) {
            com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl.b(this.this$0).endTransaction();
            com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl.d(this.this$0).release(v0_2);
            throw v1_3;
        }
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }
}
