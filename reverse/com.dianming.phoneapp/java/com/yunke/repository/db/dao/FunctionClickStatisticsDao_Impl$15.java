package com.yunke.repository.db.dao;
 class FunctionClickStatisticsDao_Impl$15 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl this$0;
    final synthetic int val$clickType;
    final synthetic long val$currentTime;
    final synthetic String val$functionKey;
    final synthetic String val$userId;

    FunctionClickStatisticsDao_Impl$15(com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl p1, long p2, int p4, String p5, String p6)
    {
        this.this$0 = p1;
        this.val$currentTime = p2;
        this.val$clickType = p4;
        this.val$functionKey = p5;
        this.val$userId = p6;
        return;
    }

    public Integer call()
    {
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.k(this.this$0).acquire();
        v0_2.bindLong(1, this.val$currentTime);
        v0_2.bindLong(2, ((long) this.val$clickType));
        Throwable v1_0 = this.val$functionKey;
        if (v1_0 != null) {
            v0_2.bindString(3, v1_0);
        } else {
            v0_2.bindNull(3);
        }
        Throwable v1_1 = this.val$userId;
        if (v1_1 != null) {
            v0_2.bindString(4, v1_1);
        } else {
            v0_2.bindNull(4);
        }
        com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.b(this.this$0).beginTransaction();
        try {
            Throwable v1_5 = Integer.valueOf(v0_2.executeUpdateDelete());
            com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.b(this.this$0).setTransactionSuccessful();
            com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.b(this.this$0).endTransaction();
            com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.k(this.this$0).release(v0_2);
            return v1_5;
        } catch (Throwable v1_6) {
            com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.b(this.this$0).endTransaction();
            com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.k(this.this$0).release(v0_2);
            throw v1_6;
        }
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }
}
