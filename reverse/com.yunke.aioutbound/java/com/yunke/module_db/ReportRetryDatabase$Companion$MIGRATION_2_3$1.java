package com.yunke.module_db;
public final class ReportRetryDatabase$Companion$MIGRATION_2_3$1 extends androidx.room.migration.Migration {

    public ReportRetryDatabase$Companion$MIGRATION_2_3$1()
    {
        super(2, 3);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("ALTER TABLE pending_task_sub_status ADD COLUMN kind INTEGER NOT NULL DEFAULT 0");
        p1.execSQL("ALTER TABLE pending_task_sub_status ADD COLUMN connected INTEGER NOT NULL DEFAULT 0");
        p1.execSQL("ALTER TABLE pending_task_sub_status ADD COLUMN unconnected_times INTEGER NOT NULL DEFAULT 0");
        p1.execSQL("ALTER TABLE pending_task_sub_status ADD COLUMN last_call_time INTEGER NOT NULL DEFAULT 0");
        return;
    }
}
