package com.yunke.repository.db.dao;
 class TiktokReplyCommentHistoryDao_Impl$3 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.TiktokReplyCommentHistoryDao_Impl this$0;
    final synthetic com.yunke.repository.db.table.TiktokReplyCommentHistoryModel val$history;

    TiktokReplyCommentHistoryDao_Impl$3(com.yunke.repository.db.dao.TiktokReplyCommentHistoryDao_Impl p1, com.yunke.repository.db.table.TiktokReplyCommentHistoryModel p2)
    {
        this.this$0 = p1;
        this.val$history = p2;
        return;
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }

    public kotlin.Unit call()
    {
        com.yunke.repository.db.dao.TiktokReplyCommentHistoryDao_Impl.a(this.this$0).beginTransaction();
        try {
            com.yunke.repository.db.dao.TiktokReplyCommentHistoryDao_Impl.b(this.this$0).insert(this.val$history);
            com.yunke.repository.db.dao.TiktokReplyCommentHistoryDao_Impl.a(this.this$0).setTransactionSuccessful();
            com.yunke.repository.db.dao.TiktokReplyCommentHistoryDao_Impl.a(this.this$0).endTransaction();
            return kotlin.Unit.INSTANCE;
        } catch (Throwable v0_3) {
            com.yunke.repository.db.dao.TiktokReplyCommentHistoryDao_Impl.a(this.this$0).endTransaction();
            throw v0_3;
        }
    }
}
