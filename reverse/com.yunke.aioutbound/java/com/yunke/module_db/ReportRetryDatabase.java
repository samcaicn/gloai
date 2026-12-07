package com.yunke.module_db;
public abstract class ReportRetryDatabase extends androidx.room.RoomDatabase {
    public static final com.yunke.module_db.ReportRetryDatabase$Companion Companion = None;
    private static final String DATA_BASE_NAME = "aiOutbound_report_retry.db";
    private static volatile com.yunke.module_db.ReportRetryDatabase INSTANCE;
    private static final com.yunke.module_db.ReportRetryDatabase$Companion$MIGRATION_2_3$1 MIGRATION_2_3;

    static ReportRetryDatabase()
    {
        com.yunke.module_db.ReportRetryDatabase.Companion = new com.yunke.module_db.ReportRetryDatabase$Companion(0);
        com.yunke.module_db.ReportRetryDatabase.MIGRATION_2_3 = new com.yunke.module_db.ReportRetryDatabase$Companion$MIGRATION_2_3$1();
        return;
    }

    public ReportRetryDatabase()
    {
        return;
    }

    public static final synthetic com.yunke.module_db.ReportRetryDatabase access$getINSTANCE$cp()
    {
        return com.yunke.module_db.ReportRetryDatabase.INSTANCE;
    }

    public static final synthetic com.yunke.module_db.ReportRetryDatabase$Companion$MIGRATION_2_3$1 access$getMIGRATION_2_3$cp()
    {
        return com.yunke.module_db.ReportRetryDatabase.MIGRATION_2_3;
    }

    public static final synthetic void access$setINSTANCE$cp(com.yunke.module_db.ReportRetryDatabase p0)
    {
        com.yunke.module_db.ReportRetryDatabase.INSTANCE = p0;
        return;
    }

    public abstract com.yunke.module_db.dao.PendingTaskSubStatusDao pendingTaskSubStatusDao();

    public abstract com.yunke.module_db.dao.ReportStepRetryDao reportStepRetryDao();
}
