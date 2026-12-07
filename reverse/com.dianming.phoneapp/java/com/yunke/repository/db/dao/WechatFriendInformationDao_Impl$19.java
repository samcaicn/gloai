package com.yunke.repository.db.dao;
 class WechatFriendInformationDao_Impl$19 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.WechatFriendInformationDao_Impl this$0;
    final synthetic androidx.room.RoomSQLiteQuery val$_statement;

    WechatFriendInformationDao_Impl$19(com.yunke.repository.db.dao.WechatFriendInformationDao_Impl p1, androidx.room.RoomSQLiteQuery p2)
    {
        this.this$0 = p1;
        this.val$_statement = p2;
        return;
    }

    public com.yunke.repository.db.table.ContactsStatisticsModel call()
    {
        com.yunke.repository.db.table.ContactsStatisticsModel v3_1 = 0;
        android.database.Cursor v0_2 = androidx.room.util.DBUtil.query(com.yunke.repository.db.dao.WechatFriendInformationDao_Impl.b(this.this$0), this.val$_statement, 0, 0);
        try {
            if (v0_2.moveToFirst()) {
                v3_1 = new com.yunke.repository.db.table.ContactsStatisticsModel(v0_2.getInt(0), v0_2.getInt(1));
            }
        } catch (int v1_0) {
            v0_2.close();
            throw v1_0;
        }
        v0_2.close();
        return v3_1;
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }

    protected void finalize()
    {
        this.val$_statement.release();
        return;
    }
}
