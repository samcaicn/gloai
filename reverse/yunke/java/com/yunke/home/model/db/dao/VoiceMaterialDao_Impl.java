package com.yunke.home.model.db.dao;
public final class VoiceMaterialDao_Impl implements com.yunke.home.model.db.dao.VoiceMaterialDao {
    private final com.yunke.home.model.db.Converters __converters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfChangeVoiceMaterialName;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteVoiceByGroupId;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteVoiceMaterial;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateOrder;
    private final androidx.room.EntityUpsertionAdapter __upsertionAdapterOfVoiceMaterialEntity;

    public VoiceMaterialDao_Impl(androidx.room.RoomDatabase p4)
    {
        this.__converters = new com.yunke.home.model.db.Converters();
        this.__db = p4;
        this.__preparedStmtOfChangeVoiceMaterialName = new com.yunke.home.model.db.dao.VoiceMaterialDao_Impl$1(this, p4);
        this.__preparedStmtOfDeleteVoiceMaterial = new com.yunke.home.model.db.dao.VoiceMaterialDao_Impl$2(this, p4);
        this.__preparedStmtOfDeleteVoiceByGroupId = new com.yunke.home.model.db.dao.VoiceMaterialDao_Impl$3(this, p4);
        this.__preparedStmtOfUpdateOrder = new com.yunke.home.model.db.dao.VoiceMaterialDao_Impl$4(this, p4);
        this.__upsertionAdapterOfVoiceMaterialEntity = new androidx.room.EntityUpsertionAdapter(new com.yunke.home.model.db.dao.VoiceMaterialDao_Impl$5(this, p4), new com.yunke.home.model.db.dao.VoiceMaterialDao_Impl$6(this, p4));
        return;
    }

    public static bridge synthetic com.yunke.home.model.db.Converters a(com.yunke.home.model.db.dao.VoiceMaterialDao_Impl p0)
    {
        return p0.__converters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public long addVoiceMaterial(com.yunke.home.model.db.table.VoiceMaterialEntity p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long v0_3 = this.__upsertionAdapterOfVoiceMaterialEntity.upsertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v2_2 = this.__db;
            v2_2.endTransaction();
            return v0_3;
        } catch (Throwable v3_1) {
            v2_2.__db.endTransaction();
            throw v3_1;
        }
    }

    public void changeVoiceMaterialName(String p3, long p4)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfChangeVoiceMaterialName.acquire();
        v0_2.bindString(1, p3);
        v0_2.bindLong(2, p4);
        try {
            this.__db.beginTransaction();
            try {
                v0_2.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
            } catch (androidx.room.RoomDatabase v3_2) {
                this.__db.endTransaction();
                throw v3_2;
            }
            this.__db.endTransaction();
            this = this.__preparedStmtOfChangeVoiceMaterialName;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v3_4) {
            this.__preparedStmtOfChangeVoiceMaterialName.release(v0_2);
            throw v3_4;
        }
    }

    public void deleteVoiceByGroupId(long p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteVoiceByGroupId.acquire();
        v0_2.bindLong(1, p3);
        try {
            this.__db.beginTransaction();
            try {
                v0_2.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
            } catch (androidx.room.RoomDatabase v3_2) {
                this.__db.endTransaction();
                throw v3_2;
            }
            this.__db.endTransaction();
            this = this.__preparedStmtOfDeleteVoiceByGroupId;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v3_4) {
            this.__preparedStmtOfDeleteVoiceByGroupId.release(v0_2);
            throw v3_4;
        }
    }

    public void deleteVoiceMaterial(long p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteVoiceMaterial.acquire();
        v0_2.bindLong(1, p3);
        try {
            this.__db.beginTransaction();
            try {
                v0_2.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
            } catch (androidx.room.RoomDatabase v3_2) {
                this.__db.endTransaction();
                throw v3_2;
            }
            this.__db.endTransaction();
            this = this.__preparedStmtOfDeleteVoiceMaterial;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v3_4) {
            this.__preparedStmtOfDeleteVoiceMaterial.release(v0_2);
            throw v3_4;
        }
    }

    public java.util.List getMaterialList()
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("select `voice_material_table`.`id` AS `id`, `voice_material_table`.`groupId` AS `groupId`, `voice_material_table`.`fileName` AS `fileName`, `voice_material_table`.`filePath` AS `filePath`, `voice_material_table`.`createTime` AS `createTime`, `voice_material_table`.`updateTime` AS `updateTime`, `voice_material_table`.`voiceDuration` AS `voiceDuration`, `voice_material_table`.`order` AS `order` from voice_material_table  ORDER BY `order` asc ", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v3_0 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            java.util.ArrayList v5_1 = new java.util.ArrayList(v3_0.getCount());
        } catch (Throwable v0_1) {
            v3_0.close();
            v1_1.release();
            throw v0_1;
        }
        while (v3_0.moveToNext()) {
            int v6_7;
            long v8 = v3_0.getLong(0);
            long v10 = v3_0.getLong(1);
            String v12 = v3_0.getString(2);
            String v13 = v3_0.getString(3);
            if (!v3_0.isNull(4)) {
                v6_7 = Long.valueOf(v3_0.getLong(4));
            } else {
                v6_7 = 0;
            }
            int v6_10;
            java.util.Date v14 = this.__converters.fromTimestamp(v6_7);
            if (!v3_0.isNull(5)) {
                v6_10 = Long.valueOf(v3_0.getLong(5));
            } else {
                v6_10 = 0;
            }
            v5_1.add(new com.yunke.home.model.db.table.VoiceMaterialEntity(v8, v10, v12, v13, v14, this.__converters.fromTimestamp(v6_10), v3_0.getLong(6), v3_0.getInt(7)));
        }
        v3_0.close();
        v1_1.release();
        return v5_1;
    }

    public java.util.List getVoiceMaterial(long p27, int p29, int p30)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("select * from voice_material_table where groupId=? order by updateTime desc limit ? offset ?", 3);
        v1_1.bindLong(1, p27);
        v1_1.bindLong(2, ((long) p29));
        v1_1.bindLong(3, ((long) p30));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_3 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v3_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "groupId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "fileName");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "filePath");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "createTime");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "updateTime");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "voiceDuration");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "order");
            java.util.ArrayList v12_1 = new java.util.ArrayList(v2_3.getCount());
        } catch (Throwable v0_1) {
            v2_3.close();
            v1_1.release();
            throw v0_1;
        }
        while (v2_3.moveToNext()) {
            Long v13_4;
            long v15 = v2_3.getLong(v3_4);
            long v17 = v2_3.getLong(v5_1);
            String v19 = v2_3.getString(v6_1);
            String v20 = v2_3.getString(v7_1);
            if (!v2_3.isNull(v8_1)) {
                v13_4 = Long.valueOf(v2_3.getLong(v8_1));
            } else {
                v13_4 = 0;
            }
            Long v13_7;
            java.util.Date v21 = this.__converters.fromTimestamp(v13_4);
            if (!v2_3.isNull(v9_1)) {
                v13_7 = Long.valueOf(v2_3.getLong(v9_1));
            } else {
                v13_7 = 0;
            }
            v12_1.add(new com.yunke.home.model.db.table.VoiceMaterialEntity(v15, v17, v19, v20, v21, this.__converters.fromTimestamp(v13_7), v2_3.getLong(v10_1), v2_3.getInt(v11_1)));
        }
        v2_3.close();
        v1_1.release();
        return v12_1;
    }

    public java.util.List getVoiceMaterialByGroupId(long p27)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("select*  from voice_material_table where groupId=? order by `order` asc", 1);
        v1_1.bindLong(1, p27);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_0 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v3_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "groupId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "fileName");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "filePath");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "createTime");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "updateTime");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "voiceDuration");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "order");
            java.util.ArrayList v12_1 = new java.util.ArrayList(v2_0.getCount());
        } catch (Throwable v0_1) {
            v2_0.close();
            v1_1.release();
            throw v0_1;
        }
        while (v2_0.moveToNext()) {
            Long v13_4;
            long v15 = v2_0.getLong(v3_2);
            long v17 = v2_0.getLong(v5_1);
            String v19 = v2_0.getString(v6_1);
            String v20 = v2_0.getString(v7_1);
            if (!v2_0.isNull(v8_1)) {
                v13_4 = Long.valueOf(v2_0.getLong(v8_1));
            } else {
                v13_4 = 0;
            }
            Long v13_7;
            java.util.Date v21 = this.__converters.fromTimestamp(v13_4);
            if (!v2_0.isNull(v9_1)) {
                v13_7 = Long.valueOf(v2_0.getLong(v9_1));
            } else {
                v13_7 = 0;
            }
            v12_1.add(new com.yunke.home.model.db.table.VoiceMaterialEntity(v15, v17, v19, v20, v21, this.__converters.fromTimestamp(v13_7), v2_0.getLong(v10_1), v2_0.getInt(v11_1)));
        }
        v2_0.close();
        v1_1.release();
        return v12_1;
    }

    public Long hasFile(String p4, long p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT id from voice_material_table where filePath=? and id != ? limit 1", 2);
        v0_1.bindString(1, p4);
        v0_1.bindLong(2, p5);
        this.__db.assertNotSuspendingTransaction();
        Long v5_1 = 0;
        android.database.Cursor v3_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v3_1.moveToFirst()) {
                if (!v3_1.isNull(0)) {
                    v5_1 = Long.valueOf(v3_1.getLong(0));
                } else {
                }
            }
        } catch (long v4_3) {
            v3_1.close();
            v0_1.release();
            throw v4_3;
        }
        v3_1.close();
        v0_1.release();
        return v5_1;
    }

    public Long hasFileByGroupId(String p4, long p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT id from voice_material_table where filePath=? and groupId != ? limit 1", 2);
        v0_1.bindString(1, p4);
        v0_1.bindLong(2, p5);
        this.__db.assertNotSuspendingTransaction();
        Long v5_1 = 0;
        android.database.Cursor v3_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v3_1.moveToFirst()) {
                if (!v3_1.isNull(0)) {
                    v5_1 = Long.valueOf(v3_1.getLong(0));
                } else {
                }
            }
        } catch (long v4_3) {
            v3_1.close();
            v0_1.release();
            throw v4_3;
        }
        v3_1.close();
        v0_1.release();
        return v5_1;
    }

    public Long isExist(long p3)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select id from voice_material_table where id=?", 1);
        v0_1.bindLong(1, p3);
        this.__db.assertNotSuspendingTransaction();
        Long v4 = 0;
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v2_1.moveToFirst()) {
                if (!v2_1.isNull(0)) {
                    v4 = Long.valueOf(v2_1.getLong(0));
                } else {
                }
            }
        } catch (long v3_2) {
            v2_1.close();
            v0_1.release();
            throw v3_2;
        }
        v2_1.close();
        v0_1.release();
        return v4;
    }

    public void updateOrder(long p5, int p7)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateOrder.acquire();
        v0_2.bindLong(1, ((long) p7));
        v0_2.bindLong(2, p5);
        try {
            this.__db.beginTransaction();
            try {
                v0_2.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
            } catch (androidx.room.RoomDatabase v5_3) {
                this.__db.endTransaction();
                throw v5_3;
            }
            this.__db.endTransaction();
            this = this.__preparedStmtOfUpdateOrder;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v5_5) {
            this.__preparedStmtOfUpdateOrder.release(v0_2);
            throw v5_5;
        }
    }
}
