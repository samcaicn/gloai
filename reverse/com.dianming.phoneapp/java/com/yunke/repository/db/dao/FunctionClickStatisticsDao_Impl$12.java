package com.yunke.repository.db.dao;
 class FunctionClickStatisticsDao_Impl$12 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl this$0;
    final synthetic com.yunke.repository.db.table.FunctionClickStatisticsModel val$model;

    FunctionClickStatisticsDao_Impl$12(com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl p1, com.yunke.repository.db.table.FunctionClickStatisticsModel p2)
    {
        this.this$0 = p1;
        this.val$model = p2;
        return;
    }

    public Long call()
    {
        com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.b(this.this$0).beginTransaction();
        try {
            Throwable v0_6 = com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.d(this.this$0).insertAndReturnId(this.val$model);
            com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.b(this.this$0).setTransactionSuccessful();
            Throwable v0_1 = Long.valueOf(v0_6);
            com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.b(this.this$0).endTransaction();
            return v0_1;
        } catch (Throwable v0_3) {
            com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.b(this.this$0).endTransaction();
            throw v0_3;
        }
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }
}
