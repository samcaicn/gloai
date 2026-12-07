package com.yunke.repository.db.dao;
 class WechatFriendLabelDao_Impl$7 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.WechatFriendLabelDao_Impl this$0;

    WechatFriendLabelDao_Impl$7(com.yunke.repository.db.dao.WechatFriendLabelDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM wechat_friend_label_table";
    }
}
