package com.yunke.repository.db.dao;
 class FunctionClickStatisticsDao_Impl$5 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl this$0;

    FunctionClickStatisticsDao_Impl$5(com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE function_click_statistics_table SET taskOnSuccess = taskOnSuccess + 1, updateTime = ? WHERE clickType = ? AND functionKey = ? AND recordDate = date(\'now\', \'localtime\') AND userId = ?";
    }
}
