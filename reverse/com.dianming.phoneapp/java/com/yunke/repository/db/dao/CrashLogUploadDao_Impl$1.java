package com.yunke.repository.db.dao;
 class CrashLogUploadDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.CrashLogUploadDao_Impl this$0;

    CrashLogUploadDao_Impl$1(com.yunke.repository.db.dao.CrashLogUploadDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.repository.db.table.CrashLogUploadModel p6)
    {
        if (p6.getDayKey() != null) {
            p5.bindString(1, p6.getDayKey());
        } else {
            p5.bindNull(1);
        }
        p5.bindLong(2, p6.getCreatedAt());
        p5.bindLong(3, p6.getUpdatedAt());
        p5.bindLong(4, ((long) p6.getCrashCount()));
        p5.bindLong(5, ((long) p6.getScriptErrorCount()));
        p5.bindLong(6, ((long) p6.getErrorCount()));
        p5.bindLong(7, ((long) p6.getUploadStatus()));
        p5.bindLong(8, ((long) p6.getUploadTrigger()));
        p5.bindLong(9, ((long) p6.getUploadTryCount()));
        if (p6.getLastUploadTime() != null) {
            p5.bindLong(10, p6.getLastUploadTime().longValue());
        } else {
            p5.bindNull(10);
        }
        if (p6.getAppVersionCode() != null) {
            p5.bindLong(11, ((long) p6.getAppVersionCode().intValue()));
        } else {
            p5.bindNull(11);
        }
        if (p6.getAppVersionName() != null) {
            p5.bindString(12, p6.getAppVersionName());
        } else {
            p5.bindNull(12);
        }
        if (p6.getDeviceModel() != null) {
            p5.bindString(13, p6.getDeviceModel());
            return;
        } else {
            p5.bindNull(13);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.CrashLogUploadModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR IGNORE INTO `crash_log_upload_tab` (`dayKey`,`createdAt`,`updatedAt`,`crashCount`,`scriptErrorCount`,`errorCount`,`uploadStatus`,`uploadTrigger`,`uploadTryCount`,`lastUploadTime`,`appVersionCode`,`appVersionName`,`deviceModel`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
    }
}
