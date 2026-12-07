package com.yunke.repository.db.dao;
 class NewPhraseryDao_Impl$13 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.NewPhraseryDao_Impl this$0;
    final synthetic java.util.List val$logs;

    NewPhraseryDao_Impl$13(com.yunke.repository.db.dao.NewPhraseryDao_Impl p1, java.util.List p2)
    {
        this.this$0 = p1;
        this.val$logs = p2;
        return;
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }

    public kotlin.Unit call()
    {
        com.yunke.repository.db.dao.NewPhraseryDao_Impl.e(this.this$0).beginTransaction();
        try {
            com.yunke.repository.db.dao.NewPhraseryDao_Impl.f(this.this$0).insert(this.val$logs);
            com.yunke.repository.db.dao.NewPhraseryDao_Impl.e(this.this$0).setTransactionSuccessful();
            com.yunke.repository.db.dao.NewPhraseryDao_Impl.e(this.this$0).endTransaction();
            return kotlin.Unit.INSTANCE;
        } catch (Throwable v0_3) {
            com.yunke.repository.db.dao.NewPhraseryDao_Impl.e(this.this$0).endTransaction();
            throw v0_3;
        }
    }
}
