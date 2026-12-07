package com.yunke.repository.db.dao;
 class FunctionClickStatisticsDao_Impl$19 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl this$0;
    final synthetic long val$beforeTime;
    final synthetic int val$clickType;
    final synthetic String val$functionKey;
    final synthetic String val$recordDate;
    final synthetic String val$userId;

    FunctionClickStatisticsDao_Impl$19(com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl p1, int p2, String p3, String p4, long p5, String p7)
    {
        this.this$0 = p1;
        this.val$clickType = p2;
        this.val$functionKey = p3;
        this.val$recordDate = p4;
        this.val$beforeTime = p5;
        this.val$userId = p7;
        return;
    }

    public Integer call()
    {
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.f(this.this$0).acquire();
        v0_2.bindLong(1, ((long) this.val$clickType));
        Throwable v1_10 = this.val$functionKey;
        if (v1_10 != null) {
            v0_2.bindString(2, v1_10);
        } else {
            v0_2.bindNull(2);
        }
        Throwable v1_0 = this.val$recordDate;
        if (v1_0 != null) {
            v0_2.bindString(3, v1_0);
        } else {
            v0_2.bindNull(3);
        }
        v0_2.bindLong(4, this.val$beforeTime);
        Throwable v1_2 = this.val$userId;
        if (v1_2 != null) {
            v0_2.bindString(5, v1_2);
        } else {
            v0_2.bindNull(5);
        }
        com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.b(this.this$0).beginTransaction();
        try {
            Throwable v1_6 = Integer.valueOf(v0_2.executeUpdateDelete());
            com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.b(this.this$0).setTransactionSuccessful();
            com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.b(this.this$0).endTransaction();
            com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.f(this.this$0).release(v0_2);
            return v1_6;
        } catch (Throwable v1_7) {
            com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.b(this.this$0).endTransaction();
            com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.f(this.this$0).release(v0_2);
            throw v1_7;
        }
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }
}
