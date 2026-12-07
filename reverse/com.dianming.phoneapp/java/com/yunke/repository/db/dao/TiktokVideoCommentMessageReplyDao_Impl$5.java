package com.yunke.repository.db.dao;
 class TiktokVideoCommentMessageReplyDao_Impl$5 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl this$0;
    final synthetic com.yunke.repository.db.table.TiktokVideoCommentMessageReplyModel val$messageReply;

    TiktokVideoCommentMessageReplyDao_Impl$5(com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl p1, com.yunke.repository.db.table.TiktokVideoCommentMessageReplyModel p2)
    {
        this.this$0 = p1;
        this.val$messageReply = p2;
        return;
    }

    public Long call()
    {
        com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl.b(this.this$0).beginTransaction();
        try {
            Throwable v0_6 = com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl.c(this.this$0).insertAndReturnId(this.val$messageReply);
            com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl.b(this.this$0).setTransactionSuccessful();
            Throwable v0_1 = Long.valueOf(v0_6);
            com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl.b(this.this$0).endTransaction();
            return v0_1;
        } catch (Throwable v0_3) {
            com.yunke.repository.db.dao.TiktokVideoCommentMessageReplyDao_Impl.b(this.this$0).endTransaction();
            throw v0_3;
        }
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }
}
