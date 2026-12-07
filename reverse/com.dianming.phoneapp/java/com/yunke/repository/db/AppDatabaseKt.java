package com.yunke.repository.db;
public final class AppDatabaseKt {
    private static final androidx.room.migration.Migration MIGRATION_48_49;

    static AppDatabaseKt()
    {
        com.yunke.repository.db.AppDatabaseKt.MIGRATION_48_49 = new com.yunke.repository.db.AppDatabaseKt$MIGRATION_48_49$1();
        return;
    }

    public static final androidx.room.migration.Migration getMIGRATION_48_49()
    {
        return com.yunke.repository.db.AppDatabaseKt.MIGRATION_48_49;
    }
}
