package com.yunke.repository.db.dao;
 class CrashLogUploadDao_Impl$6 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.CrashLogUploadDao_Impl this$0;

    CrashLogUploadDao_Impl$6(com.yunke.repository.db.dao.CrashLogUploadDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE crash_log_upload_tab SET appVersionCode = ?, appVersionName = ?, deviceModel = ?, updatedAt = strftime(\'%s\',\'now\')*1000 WHERE dayKey = ?";
    }
}
