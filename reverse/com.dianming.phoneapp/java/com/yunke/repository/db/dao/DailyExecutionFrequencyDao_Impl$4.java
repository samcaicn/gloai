package com.yunke.repository.db.dao;
 class DailyExecutionFrequencyDao_Impl$4 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.DailyExecutionFrequencyDao_Impl this$0;

    DailyExecutionFrequencyDao_Impl$4(com.yunke.repository.db.dao.DailyExecutionFrequencyDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE daily_execution_frequency_table SET searchBatchCount = 0 where type = ?";
    }
}
