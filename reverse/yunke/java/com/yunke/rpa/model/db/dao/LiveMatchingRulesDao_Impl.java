package com.yunke.rpa.model.db.dao;
public final class LiveMatchingRulesDao_Impl implements com.yunke.rpa.model.db.dao.LiveMatchingRulesDao {
    private final com.yunke.rpa.model.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityUpsertionAdapter __upsertionAdapterOfMatchingRuleRecordEntity;

    public LiveMatchingRulesDao_Impl(androidx.room.RoomDatabase p4)
    {
        this.__dataConverters = new com.yunke.rpa.model.db.DataConverters();
        this.__db = p4;
        this.__upsertionAdapterOfMatchingRuleRecordEntity = new androidx.room.EntityUpsertionAdapter(new com.yunke.rpa.model.db.dao.LiveMatchingRulesDao_Impl$1(this, p4), new com.yunke.rpa.model.db.dao.LiveMatchingRulesDao_Impl$2(this, p4));
        return;
    }

    public static bridge synthetic com.yunke.rpa.model.db.DataConverters a(com.yunke.rpa.model.db.dao.LiveMatchingRulesDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public com.yunke.rpa.model.db.MatchingRuleRecordEntity queryActionResult(long p36, String p38)
    {
        String v1_4 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM live_matching_rules_table WHERE taskId=? AND `action`=? AND actionType=\'data\' order by id desc", 2);
        v1_4.bindLong(1, p36);
        v1_4.bindString(2, p38);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v1_4, 0, 0);
        try {
            String v6_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "taskId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "action");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "actionType");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "nickname");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "msg");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "uid");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "match_rule_result_id");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "match_rule_reply_id");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "match_rule_reply_url");
            boolean v3_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "match_rule_replay_duration");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "playState");
            com.yunke.rpa.model.db.MatchingRuleRecordEntity v5_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "replayInterval");
            androidx.room.RoomSQLiteQuery v16 = v1_4;
        } catch (IllegalStateException v0_6) {
            v16 = v1_4;
            v2_2.close();
            v16.release();
            throw v0_6;
        }
        com.yunke.rpa.model.db.MatchingRuleRecordEntity v5_2;
        String v1_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "replayContent");
        IllegalStateException v0_8 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "record_time");
        if (!v2_2.moveToFirst()) {
            v5_2 = 0;
        } else {
            String v24;
            int v19 = v2_2.getInt(v6_4);
            long v20 = v2_2.getLong(v7_1);
            String v22 = v2_2.getString(v8_1);
            String v23 = v2_2.getString(v9_1);
            if (!v2_2.isNull(v10_1)) {
                v24 = v2_2.getString(v10_1);
            } else {
                v24 = 0;
            }
            String v25;
            if (!v2_2.isNull(v11_1)) {
                v25 = v2_2.getString(v11_1);
            } else {
                v25 = 0;
            }
            String v26;
            if (!v2_2.isNull(v12_1)) {
                v26 = v2_2.getString(v12_1);
            } else {
                v26 = 0;
            }
            String v27;
            if (!v2_2.isNull(v13_1)) {
                v27 = v2_2.getString(v13_1);
            } else {
                v27 = 0;
            }
            String v28;
            if (!v2_2.isNull(v14_1)) {
                v28 = v2_2.getString(v14_1);
            } else {
                v28 = 0;
            }
            int v31;
            String v29 = v2_2.getString(v15_1);
            int v30 = v2_2.getInt(v3_3);
            if (v2_2.getInt(v4_2) == 0) {
                v31 = 0;
            } else {
                v31 = 1;
            }
            String v33;
            int v32 = v2_2.getInt(v5_4);
            if (!v2_2.isNull(v1_6)) {
                v33 = v2_2.getString(v1_6);
            } else {
                v33 = 0;
            }
            com.yunke.rpa.model.db.MatchingRuleRecordEntity v5_0;
            if (!v2_2.isNull(v0_8)) {
                v5_0 = Long.valueOf(v2_2.getLong(v0_8));
            } else {
                v5_0 = 0;
            }
            java.util.Date v34 = this.__dataConverters.fromTimestamp(v5_0);
            if (v34 == null) {
                throw new IllegalStateException("Expected NON-NULL \'java.util.Date\', but it was NULL.");
            } else {
                v5_2 = new com.yunke.rpa.model.db.MatchingRuleRecordEntity(v19, v20, v22, v23, v24, v25, v26, v27, v28, v29, v30, v31, v32, v33, v34);
            }
        }
        v2_2.close();
        v16.release();
        return v5_2;
    }

    public int queryCount(long p4, String p6, String p7)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT COUNT(id) FROM LIVE_MATCHING_RULES_TABLE WHERE taskId=? AND actionType=? AND `action` = ?", 3);
        v0_1.bindLong(1, p4);
        v0_1.bindString(2, p6);
        v0_1.bindString(3, p7);
        this.__db.assertNotSuspendingTransaction();
        int v5 = 0;
        android.database.Cursor v3_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v3_2.moveToFirst()) {
                v5 = v3_2.getInt(0);
            }
        } catch (Throwable v4_3) {
            v3_2.close();
            v0_1.release();
            throw v4_3;
        }
        v3_2.close();
        v0_1.release();
        return v5;
    }

    public int queryCountGroupBYUid(long p4, String p6, String p7)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM (SELECT uid FROM LIVE_MATCHING_RULES_TABLE WHERE taskId=? AND actionType=? AND `action` = ? GROUP BY uid)", 3);
        v0_1.bindLong(1, p4);
        v0_1.bindString(2, p6);
        v0_1.bindString(3, p7);
        this.__db.assertNotSuspendingTransaction();
        int v5 = 0;
        android.database.Cursor v3_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v3_2.moveToFirst()) {
                v5 = v3_2.getInt(0);
            }
        } catch (Throwable v4_3) {
            v3_2.close();
            v0_1.release();
            throw v4_3;
        }
        v3_2.close();
        v0_1.release();
        return v5;
    }

    public com.yunke.rpa.model.db.MatchingRuleRecordEntity queryLastKeywordResult(long p36, String p38, String p39, String p40)
    {
        String v1_4 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM live_matching_rules_table WHERE taskId=? AND match_rule_result_id=? AND nickname=? AND msg=? order by id desc limit 1", 4);
        v1_4.bindLong(1, p36);
        v1_4.bindString(2, p38);
        v1_4.bindString(3, p39);
        v1_4.bindString(4, p40);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_3 = androidx.room.util.DBUtil.query(this.__db, v1_4, 0, 0);
        try {
            String v6_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "taskId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "action");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "actionType");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "nickname");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "msg");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "uid");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "match_rule_result_id");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "match_rule_reply_id");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "match_rule_reply_url");
            boolean v3_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "match_rule_replay_duration");
            int v4_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "playState");
            com.yunke.rpa.model.db.MatchingRuleRecordEntity v5_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "replayInterval");
            androidx.room.RoomSQLiteQuery v16 = v1_4;
        } catch (IllegalStateException v0_6) {
            v16 = v1_4;
            v2_3.close();
            v16.release();
            throw v0_6;
        }
        com.yunke.rpa.model.db.MatchingRuleRecordEntity v5_2;
        String v1_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "replayContent");
        IllegalStateException v0_8 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "record_time");
        if (!v2_3.moveToFirst()) {
            v5_2 = 0;
        } else {
            String v24;
            int v19 = v2_3.getInt(v6_6);
            long v20 = v2_3.getLong(v7_1);
            String v22 = v2_3.getString(v8_1);
            String v23 = v2_3.getString(v9_1);
            if (!v2_3.isNull(v10_1)) {
                v24 = v2_3.getString(v10_1);
            } else {
                v24 = 0;
            }
            String v25;
            if (!v2_3.isNull(v11_1)) {
                v25 = v2_3.getString(v11_1);
            } else {
                v25 = 0;
            }
            String v26;
            if (!v2_3.isNull(v12_1)) {
                v26 = v2_3.getString(v12_1);
            } else {
                v26 = 0;
            }
            String v27;
            if (!v2_3.isNull(v13_1)) {
                v27 = v2_3.getString(v13_1);
            } else {
                v27 = 0;
            }
            String v28;
            if (!v2_3.isNull(v14_1)) {
                v28 = v2_3.getString(v14_1);
            } else {
                v28 = 0;
            }
            int v31;
            String v29 = v2_3.getString(v15_1);
            int v30 = v2_3.getInt(v3_4);
            if (v2_3.getInt(v4_4) == 0) {
                v31 = 0;
            } else {
                v31 = 1;
            }
            String v33;
            int v32 = v2_3.getInt(v5_5);
            if (!v2_3.isNull(v1_6)) {
                v33 = v2_3.getString(v1_6);
            } else {
                v33 = 0;
            }
            com.yunke.rpa.model.db.MatchingRuleRecordEntity v5_1;
            if (!v2_3.isNull(v0_8)) {
                v5_1 = Long.valueOf(v2_3.getLong(v0_8));
            } else {
                v5_1 = 0;
            }
            java.util.Date v34 = this.__dataConverters.fromTimestamp(v5_1);
            if (v34 == null) {
                throw new IllegalStateException("Expected NON-NULL \'java.util.Date\', but it was NULL.");
            } else {
                v5_2 = new com.yunke.rpa.model.db.MatchingRuleRecordEntity(v19, v20, v22, v23, v24, v25, v26, v27, v28, v29, v30, v31, v32, v33, v34);
            }
        }
        v2_3.close();
        v16.release();
        return v5_2;
    }

    public int queryLastKeywordResultAfterRecordTime(long p4, long p6, String p8)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT COUNT(id) FROM LIVE_MATCHING_RULES_TABLE WHERE taskId=?  AND msg=?  AND record_time>?", 3);
        v0_1.bindLong(1, p4);
        v0_1.bindString(2, p8);
        v0_1.bindLong(3, p6);
        this.__db.assertNotSuspendingTransaction();
        int v5 = 0;
        android.database.Cursor v3_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v3_2.moveToFirst()) {
                v5 = v3_2.getInt(0);
            }
        } catch (Throwable v4_3) {
            v3_2.close();
            v0_1.release();
            throw v4_3;
        }
        v3_2.close();
        v0_1.release();
        return v5;
    }

    public int queryUserCount(long p4, String p6, String p7)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT COUNT(id) FROM LIVE_MATCHING_RULES_TABLE WHERE taskId=? AND actionType=? AND `action` = ?", 3);
        v0_1.bindLong(1, p4);
        v0_1.bindString(2, p6);
        v0_1.bindString(3, p7);
        this.__db.assertNotSuspendingTransaction();
        int v5 = 0;
        android.database.Cursor v3_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v3_2.moveToFirst()) {
                v5 = v3_2.getInt(0);
            }
        } catch (Throwable v4_3) {
            v3_2.close();
            v0_1.release();
            throw v4_3;
        }
        v3_2.close();
        v0_1.release();
        return v5;
    }

    public void upsert(com.yunke.rpa.model.db.MatchingRuleRecordEntity p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__upsertionAdapterOfMatchingRuleRecordEntity.upsert(p2);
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
