package com.yunke.repository.db.dao;
 class CrashLogUploadDao_Impl$7 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.CrashLogUploadDao_Impl this$0;

    CrashLogUploadDao_Impl$7(com.yunke.repository.db.dao.CrashLogUploadDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE crash_log_upload_tab SET crashCount = crashCount + CASE WHEN (? & 1) != 0 THEN 1 ELSE 0 END, scriptErrorCount = scriptErrorCount + CASE WHEN (? & 2) != 0 THEN 1 ELSE 0 END, errorCount = errorCount + 1, updatedAt = strftime(\'%s\',\'now\')*1000 WHERE dayKey = ?";
    }
}
