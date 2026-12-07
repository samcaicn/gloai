package com.yunke.repository.db.dao;
 class WechatFriendInformationDao_Impl$17 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.WechatFriendInformationDao_Impl this$0;
    final synthetic androidx.room.RoomSQLiteQuery val$_statement;

    WechatFriendInformationDao_Impl$17(com.yunke.repository.db.dao.WechatFriendInformationDao_Impl p1, androidx.room.RoomSQLiteQuery p2)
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
        android.database.Cursor v0_2 = androidx.room.util.DBUtil.query(com.yunke.repository.db.dao.WechatFriendInformationDao_Impl.b(this.this$0), this.val$_statement, 0, 0);
        try {
            Throwable v1_0 = new java.util.ArrayList(v0_2.getCount());
        } catch (Throwable v1_1) {
            v0_2.close();
            throw v1_1;
        }
        while (v0_2.moveToNext()) {
            String v4_3;
            if (!v0_2.isNull(0)) {
                v4_3 = v0_2.getString(0);
            } else {
                v4_3 = 0;
            }
            v1_0.add(v4_3);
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
