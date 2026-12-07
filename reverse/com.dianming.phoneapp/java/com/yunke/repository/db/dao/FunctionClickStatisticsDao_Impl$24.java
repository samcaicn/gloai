package com.yunke.repository.db.dao;
 class FunctionClickStatisticsDao_Impl$24 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl this$0;
    final synthetic androidx.room.RoomSQLiteQuery val$_statement;

    FunctionClickStatisticsDao_Impl$24(com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl p1, androidx.room.RoomSQLiteQuery p2)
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
        androidx.room.RoomSQLiteQuery v2_3 = androidx.room.util.DBUtil.query(com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl.b(this.this$0), this.val$_statement, 0, 0);
        try {
            Throwable v0_1 = new java.util.ArrayList(v2_3.getCount());
        } catch (Throwable v0_3) {
            v2_3.close();
            this.val$_statement.release();
            throw v0_3;
        }
        while (v2_3.moveToNext()) {
            String v7;
            if (!v2_3.isNull(0)) {
                v7 = v2_3.getString(0);
            } else {
                v7 = 0;
            }
            String v9;
            int v8 = v2_3.getInt(1);
            if (!v2_3.isNull(2)) {
                v9 = v2_3.getString(2);
            } else {
                v9 = 0;
            }
            String v10;
            if (!v2_3.isNull(3)) {
                v10 = v2_3.getString(3);
            } else {
                v10 = 0;
            }
            v0_1.add(new com.yunke.repository.db.table.FunctionClickStatisticsModel(v7, v8, v9, v10, v2_3.getInt(4), v2_3.getInt(5), v2_3.getInt(6), v2_3.getInt(7), v2_3.getLong(8), v2_3.getLong(9)));
        }
        v2_3.close();
        this.val$_statement.release();
        return v0_1;
    }
}
