package com.yunke.repository.db.dao;
 class FunctionClickStatisticsDao_Impl$25 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl this$0;
    final synthetic androidx.room.RoomSQLiteQuery val$_statement;

    FunctionClickStatisticsDao_Impl$25(com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl p1, androidx.room.RoomSQLiteQuery p2)
    {
        this.this$0 = p1;
        this.val$_statement = p2;
        return;
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }

    public java.util.List call()
    {
        androidx.room.RoomSQLiteQuery v2_2 = androidx.room.util.DBUtil.query(com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.b(this.this$0), this.val$_statement, 0, 0);
        try {
            androidx.room.RoomSQLiteQuery v0_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "recordDate");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "clickType");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "userId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "functionKey");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "clickCount");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "taskOnSuccess");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "taskOnError");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "taskOnCancel");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "createTime");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "updateTime");
            java.util.ArrayList v13_1 = new java.util.ArrayList(v2_2.getCount());
        } catch (androidx.room.RoomSQLiteQuery v0_4) {
            v2_2.close();
            this.val$_statement.release();
            throw v0_4;
        }
        while (v2_2.moveToNext()) {
            String v16;
            if (!v2_2.isNull(v0_1)) {
                v16 = v2_2.getString(v0_1);
            } else {
                v16 = 0;
            }
            String v18;
            int v17 = v2_2.getInt(v3_1);
            if (!v2_2.isNull(v5_1)) {
                v18 = v2_2.getString(v5_1);
            } else {
                v18 = 0;
            }
            String v19;
            if (!v2_2.isNull(v6_1)) {
                v19 = v2_2.getString(v6_1);
            } else {
                v19 = 0;
            }
            v13_1.add(new com.yunke.repository.db.table.FunctionClickStatisticsModel(v16, v17, v18, v19, v2_2.getInt(v7_1), v2_2.getInt(v8_1), v2_2.getInt(v9_1), v2_2.getInt(v10_1), v2_2.getLong(v11_1), v2_2.getLong(v12_1)));
        }
        v2_2.close();
        this.val$_statement.release();
        return v13_1;
    }
}
