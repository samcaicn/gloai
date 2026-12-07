package com.yunke.repository.db.dao;
 class WechatFriendInformationDao_Impl$16 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.WechatFriendInformationDao_Impl this$0;
    final synthetic androidx.room.RoomSQLiteQuery val$_statement;

    WechatFriendInformationDao_Impl$16(com.yunke.repository.db.dao.WechatFriendInformationDao_Impl p1, androidx.room.RoomSQLiteQuery p2)
    {
        this.this$0 = p1;
        this.val$_statement = p2;
        return;
    }

    public Integer call()
    {
        android.database.Cursor v0_2 = androidx.room.util.DBUtil.query(com.yunke.repository.db.dao.WechatFriendInformationDao_Impl.b(this.this$0), this.val$_statement, 0, 0);
        Integer v1_0;
        if (!v0_2.moveToFirst()) {
            v1_0 = Integer.valueOf(0);
        } else {
            v1_0 = Integer.valueOf(v0_2.getInt(0));
        }
        v0_2.close();
        return v1_0;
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
