package com.yunke.repository.db.dao;
 class WechatFriendLabelDao_Impl$8 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.WechatFriendLabelDao_Impl this$0;
    final synthetic androidx.room.RoomSQLiteQuery val$_statement;

    WechatFriendLabelDao_Impl$8(com.yunke.repository.db.dao.WechatFriendLabelDao_Impl p1, androidx.room.RoomSQLiteQuery p2)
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
        android.database.Cursor v0_2 = androidx.room.util.DBUtil.query(com.yunke.repository.db.dao.WechatFriendLabelDao_Impl.b(this.this$0), this.val$_statement, 0, 0);
        try {
            Throwable v1_0 = new java.util.ArrayList(v0_2.getCount());
        } catch (Throwable v1_2) {
            v0_2.close();
            throw v1_2;
        }
        while (v0_2.moveToNext()) {
            String v4_3;
            if (!v0_2.isNull(0)) {
                v4_3 = v0_2.getString(0);
            } else {
                v4_3 = 0;
            }
            String v6_1;
            int v5 = 1;
            if (!v0_2.isNull(1)) {
                v6_1 = v0_2.getString(1);
            } else {
                v6_1 = 0;
            }
            if (v0_2.getInt(2) == 0) {
                v5 = 0;
            } else {
            }
            v1_0.add(new com.yunke.repository.db.table.WechatFriendLabelCountModel(v4_3, v0_2.getInt(3), v6_1, v5));
        }
        v0_2.close();
        return v1_0;
    }

    protected void finalize()
    {
        this.val$_statement.release();
        return;
    }
}
