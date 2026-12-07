package com.yunke.module_db;
public final class ReportRetryDatabase$Companion {

    private ReportRetryDatabase$Companion()
    {
        return;
    }

    public synthetic ReportRetryDatabase$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    private final com.yunke.module_db.ReportRetryDatabase createInstance(android.content.Context p3)
    {
        com.yunke.module_db.ReportRetryDatabase v2_5 = androidx.room.Room.databaseBuilder(p3.getApplicationContext(), com.yunke.module_db.ReportRetryDatabase, "aiOutbound_report_retry.db");
        androidx.room.migration.Migration[] v0_2 = new androidx.room.migration.Migration[1];
        v0_2[0] = com.yunke.module_db.ReportRetryDatabase.access$getMIGRATION_2_3$cp();
        com.yunke.module_db.ReportRetryDatabase v2_3 = v2_5.addMigrations(v0_2).fallbackToDestructiveMigration().build();
        v2_3.getClass();
        return ((com.yunke.module_db.ReportRetryDatabase) v2_3);
    }

    public final com.yunke.module_db.ReportRetryDatabase getINSTANCE()
    {
        return com.yunke.module_db.ReportRetryDatabase.access$getINSTANCE$cp();
    }

    public final void init(android.content.Context p2)
    {
        p2.getClass();
        if (this.getINSTANCE() == null) {
            com.yunke.module_db.ReportRetryDatabase.Companion.setINSTANCE(this.createInstance(p2));
        }
        return;
    }

    public final void setINSTANCE(com.yunke.module_db.ReportRetryDatabase p1)
    {
        com.yunke.module_db.ReportRetryDatabase.access$setINSTANCE$cp(p1);
        return;
    }
}
