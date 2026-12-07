package com.yunke.home.model.db.dao;
public final class KeywordDao_Impl implements com.yunke.home.model.db.dao.KeywordDao {
    private final com.yunke.home.model.db.Converters __converters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityDeletionOrUpdateAdapter __deletionAdapterOfKeywordEntity;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfKeywordEntity;

    public KeywordDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__converters = new com.yunke.home.model.db.Converters();
        this.__db = p2;
        this.__insertionAdapterOfKeywordEntity = new com.yunke.home.model.db.dao.KeywordDao_Impl$1(this, p2);
        this.__deletionAdapterOfKeywordEntity = new com.yunke.home.model.db.dao.KeywordDao_Impl$2(this, p2);
        return;
    }

    public static bridge synthetic com.yunke.home.model.db.Converters a(com.yunke.home.model.db.dao.KeywordDao_Impl p0)
    {
        return p0.__converters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void delete(com.yunke.home.model.db.table.KeywordEntity p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfKeywordEntity.handle(p2);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v1_2 = this.__db;
            v1_2.endTransaction();
            return;
        } catch (Throwable v2_1) {
            v1_2.__db.endTransaction();
            throw v2_1;
        }
    }

    public String findByName(String p4)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select name from keyword_table where name=? limit 1", 1);
        v0_1.bindString(1, p4);
        this.__db.assertNotSuspendingTransaction();
        String v1_1 = 0;
        android.database.Cursor v3_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v3_1.moveToFirst()) {
                if (!v3_1.isNull(0)) {
                    v1_1 = v3_1.getString(0);
                } else {
                }
            }
        } catch (Throwable v4_1) {
            v3_1.close();
            v0_1.release();
            throw v4_1;
        }
        v3_1.close();
        v0_1.release();
        return v1_1;
    }

    public java.util.List getAll()
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select `keyword_table`.`id` AS `id`, `keyword_table`.`name` AS `name`, `keyword_table`.`createTime` AS `createTime` from keyword_table order by createTime desc", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            java.util.ArrayList v4_1 = new java.util.ArrayList(v2_2.getCount());
        } catch (Throwable v9_1) {
            v2_2.close();
            v0_1.release();
            throw v9_1;
        }
        while (v2_2.moveToNext()) {
            java.util.Date v7_2;
            int v5_2 = v2_2.getInt(0);
            String v6_1 = v2_2.getString(1);
            if (!v2_2.isNull(2)) {
                v7_2 = Long.valueOf(v2_2.getLong(2));
            } else {
                v7_2 = 0;
            }
            v4_1.add(new com.yunke.home.model.db.table.KeywordEntity(v5_2, v6_1, this.__converters.fromTimestamp(v7_2)));
        }
        v2_2.close();
        v0_1.release();
        return v4_1;
    }

    public void insert(com.yunke.home.model.db.table.KeywordEntity p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfKeywordEntity.insert(p2);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v1_2 = this.__db;
            v1_2.endTransaction();
            return;
        } catch (Throwable v2_1) {
            v1_2.__db.endTransaction();
            throw v2_1;
        }
    }
}
