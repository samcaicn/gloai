package com.yunke.module_db.dao;
 class ReportStepRetryDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.module_db.dao.ReportStepRetryDao_Impl this$0;

    public ReportStepRetryDao_Impl$1(com.yunke.module_db.dao.ReportStepRetryDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p3, com.yunke.module_db.bean.ReportStepRetryRecord p4)
    {
        p3.bindLong(1, p4.getId());
        if (p4.getReportId() != null) {
            p3.bindString(2, p4.getReportId());
        } else {
            p3.bindNull(2);
        }
        if (p4.getCallActionId() != null) {
            p3.bindString(3, p4.getCallActionId());
        } else {
            p3.bindNull(3);
        }
        if (p4.getStep() != null) {
            p3.bindString(4, p4.getStep());
        } else {
            p3.bindNull(4);
        }
        p3.bindLong(5, ((long) p4.getStatus()));
        p3.bindLong(6, ((long) p4.getRetryCount()));
        if (p4.getPayload() != null) {
            p3.bindString(7, p4.getPayload());
        } else {
            p3.bindNull(7);
        }
        if (p4.getLastError() != null) {
            p3.bindString(8, p4.getLastError());
        } else {
            p3.bindNull(8);
        }
        p3.bindLong(9, p4.getCreateTime());
        p3.bindLong(10, p4.getUpdateTime());
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.module_db.bean.ReportStepRetryRecord) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `report_step_retry` (`_id`,`report_id`,`call_action_id`,`step`,`status`,`retry_count`,`payload`,`last_error`,`create_time`,`update_time`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
    }
}
