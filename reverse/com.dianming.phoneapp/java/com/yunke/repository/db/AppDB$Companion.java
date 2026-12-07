package com.yunke.repository.db;
public final class AppDB$Companion {

    private AppDB$Companion()
    {
        return;
    }

    public synthetic AppDB$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.repository.db.AppDB get(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        com.yunke.repository.db.AppDB v0_4 = com.yunke.repository.db.AppDB.access$getAppDB$cp();
        if (v0_4 == null) {
            androidx.room.RoomDatabase v3_3 = androidx.room.Room.databaseBuilder(p3, com.yunke.repository.db.AppDB, "com_yunke_helper.db").allowMainThreadQueries().addMigrations(new androidx.room.migration.Migration[] {com.yunke.repository.db.AppDatabaseKt.getMIGRATION_48_49()})).build();
            v0_4 = ((com.yunke.repository.db.AppDB) v3_3);
            com.yunke.repository.db.AppDB.access$setAppDB$cp(v0_4);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "databaseBuilder(context,…DB = it\n                }");
        }
        return v0_4;
    }
}
