package com.yunke.module_db;
public final class AppRoomDataBase$Companion {

    private AppRoomDataBase$Companion()
    {
        return;
    }

    public synthetic AppRoomDataBase$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static final synthetic boolean access$hasColumn(com.yunke.module_db.AppRoomDataBase$Companion p0, androidx.sqlite.db.SupportSQLiteDatabase p1, String p2, String p3)
    {
        return p0.hasColumn(p1, p2, p3);
    }

    private final com.yunke.module_db.AppRoomDataBase createInstance(android.content.Context p3)
    {
        androidx.room.RoomDatabase$Builder v3_2 = androidx.room.Room.databaseBuilder(p3.getApplicationContext(), com.yunke.module_db.AppRoomDataBase, "aiOutbound.db");
        com.yunke.module_db.AppRoomDataBase v2_7 = this.getALL_MIGRATIONS$module_db();
        com.yunke.module_db.AppRoomDataBase v2_5 = v3_2.addMigrations(((androidx.room.migration.Migration[]) java.util.Arrays.copyOf(v2_7, v2_7.length))).fallbackToDestructiveMigrationOnDowngrade().build();
        v2_5.getClass();
        return ((com.yunke.module_db.AppRoomDataBase) v2_5);
    }

    private final boolean hasColumn(androidx.sqlite.db.SupportSQLiteDatabase p3, String p4, String p5)
    {
        int v2_0 = new StringBuilder;
        v2_0("PRAGMA table_info(`");
        v2_0.append(p4);
        v2_0.append("`)");
        int v2_3 = p3.query(v2_0.toString());
        try {
            kotlin.Unit v3_2 = v2_3.getColumnIndex("name");
        } catch (kotlin.Unit v3_3) {
            try {
                throw v3_3;
            } catch (Throwable v4_2) {
                kotlin.io.CloseableKt.closeFinally(v2_3, v3_3);
                throw v4_2;
            }
        }
        if (v3_2 < null) {
            kotlin.io.CloseableKt.closeFinally(v2_3, 0);
            return 0;
        }
        while (v2_3.moveToNext()) {
            if (kotlin.text.StringsKt.v(p5, v2_3.getString(v3_2))) {
                kotlin.io.CloseableKt.closeFinally(v2_3, 0);
                return 1;
            }
        }
        kotlin.io.CloseableKt.closeFinally(v2_3, 0);
        return 0;
    }

    public final androidx.room.migration.Migration[] getALL_MIGRATIONS$module_db()
    {
        return com.yunke.module_db.AppRoomDataBase.access$getALL_MIGRATIONS$cp();
    }

    public final com.yunke.module_db.AppRoomDataBase getINSTANCE()
    {
        return com.yunke.module_db.AppRoomDataBase.access$getINSTANCE$cp();
    }

    public final void init(android.content.Context p2)
    {
        p2.getClass();
        if (this.getINSTANCE() == null) {
            com.yunke.module_db.AppRoomDataBase.Companion.setINSTANCE(this.createInstance(p2));
        }
        return;
    }

    public final void setINSTANCE(com.yunke.module_db.AppRoomDataBase p1)
    {
        com.yunke.module_db.AppRoomDataBase.access$setINSTANCE$cp(p1);
        return;
    }
}
