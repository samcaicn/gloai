package com.yunke.repository.db.dao;
public final class NewPhraseryDao_Impl implements com.yunke.repository.db.dao.NewPhraseryDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfNewPhraseryHitLogModel;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfNewPhraseryMatchTextModel;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfNewPhraseryMaterialModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteAllHitLogsByUserId;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteAllMatchTextsByUserId;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteAllMaterialsByUserId;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteHitLogsBefore;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteMatchTexts;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteMaterialRow;

    public NewPhraseryDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfNewPhraseryMaterialModel = new com.yunke.repository.db.dao.NewPhraseryDao_Impl$1(this, p2);
        this.__insertionAdapterOfNewPhraseryMatchTextModel = new com.yunke.repository.db.dao.NewPhraseryDao_Impl$2(this, p2);
        this.__insertionAdapterOfNewPhraseryHitLogModel = new com.yunke.repository.db.dao.NewPhraseryDao_Impl$3(this, p2);
        this.__preparedStmtOfDeleteMaterialRow = new com.yunke.repository.db.dao.NewPhraseryDao_Impl$4(this, p2);
        this.__preparedStmtOfDeleteMatchTexts = new com.yunke.repository.db.dao.NewPhraseryDao_Impl$5(this, p2);
        this.__preparedStmtOfDeleteHitLogsBefore = new com.yunke.repository.db.dao.NewPhraseryDao_Impl$6(this, p2);
        this.__preparedStmtOfDeleteAllMaterialsByUserId = new com.yunke.repository.db.dao.NewPhraseryDao_Impl$7(this, p2);
        this.__preparedStmtOfDeleteAllMatchTextsByUserId = new com.yunke.repository.db.dao.NewPhraseryDao_Impl$8(this, p2);
        this.__preparedStmtOfDeleteAllHitLogsByUserId = new com.yunke.repository.db.dao.NewPhraseryDao_Impl$9(this, p2);
        return;
    }

    public static synthetic Object a(com.yunke.repository.db.dao.NewPhraseryDao_Impl p0, String p1, kotlin.coroutines.Continuation p2)
    {
        p0.getClass();
        return com.yunke.repository.db.dao.NewPhraseryDao$DefaultImpls.clearByUserId(p0, p1, p2);
    }

    public static synthetic Object b(com.yunke.repository.db.dao.NewPhraseryDao_Impl p0, java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        p0.getClass();
        return com.yunke.repository.db.dao.NewPhraseryDao$DefaultImpls.applyMaterialsIfNewer(p0, p1, p2);
    }

    public static synthetic Object c(com.yunke.repository.db.dao.NewPhraseryDao_Impl p0, com.yunke.repository.db.table.NewPhraseryMaterialModel p1, java.util.List p2, kotlin.coroutines.Continuation p3)
    {
        p0.getClass();
        return com.yunke.repository.db.dao.NewPhraseryDao$DefaultImpls.applyMaterialIfNewer(p0, p1, p2, p3);
    }

    public static synthetic Object d(com.yunke.repository.db.dao.NewPhraseryDao_Impl p0, String p1, String p2, kotlin.coroutines.Continuation p3)
    {
        p0.getClass();
        return com.yunke.repository.db.dao.NewPhraseryDao$DefaultImpls.removeMaterial(p0, p1, p2, p3);
    }

    static bridge synthetic androidx.room.RoomDatabase e(com.yunke.repository.db.dao.NewPhraseryDao_Impl p0)
    {
        return p0.__db;
    }

    static bridge synthetic androidx.room.EntityInsertionAdapter f(com.yunke.repository.db.dao.NewPhraseryDao_Impl p0)
    {
        return p0.__insertionAdapterOfNewPhraseryHitLogModel;
    }

    static bridge synthetic androidx.room.EntityInsertionAdapter g(com.yunke.repository.db.dao.NewPhraseryDao_Impl p0)
    {
        return p0.__insertionAdapterOfNewPhraseryMatchTextModel;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    static bridge synthetic androidx.room.EntityInsertionAdapter h(com.yunke.repository.db.dao.NewPhraseryDao_Impl p0)
    {
        return p0.__insertionAdapterOfNewPhraseryMaterialModel;
    }

    static bridge synthetic androidx.room.SharedSQLiteStatement i(com.yunke.repository.db.dao.NewPhraseryDao_Impl p0)
    {
        return p0.__preparedStmtOfDeleteAllHitLogsByUserId;
    }

    static bridge synthetic androidx.room.SharedSQLiteStatement j(com.yunke.repository.db.dao.NewPhraseryDao_Impl p0)
    {
        return p0.__preparedStmtOfDeleteAllMatchTextsByUserId;
    }

    static bridge synthetic androidx.room.SharedSQLiteStatement k(com.yunke.repository.db.dao.NewPhraseryDao_Impl p0)
    {
        return p0.__preparedStmtOfDeleteAllMaterialsByUserId;
    }

    static bridge synthetic androidx.room.SharedSQLiteStatement l(com.yunke.repository.db.dao.NewPhraseryDao_Impl p0)
    {
        return p0.__preparedStmtOfDeleteHitLogsBefore;
    }

    static bridge synthetic androidx.room.SharedSQLiteStatement m(com.yunke.repository.db.dao.NewPhraseryDao_Impl p0)
    {
        return p0.__preparedStmtOfDeleteMatchTexts;
    }

    static bridge synthetic androidx.room.SharedSQLiteStatement n(com.yunke.repository.db.dao.NewPhraseryDao_Impl p0)
    {
        return p0.__preparedStmtOfDeleteMaterialRow;
    }

    public Object applyMaterialIfNewer(com.yunke.repository.db.table.NewPhraseryMaterialModel p3, java.util.List p4, kotlin.coroutines.Continuation p5)
    {
        return androidx.room.RoomDatabaseKt.withTransaction(this.__db, new com.yunke.repository.db.dao.f(this, p3, p4), p5);
    }

    public Object applyMaterialsIfNewer(java.util.List p3, kotlin.coroutines.Continuation p4)
    {
        return androidx.room.RoomDatabaseKt.withTransaction(this.__db, new com.yunke.repository.db.dao.d(this, p3), p4);
    }

    public Object clearByUserId(String p3, kotlin.coroutines.Continuation p4)
    {
        return androidx.room.RoomDatabaseKt.withTransaction(this.__db, new com.yunke.repository.db.dao.e(this, p3), p4);
    }

    public Object deleteAllHitLogsByUserId(String p3, kotlin.coroutines.Continuation p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.NewPhraseryDao_Impl$19(this, p3), p4);
    }

    public Object deleteAllMatchTextsByUserId(String p3, kotlin.coroutines.Continuation p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.NewPhraseryDao_Impl$18(this, p3), p4);
    }

    public Object deleteAllMaterialsByUserId(String p3, kotlin.coroutines.Continuation p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.NewPhraseryDao_Impl$17(this, p3), p4);
    }

    public Object deleteHitLogsBefore(String p3, long p4, kotlin.coroutines.Continuation p6)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.NewPhraseryDao_Impl$16(this, p3, p4), p6);
    }

    public Object deleteMatchTexts(String p3, String p4, kotlin.coroutines.Continuation p5)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.NewPhraseryDao_Impl$15(this, p3, p4), p5);
    }

    public Object deleteMaterialRow(String p3, String p4, kotlin.coroutines.Continuation p5)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.NewPhraseryDao_Impl$14(this, p3, p4), p5);
    }

    public Object getAliveMaterialsByIds(String p7, java.util.List p8, String p9, kotlin.coroutines.Continuation p10)
    {
        int v0_0 = androidx.room.util.StringUtil.newStringBuilder();
        v0_0.append("\n");
        v0_0.append("        SELECT * FROM new_phrasery_material_table");
        v0_0.append("\n");
        v0_0.append("        WHERE userId = ");
        v0_0.append("?");
        v0_0.append(" AND id IN (");
        int v3_1 = p8.size();
        androidx.room.util.StringUtil.appendPlaceholders(v0_0, v3_1);
        v0_0.append(")");
        v0_0.append("\n");
        v0_0.append("          AND NOT (materialTimeEnabled = 1 AND materialEndTime IS NOT NULL AND materialEndTime < ");
        v0_0.append("?");
        v0_0.append(")");
        v0_0.append("\n");
        v0_0.append("        ");
        int v1_2 = 2;
        int v3_2 = (v3_1 + 2);
        int v0_2 = androidx.room.RoomSQLiteQuery.acquire(v0_0.toString(), v3_2);
        if (p7 != null) {
            v0_2.bindString(1, p7);
        } else {
            v0_2.bindNull(1);
        }
        Object v7_1 = p8.iterator();
        while (v7_1.hasNext()) {
            androidx.room.RoomDatabase v8_4 = ((String) v7_1.next());
            if (v8_4 != null) {
                v0_2.bindString(v1_2, v8_4);
            } else {
                v0_2.bindNull(v1_2);
            }
            v1_2++;
        }
        if (p9 != null) {
            v0_2.bindString(v3_2, p9);
        } else {
            v0_2.bindNull(v3_2);
        }
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.repository.db.dao.NewPhraseryDao_Impl$21(this, v0_2), p10);
    }

    public Object getAllMaterialIds(String p4, kotlin.coroutines.Continuation p5)
    {
        int v0_2 = androidx.room.RoomSQLiteQuery.acquire("SELECT id FROM new_phrasery_material_table WHERE userId = ?", 1);
        if (p4 != null) {
            v0_2.bindString(1, p4);
        } else {
            v0_2.bindNull(1);
        }
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.repository.db.dao.NewPhraseryDao_Impl$22(this, v0_2), p5);
    }

    public Object getMaterialUpdateTime(String p4, String p5, kotlin.coroutines.Continuation p6)
    {
        int v0_2 = androidx.room.RoomSQLiteQuery.acquire("SELECT updateTime FROM new_phrasery_material_table WHERE userId = ? AND id = ?", 2);
        if (p4 != null) {
            v0_2.bindString(1, p4);
        } else {
            v0_2.bindNull(1);
        }
        if (p5 != null) {
            v0_2.bindString(2, p5);
        } else {
            v0_2.bindNull(2);
        }
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.repository.db.dao.NewPhraseryDao_Impl$20(this, v0_2), p6);
    }

    public Object insertHitLog(com.yunke.repository.db.table.NewPhraseryHitLogModel p3, kotlin.coroutines.Continuation p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.NewPhraseryDao_Impl$12(this, p3), p4);
    }

    public Object insertHitLogs(java.util.List p3, kotlin.coroutines.Continuation p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.NewPhraseryDao_Impl$13(this, p3), p4);
    }

    public Object insertMatchTexts(java.util.List p3, kotlin.coroutines.Continuation p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.NewPhraseryDao_Impl$11(this, p3), p4);
    }

    public Object queryContentHits(String p5, String p6, int p7, kotlin.coroutines.Continuation p8)
    {
        int v0_2 = androidx.room.RoomSQLiteQuery.acquire("\n        SELECT materialId, fieldType, text FROM new_phrasery_match_text_table\n        WHERE userId = ? AND fieldType = ? AND text LIKE \'%\' || ? || \'%\'\n        ", 3);
        if (p5 != null) {
            v0_2.bindString(1, p5);
        } else {
            v0_2.bindNull(1);
        }
        v0_2.bindLong(2, ((long) p7));
        if (p6 != null) {
            v0_2.bindString(3, p6);
        } else {
            v0_2.bindNull(3);
        }
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.repository.db.dao.NewPhraseryDao_Impl$25(this, v0_2), p8);
    }

    public Object queryExactHits(String p4, String p5, kotlin.coroutines.Continuation p6)
    {
        int v0_2 = androidx.room.RoomSQLiteQuery.acquire("\n        SELECT materialId, fieldType, text FROM new_phrasery_match_text_table\n        WHERE userId = ? AND text = ?\n        ", 2);
        if (p4 != null) {
            v0_2.bindString(1, p4);
        } else {
            v0_2.bindNull(1);
        }
        if (p5 != null) {
            v0_2.bindString(2, p5);
        } else {
            v0_2.bindNull(2);
        }
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.repository.db.dao.NewPhraseryDao_Impl$23(this, v0_2), p6);
    }

    public Object queryLayerHits(String p7, String p8, java.util.List p9, int p10, kotlin.coroutines.Continuation p11)
    {
        androidx.room.RoomSQLiteQuery v0_0 = androidx.room.util.StringUtil.newStringBuilder();
        v0_0.append("\n");
        v0_0.append("        SELECT materialId, fieldType, text FROM new_phrasery_match_text_table");
        v0_0.append("\n");
        v0_0.append("        WHERE userId = ");
        v0_0.append("?");
        v0_0.append(" AND fieldType IN (");
        int v3_1 = p9.size();
        androidx.room.util.StringUtil.appendPlaceholders(v0_0, v3_1);
        v0_0.append(") AND (");
        v0_0.append("\n");
        v0_0.append("            (LENGTH(text) >= ");
        v0_0.append("?");
        v0_0.append(" AND ");
        v0_0.append("?");
        v0_0.append(" LIKE \'%\' || text || \'%\')");
        v0_0.append("\n");
        v0_0.append("            OR text LIKE \'%\' || ");
        v0_0.append("?");
        v0_0.append(" || \'%\'");
        v0_0.append("\n");
        v0_0.append("        )");
        v0_0.append("\n");
        v0_0.append("        ");
        int v1_2 = (v3_1 + 4);
        androidx.room.RoomSQLiteQuery v0_2 = androidx.room.RoomSQLiteQuery.acquire(v0_0.toString(), v1_2);
        if (p7 != null) {
            v0_2.bindString(1, p7);
        } else {
            v0_2.bindNull(1);
        }
        Object v7_1 = p9.iterator();
        com.yunke.repository.db.dao.NewPhraseryDao_Impl$24 v9_1 = 2;
        while (v7_1.hasNext()) {
            v0_2.bindLong(v9_1, ((long) ((Integer) v7_1.next()).intValue()));
            v9_1++;
        }
        v0_2.bindLong((v3_1 + 2), ((long) p10));
        int v3_2 = (v3_1 + 3);
        if (p8 != null) {
            v0_2.bindString(v3_2, p8);
        } else {
            v0_2.bindNull(v3_2);
        }
        if (p8 != null) {
            v0_2.bindString(v1_2, p8);
        } else {
            v0_2.bindNull(v1_2);
        }
        return androidx.room.CoroutinesRoom.execute(this.__db, 0, androidx.room.util.DBUtil.createCancellationSignal(), new com.yunke.repository.db.dao.NewPhraseryDao_Impl$24(this, v0_2), p11);
    }

    public Object removeMaterial(String p3, String p4, kotlin.coroutines.Continuation p5)
    {
        return androidx.room.RoomDatabaseKt.withTransaction(this.__db, new com.yunke.repository.db.dao.c(this, p3, p4), p5);
    }

    public Object upsertMaterial(com.yunke.repository.db.table.NewPhraseryMaterialModel p3, kotlin.coroutines.Continuation p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.NewPhraseryDao_Impl$10(this, p3), p4);
    }
}
