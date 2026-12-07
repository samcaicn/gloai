package com.yunke.repository.db.dao;
 class NewPhraseryDao_Impl$20 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.NewPhraseryDao_Impl this$0;
    final synthetic androidx.room.RoomSQLiteQuery val$_statement;

    NewPhraseryDao_Impl$20(com.yunke.repository.db.dao.NewPhraseryDao_Impl p1, androidx.room.RoomSQLiteQuery p2)
    {
        this.this$0 = p1;
        this.val$_statement = p2;
        return;
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }

    public String call()
    {
        String v3 = 0;
        androidx.room.RoomSQLiteQuery v0_4 = androidx.room.util.DBUtil.query(com.yunke.repository.db.dao.NewPhraseryDao_Impl.e(this.this$0), this.val$_statement, 0, 0);
        try {
            if (v0_4.moveToFirst()) {
                if (!v0_4.isNull(0)) {
                    v3 = v0_4.getString(0);
                } else {
                }
            }
        } catch (boolean v1_1) {
            v0_4.close();
            this.val$_statement.release();
            throw v1_1;
        }
        v0_4.close();
        this.val$_statement.release();
        return v3;
    }
}
