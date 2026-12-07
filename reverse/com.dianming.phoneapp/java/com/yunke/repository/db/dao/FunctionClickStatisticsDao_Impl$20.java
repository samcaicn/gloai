package com.yunke.repository.db.dao;
 class FunctionClickStatisticsDao_Impl$20 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl this$0;
    final synthetic long val$beforeTime;
    final synthetic String val$userId;

    FunctionClickStatisticsDao_Impl$20(com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl p1, long p2, String p4)
    {
        this.this$0 = p1;
        this.val$beforeTime = p2;
        this.val$userId = p4;
        return;
    }

    public Integer call()
    {
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.g(this.this$0).acquire();
        v0_2.bindLong(1, this.val$beforeTime);
        Throwable v1_6 = this.val$userId;
        if (v1_6 != null) {
            v0_2.bindString(2, v1_6);
        } else {
            v0_2.bindNull(2);
        }
        com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.b(this.this$0).beginTransaction();
        try {
            Throwable v1_3 = Integer.valueOf(v0_2.executeUpdateDelete());
            com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.b(this.this$0).setTransactionSuccessful();
            com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.b(this.this$0).endTransaction();
            com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.g(this.this$0).release(v0_2);
            return v1_3;
        } catch (Throwable v1_4) {
            com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.b(this.this$0).endTransaction();
            com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.g(this.this$0).release(v0_2);
            throw v1_4;
        }
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }
}
