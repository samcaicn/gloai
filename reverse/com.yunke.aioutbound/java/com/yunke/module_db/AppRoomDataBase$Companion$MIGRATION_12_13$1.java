package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_12_13$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_12_13$1()
    {
        super(12, 13);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.getClass();
        p1.execSQL("ALTER TABLE call_record ADD COLUMN usage_input_text Integer NOT NULL DEFAULT 0");
        p1.execSQL("ALTER TABLE call_record ADD COLUMN usage_input_audio Integer NOT NULL DEFAULT 0");
        p1.execSQL("ALTER TABLE call_record ADD COLUMN usage_cached_text Integer NOT NULL DEFAULT 0");
        p1.execSQL("ALTER TABLE call_record ADD COLUMN usage_cached_audio Integer NOT NULL DEFAULT 0");
        p1.execSQL("ALTER TABLE call_record ADD COLUMN usage_output_text Integer NOT NULL DEFAULT 0");
        p1.execSQL("ALTER TABLE call_record ADD COLUMN usage_output_audio Integer NOT NULL DEFAULT 0");
        return;
    }
}
