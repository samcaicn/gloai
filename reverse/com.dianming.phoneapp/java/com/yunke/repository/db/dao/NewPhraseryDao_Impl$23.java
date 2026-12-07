package com.yunke.repository.db.dao;
 class NewPhraseryDao_Impl$23 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.NewPhraseryDao_Impl this$0;
    final synthetic androidx.room.RoomSQLiteQuery val$_statement;

    NewPhraseryDao_Impl$23(com.yunke.repository.db.dao.NewPhraseryDao_Impl p1, androidx.room.RoomSQLiteQuery p2)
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
        androidx.room.RoomSQLiteQuery v0_4 = androidx.room.util.DBUtil.query(com.yunke.repository.db.dao.NewPhraseryDao_Impl.e(this.this$0), this.val$_statement, 0, 0);
        try {
            Throwable v1_0 = new java.util.ArrayList(v0_4.getCount());
        } catch (Throwable v1_2) {
            v0_4.close();
            this.val$_statement.release();
            throw v1_2;
        }
        while (v0_4.moveToNext()) {
            String v4_3;
            if (!v0_4.isNull(0)) {
                v4_3 = v0_4.getString(0);
            } else {
                v4_3 = 0;
            }
            String v6_1;
            int v5_1 = v0_4.getInt(1);
            if (!v0_4.isNull(2)) {
                v6_1 = v0_4.getString(2);
            } else {
                v6_1 = 0;
            }
            v1_0.add(new com.yunke.repository.entity.NewPhraseryMatchRaw(v4_3, v5_1, v6_1));
        }
        v0_4.close();
        this.val$_statement.release();
        return v1_0;
    }
}
