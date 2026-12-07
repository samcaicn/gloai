package com.yunke.repository.db.dao;
 class NewPhraseryDao_Impl$17 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.NewPhraseryDao_Impl this$0;
    final synthetic String val$userId;

    NewPhraseryDao_Impl$17(com.yunke.repository.db.dao.NewPhraseryDao_Impl p1, String p2)
    {
        this.this$0 = p1;
        this.val$userId = p2;
        return;
    }

    public Integer call()
    {
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = com.yunke.repository.db.dao.NewPhraseryDao_Impl.k(this.this$0).acquire();
        Throwable v1_5 = this.val$userId;
        if (v1_5 != null) {
            v0_2.bindString(1, v1_5);
        } else {
            v0_2.bindNull(1);
        }
        com.yunke.repository.db.dao.NewPhraseryDao_Impl.e(this.this$0).beginTransaction();
        try {
            Throwable v1_3 = Integer.valueOf(v0_2.executeUpdateDelete());
            com.yunke.repository.db.dao.NewPhraseryDao_Impl.e(this.this$0).setTransactionSuccessful();
            com.yunke.repository.db.dao.NewPhraseryDao_Impl.e(this.this$0).endTransaction();
            com.yunke.repository.db.dao.NewPhraseryDao_Impl.k(this.this$0).release(v0_2);
            return v1_3;
        } catch (Throwable v1_4) {
            com.yunke.repository.db.dao.NewPhraseryDao_Impl.e(this.this$0).endTransaction();
            com.yunke.repository.db.dao.NewPhraseryDao_Impl.k(this.this$0).release(v0_2);
            throw v1_4;
        }
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }
}
