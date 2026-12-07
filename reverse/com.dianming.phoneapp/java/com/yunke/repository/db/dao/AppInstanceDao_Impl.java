package com.yunke.repository.db.dao;
public final class AppInstanceDao_Impl implements com.yunke.repository.db.dao.AppInstanceDao {
    private final com.yunke.repository.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfAppInstanceModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelAll;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteAppInstanceFromNameModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteAppInstanceModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateAccountById;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateAppInstanceByAccount;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateSelectById;

    public AppInstanceDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__dataConverters = new com.yunke.repository.db.DataConverters();
        this.__db = p2;
        this.__insertionAdapterOfAppInstanceModel = new com.yunke.repository.db.dao.AppInstanceDao_Impl$1(this, p2);
        this.__preparedStmtOfUpdateAppInstanceByAccount = new com.yunke.repository.db.dao.AppInstanceDao_Impl$2(this, p2);
        this.__preparedStmtOfDeleteAppInstanceModel = new com.yunke.repository.db.dao.AppInstanceDao_Impl$3(this, p2);
        this.__preparedStmtOfDeleteAppInstanceFromNameModel = new com.yunke.repository.db.dao.AppInstanceDao_Impl$4(this, p2);
        this.__preparedStmtOfUpdateAccountById = new com.yunke.repository.db.dao.AppInstanceDao_Impl$5(this, p2);
        this.__preparedStmtOfUpdateSelectById = new com.yunke.repository.db.dao.AppInstanceDao_Impl$6(this, p2);
        this.__preparedStmtOfDelAll = new com.yunke.repository.db.dao.AppInstanceDao_Impl$7(this, p2);
        return;
    }

    static bridge synthetic com.yunke.repository.db.DataConverters a(com.yunke.repository.db.dao.AppInstanceDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void delAll()
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDelAll.acquire();
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfDelAll.release(v0_2);
            return;
        } catch (Throwable v1_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfDelAll.release(v0_2);
            throw v1_2;
        }
    }

    public int deleteAppInstanceFromNameModel(String p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteAppInstanceFromNameModel.acquire();
        if (p3 != null) {
            v0_2.bindString(1, p3);
        } else {
            v0_2.bindNull(1);
        }
        this.__db.beginTransaction();
        try {
            Throwable v3_1 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAppInstanceFromNameModel.release(v0_2);
            return v3_1;
        } catch (Throwable v3_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAppInstanceFromNameModel.release(v0_2);
            throw v3_2;
        }
    }

    public int deleteAppInstanceModel(int p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteAppInstanceModel.acquire();
        v0_2.bindLong(1, ((long) p5));
        this.__db.beginTransaction();
        try {
            Throwable v5_1 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAppInstanceModel.release(v0_2);
            return v5_1;
        } catch (Throwable v5_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAppInstanceModel.release(v0_2);
            throw v5_2;
        }
    }

    public com.yunke.repository.db.table.AppInstanceModel getAccountIfErrorTypeZero(String p14, String p15)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM app_instance_model WHERE account = ? AND categoryName = ? AND errorType = 0 LIMIT 1", 2);
        IllegalStateException v2 = 1;
        if (p14 != null) {
            v0_1.bindString(1, p14);
        } else {
            v0_1.bindNull(1);
        }
        if (p15 != null) {
            v0_1.bindString(2, p15);
        } else {
            v0_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.AppInstanceModel v1_3 = 0;
        android.database.Cursor v14_3 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        com.yunke.repository.db.DataConverters v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_3, "id");
        int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_3, "categoryName");
        int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_3, "account");
        int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_3, "name");
        int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_3, "avatarUrl");
        int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_3, "updateTime");
        int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_3, "errorType");
        int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_3, "index");
        int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_3, "select");
        if (v14_3.moveToFirst()) {
            com.yunke.repository.db.DataConverters v3_4;
            com.yunke.repository.db.table.AppInstanceModel v12_2 = new com.yunke.repository.db.table.AppInstanceModel();
            v12_2.setId(v14_3.getInt(v3_1));
            if (!v14_3.isNull(v4_1)) {
                v3_4 = v14_3.getString(v4_1);
            } else {
                v3_4 = 0;
            }
            com.yunke.repository.db.DataConverters v3_6;
            v12_2.setCategoryName(v3_4);
            if (!v14_3.isNull(v5_1)) {
                v3_6 = v14_3.getString(v5_1);
            } else {
                v3_6 = 0;
            }
            com.yunke.repository.db.DataConverters v3_8;
            v12_2.setAccount(v3_6);
            if (!v14_3.isNull(v6_1)) {
                v3_8 = v14_3.getString(v6_1);
            } else {
                v3_8 = 0;
            }
            com.yunke.repository.db.DataConverters v3_10;
            v12_2.setName(v3_8);
            if (!v14_3.isNull(v7_1)) {
                v3_10 = v14_3.getString(v7_1);
            } else {
                v3_10 = 0;
            }
            v12_2.setAvatarUrl(v3_10);
            if (!v14_3.isNull(v8_1)) {
                v1_3 = Long.valueOf(v14_3.getLong(v8_1));
            } else {
            }
            com.yunke.repository.db.table.AppInstanceModel v1_4 = this.__dataConverters.fromTimestamp(v1_3);
            if (v1_4 == null) {
                throw new IllegalStateException("Expected non-null java.util.Date, but it was null.");
            } else {
                v12_2.setUpdateTime(v1_4);
                v12_2.setErrorType(v14_3.getInt(v9_1));
                v12_2.setIndex(v14_3.getInt(v10_1));
                if (v14_3.getInt(v11_1) == 0) {
                    v2 = 0;
                } else {
                }
                v12_2.setSelect(v2);
                v1_3 = v12_2;
            }
        }
        v14_3.close();
        v0_1.release();
        return v1_3;
    }

    public java.util.List getAccountsAll()
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT `app_instance_model`.`id` AS `id`, `app_instance_model`.`categoryName` AS `categoryName`, `app_instance_model`.`account` AS `account`, `app_instance_model`.`name` AS `name`, `app_instance_model`.`avatarUrl` AS `avatarUrl`, `app_instance_model`.`updateTime` AS `updateTime`, `app_instance_model`.`errorType` AS `errorType`, `app_instance_model`.`index` AS `index`, `app_instance_model`.`select` AS `select` FROM app_instance_model", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        java.util.ArrayList v4_1 = new java.util.ArrayList(v2_2.getCount());
        while (v2_2.moveToNext()) {
            int v7_1;
            com.yunke.repository.db.table.AppInstanceModel v5_3 = new com.yunke.repository.db.table.AppInstanceModel();
            v5_3.setId(v2_2.getInt(0));
            IllegalStateException v6_1 = 1;
            if (!v2_2.isNull(1)) {
                v7_1 = v2_2.getString(1);
            } else {
                v7_1 = 0;
            }
            int v7_3;
            v5_3.setCategoryName(v7_1);
            if (!v2_2.isNull(2)) {
                v7_3 = v2_2.getString(2);
            } else {
                v7_3 = 0;
            }
            int v7_5;
            v5_3.setAccount(v7_3);
            if (!v2_2.isNull(3)) {
                v7_5 = v2_2.getString(3);
            } else {
                v7_5 = 0;
            }
            int v7_7;
            v5_3.setName(v7_5);
            if (!v2_2.isNull(4)) {
                v7_7 = v2_2.getString(4);
            } else {
                v7_7 = 0;
            }
            int v7_10;
            v5_3.setAvatarUrl(v7_7);
            if (!v2_2.isNull(5)) {
                v7_10 = Long.valueOf(v2_2.getLong(5));
            } else {
                v7_10 = 0;
            }
            int v7_11 = this.__dataConverters.fromTimestamp(v7_10);
            if (v7_11 == 0) {
                throw new IllegalStateException("Expected non-null java.util.Date, but it was null.");
            } else {
                v5_3.setUpdateTime(v7_11);
                v5_3.setErrorType(v2_2.getInt(6));
                v5_3.setIndex(v2_2.getInt(7));
                if (v2_2.getInt(8) == 0) {
                    v6_1 = 0;
                } else {
                }
                v5_3.setSelect(v6_1);
                v4_1.add(v5_3);
            }
        }
        v2_2.close();
        v0_1.release();
        return v4_1;
    }

    public java.util.List getAccountsByCategory(String p19)
    {
        androidx.room.RoomSQLiteQuery v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM app_instance_model WHERE categoryName = ? LIMIT 6", 1);
        if (p19 != null) {
            v2_1.bindString(1, p19);
        } else {
            v2_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        int v5_0 = 0;
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        IllegalStateException v0_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
        int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "categoryName");
        int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "account");
        int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "name");
        int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "avatarUrl");
        int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
        int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "errorType");
        int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "index");
        int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "select");
        java.util.ArrayList v15_1 = new java.util.ArrayList(v6.getCount());
        while (v6.moveToNext()) {
            int v4_7;
            String v3_4 = new com.yunke.repository.db.table.AppInstanceModel();
            v3_4.setId(v6.getInt(v0_5));
            if (!v6.isNull(v7_1)) {
                v4_7 = v6.getString(v7_1);
            } else {
                v4_7 = v5_0;
            }
            int v4_9;
            v3_4.setCategoryName(v4_7);
            if (!v6.isNull(v8_1)) {
                v4_9 = v6.getString(v8_1);
            } else {
                v4_9 = v5_0;
            }
            int v4_11;
            v3_4.setAccount(v4_9);
            if (!v6.isNull(v9_1)) {
                v4_11 = v6.getString(v9_1);
            } else {
                v4_11 = v5_0;
            }
            int v4_13;
            v3_4.setName(v4_11);
            if (!v6.isNull(v10_1)) {
                v4_13 = v6.getString(v10_1);
            } else {
                v4_13 = v5_0;
            }
            int v4_15;
            v3_4.setAvatarUrl(v4_13);
            if (!v6.isNull(v11_1)) {
                v4_15 = Long.valueOf(v6.getLong(v11_1));
            } else {
                v4_15 = v5_0;
            }
            int v4_16 = this.__dataConverters.fromTimestamp(v4_15);
            if (v4_16 == 0) {
                throw new IllegalStateException("Expected non-null java.util.Date, but it was null.");
            } else {
                int v4_3;
                v3_4.setUpdateTime(v4_16);
                v3_4.setErrorType(v6.getInt(v12_1));
                v3_4.setIndex(v6.getInt(v13_1));
                if (v6.getInt(v14_1) == 0) {
                    v4_3 = 0;
                } else {
                    v4_3 = 1;
                }
                v3_4.setSelect(v4_3);
                v15_1.add(v3_4);
                v5_0 = 0;
            }
        }
        v6.close();
        v2_1.release();
        return v15_1;
    }

    public java.util.List getAccountsByCategorySelect(String p19)
    {
        androidx.room.RoomSQLiteQuery v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM app_instance_model WHERE categoryName = ? AND `select` LIMIT 6", 1);
        if (p19 != null) {
            v2_1.bindString(1, p19);
        } else {
            v2_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        int v5_0 = 0;
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        IllegalStateException v0_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
        int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "categoryName");
        int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "account");
        int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "name");
        int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "avatarUrl");
        int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
        int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "errorType");
        int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "index");
        int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "select");
        java.util.ArrayList v15_1 = new java.util.ArrayList(v6.getCount());
        while (v6.moveToNext()) {
            int v4_7;
            String v3_4 = new com.yunke.repository.db.table.AppInstanceModel();
            v3_4.setId(v6.getInt(v0_5));
            if (!v6.isNull(v7_1)) {
                v4_7 = v6.getString(v7_1);
            } else {
                v4_7 = v5_0;
            }
            int v4_9;
            v3_4.setCategoryName(v4_7);
            if (!v6.isNull(v8_1)) {
                v4_9 = v6.getString(v8_1);
            } else {
                v4_9 = v5_0;
            }
            int v4_11;
            v3_4.setAccount(v4_9);
            if (!v6.isNull(v9_1)) {
                v4_11 = v6.getString(v9_1);
            } else {
                v4_11 = v5_0;
            }
            int v4_13;
            v3_4.setName(v4_11);
            if (!v6.isNull(v10_1)) {
                v4_13 = v6.getString(v10_1);
            } else {
                v4_13 = v5_0;
            }
            int v4_15;
            v3_4.setAvatarUrl(v4_13);
            if (!v6.isNull(v11_1)) {
                v4_15 = Long.valueOf(v6.getLong(v11_1));
            } else {
                v4_15 = v5_0;
            }
            int v4_16 = this.__dataConverters.fromTimestamp(v4_15);
            if (v4_16 == 0) {
                throw new IllegalStateException("Expected non-null java.util.Date, but it was null.");
            } else {
                int v4_3;
                v3_4.setUpdateTime(v4_16);
                v3_4.setErrorType(v6.getInt(v12_1));
                v3_4.setIndex(v6.getInt(v13_1));
                if (v6.getInt(v14_1) == 0) {
                    v4_3 = 0;
                } else {
                    v4_3 = 1;
                }
                v3_4.setSelect(v4_3);
                v15_1.add(v3_4);
                v5_0 = 0;
            }
        }
        v6.close();
        v2_1.release();
        return v15_1;
    }

    public com.yunke.repository.db.table.AppInstanceModel getAccountsByCategorySelectOnly(String p14, String p15)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM app_instance_model WHERE categoryName = ? and  `account`=? AND `select` LIMIT 1", 2);
        IllegalStateException v2 = 1;
        if (p14 != null) {
            v0_1.bindString(1, p14);
        } else {
            v0_1.bindNull(1);
        }
        if (p15 != null) {
            v0_1.bindString(2, p15);
        } else {
            v0_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.AppInstanceModel v1_3 = 0;
        android.database.Cursor v14_3 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        com.yunke.repository.db.DataConverters v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_3, "id");
        int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_3, "categoryName");
        int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_3, "account");
        int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_3, "name");
        int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_3, "avatarUrl");
        int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_3, "updateTime");
        int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_3, "errorType");
        int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_3, "index");
        int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_3, "select");
        if (v14_3.moveToFirst()) {
            com.yunke.repository.db.DataConverters v3_4;
            com.yunke.repository.db.table.AppInstanceModel v12_2 = new com.yunke.repository.db.table.AppInstanceModel();
            v12_2.setId(v14_3.getInt(v3_1));
            if (!v14_3.isNull(v4_1)) {
                v3_4 = v14_3.getString(v4_1);
            } else {
                v3_4 = 0;
            }
            com.yunke.repository.db.DataConverters v3_6;
            v12_2.setCategoryName(v3_4);
            if (!v14_3.isNull(v5_1)) {
                v3_6 = v14_3.getString(v5_1);
            } else {
                v3_6 = 0;
            }
            com.yunke.repository.db.DataConverters v3_8;
            v12_2.setAccount(v3_6);
            if (!v14_3.isNull(v6_1)) {
                v3_8 = v14_3.getString(v6_1);
            } else {
                v3_8 = 0;
            }
            com.yunke.repository.db.DataConverters v3_10;
            v12_2.setName(v3_8);
            if (!v14_3.isNull(v7_1)) {
                v3_10 = v14_3.getString(v7_1);
            } else {
                v3_10 = 0;
            }
            v12_2.setAvatarUrl(v3_10);
            if (!v14_3.isNull(v8_1)) {
                v1_3 = Long.valueOf(v14_3.getLong(v8_1));
            } else {
            }
            com.yunke.repository.db.table.AppInstanceModel v1_4 = this.__dataConverters.fromTimestamp(v1_3);
            if (v1_4 == null) {
                throw new IllegalStateException("Expected non-null java.util.Date, but it was null.");
            } else {
                v12_2.setUpdateTime(v1_4);
                v12_2.setErrorType(v14_3.getInt(v9_1));
                v12_2.setIndex(v14_3.getInt(v10_1));
                if (v14_3.getInt(v11_1) == 0) {
                    v2 = 0;
                } else {
                }
                v12_2.setSelect(v2);
                v1_3 = v12_2;
            }
        }
        v14_3.close();
        v0_1.release();
        return v1_3;
    }

    public long insertAppInstanceModel(com.yunke.repository.db.table.AppInstanceModel p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            androidx.room.RoomDatabase v0_4 = this.__insertionAdapterOfAppInstanceModel.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v0_4;
        } catch (Throwable v3_1) {
            this.__db.endTransaction();
            throw v3_1;
        }
    }

    public long safeInsertAppInstanceModel(com.yunke.repository.db.table.AppInstanceModel p3)
    {
        this.__db.beginTransaction();
        try {
            androidx.room.RoomDatabase v0_2 = com.yunke.repository.db.dao.AppInstanceDao$DefaultImpls.safeInsertAppInstanceModel(this, p3);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v0_2;
        } catch (Throwable v3_3) {
            this.__db.endTransaction();
            throw v3_3;
        }
    }

    public void updateAccountById(String p3, int p4, String p5, String p6, String p7)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateAccountById.acquire();
        if (p5 != 0) {
            v0_2.bindString(1, p5);
        } else {
            v0_2.bindNull(1);
        }
        if (p6 != null) {
            v0_2.bindString(2, p6);
        } else {
            v0_2.bindNull(2);
        }
        if (p7 != null) {
            v0_2.bindString(3, p7);
        } else {
            v0_2.bindNull(3);
        }
        if (p3 != null) {
            v0_2.bindString(4, p3);
        } else {
            v0_2.bindNull(4);
        }
        v0_2.bindLong(5, ((long) p4));
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateAccountById.release(v0_2);
            return;
        } catch (Throwable v3_6) {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateAccountById.release(v0_2);
            throw v3_6;
        }
    }

    public int updateAppInstanceByAccount(String p4, String p5, String p6, String p7, java.util.Date p8, int p9, int p10, boolean p11)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateAppInstanceByAccount.acquire();
        if (p6 != 0) {
            v0_2.bindString(1, p6);
        } else {
            v0_2.bindNull(1);
        }
        if (p7 != 0) {
            v0_2.bindString(2, p7);
        } else {
            v0_2.bindNull(2);
        }
        int v6_2 = this.__dataConverters.dateToTimestamp(p8);
        if (v6_2 != 0) {
            v0_2.bindLong(3, v6_2.longValue());
        } else {
            v0_2.bindNull(3);
        }
        v0_2.bindLong(4, ((long) p9));
        v0_2.bindLong(5, ((long) p10));
        v0_2.bindLong(6, ((long) p11));
        if (p4 != null) {
            v0_2.bindString(7, p4);
        } else {
            v0_2.bindNull(7);
        }
        if (p5 != null) {
            v0_2.bindString(8, p5);
        } else {
            v0_2.bindNull(8);
        }
        this.__db.beginTransaction();
        try {
            Throwable v4_3 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateAppInstanceByAccount.release(v0_2);
            return v4_3;
        } catch (Throwable v4_4) {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateAppInstanceByAccount.release(v0_2);
            throw v4_4;
        }
    }

    public void updateSelectById(int p4, boolean p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateSelectById.acquire();
        v0_2.bindLong(1, ((long) p5));
        v0_2.bindLong(2, ((long) p4));
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateSelectById.release(v0_2);
            return;
        } catch (Throwable v4_5) {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateSelectById.release(v0_2);
            throw v4_5;
        }
    }
}
