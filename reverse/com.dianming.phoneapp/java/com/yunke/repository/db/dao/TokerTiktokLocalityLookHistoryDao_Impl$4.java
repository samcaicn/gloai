package com.yunke.repository.db.dao;
 class TokerTiktokLocalityLookHistoryDao_Impl$4 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.TokerTiktokLocalityLookHistoryDao_Impl this$0;
    final synthetic java.util.List val$entities;

    TokerTiktokLocalityLookHistoryDao_Impl$4(com.yunke.repository.db.dao.TokerTiktokLocalityLookHistoryDao_Impl p1, java.util.List p2)
    {
        this.this$0 = p1;
        this.val$entities = p2;
        return;
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }

    public kotlin.Unit call()
    {
        com.yunke.repository.db.dao.TokerTiktokLocalityLookHistoryDao_Impl.a(this.this$0).beginTransaction();
        try {
            com.yunke.repository.db.dao.TokerTiktokLocalityLookHistoryDao_Impl.b(this.this$0).insert(this.val$entities);
            com.yunke.repository.db.dao.TokerTiktokLocalityLookHistoryDao_Impl.a(this.this$0).setTransactionSuccessful();
            com.yunke.repository.db.dao.TokerTiktokLocalityLookHistoryDao_Impl.a(this.this$0).endTransaction();
            return kotlin.Unit.INSTANCE;
        } catch (Throwable v0_3) {
            com.yunke.repository.db.dao.TokerTiktokLocalityLookHistoryDao_Impl.a(this.this$0).endTransaction();
            throw v0_3;
        }
    }
}
