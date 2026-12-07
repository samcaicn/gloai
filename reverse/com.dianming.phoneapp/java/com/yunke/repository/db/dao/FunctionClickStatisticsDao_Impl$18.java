package com.yunke.repository.db.dao;
 class FunctionClickStatisticsDao_Impl$18 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl this$0;
    final synthetic int val$clickType;
    final synthetic String val$functionKey;
    final synthetic String val$recordDate;
    final synthetic String val$userId;

    FunctionClickStatisticsDao_Impl$18(com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl p1, int p2, String p3, String p4, String p5)
    {
        this.this$0 = p1;
        this.val$clickType = p2;
        this.val$functionKey = p3;
        this.val$recordDate = p4;
        this.val$userId = p5;
        return;
    }

    public Integer call()
    {
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.e(this.this$0).acquire();
        v0_2.bindLong(1, ((long) this.val$clickType));
        Throwable v1_9 = this.val$functionKey;
        if (v1_9 != null) {
            v0_2.bindString(2, v1_9);
        } else {
            v0_2.bindNull(2);
        }
        Throwable v1_0 = this.val$recordDate;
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
            com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.e(this.this$0).release(v0_2);
            return v1_5;
        } catch (Throwable v1_6) {
            com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.b(this.this$0).endTransaction();
            com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.e(this.this$0).release(v0_2);
            throw v1_6;
        }
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }
}
