package com.yunke.module_db.dao;
 class ReportStepRetryDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.module_db.dao.ReportStepRetryDao_Impl this$0;

    public ReportStepRetryDao_Impl$2(com.yunke.module_db.dao.ReportStepRetryDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE report_step_retry SET status = ?, retry_count = ?, last_error = ?, update_time = ? WHERE _id = ?";
    }
}
