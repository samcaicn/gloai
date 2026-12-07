package com.yunke.repository.db.dao;
 class NewPhraseryDao_Impl$16 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.NewPhraseryDao_Impl this$0;
    final synthetic long val$before;
    final synthetic String val$userId;

    NewPhraseryDao_Impl$16(com.yunke.repository.db.dao.NewPhraseryDao_Impl p1, String p2, long p3)
    {
        this.this$0 = p1;
        this.val$userId = p2;
        this.val$before = p3;
        return;
    }

    public Integer call()
    {
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = com.yunke.repository.db.dao.NewPhraseryDao_Impl.l(this.this$0).acquire();
        Throwable v1_6 = this.val$userId;
        if (v1_6 != null) {
            v0_2.bindString(1, v1_6);
        } else {
            v0_2.bindNull(1);
        }
        v0_2.bindLong(2, this.val$before);
        com.yunke.repository.db.dao.NewPhraseryDao_Impl.e(this.this$0).beginTransaction();
        try {
            Throwable v1_4 = Integer.valueOf(v0_2.executeUpdateDelete());
            com.yunke.repository.db.dao.NewPhraseryDao_Impl.e(this.this$0).setTransactionSuccessful();
            com.yunke.repository.db.dao.NewPhraseryDao_Impl.e(this.this$0).endTransaction();
            com.yunke.repository.db.dao.NewPhraseryDao_Impl.l(this.this$0).release(v0_2);
            return v1_4;
        } catch (Throwable v1_5) {
            com.yunke.repository.db.dao.NewPhraseryDao_Impl.e(this.this$0).endTransaction();
            com.yunke.repository.db.dao.NewPhraseryDao_Impl.l(this.this$0).release(v0_2);
            throw v1_5;
        }
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }
}
