package com.yunke.repository.db.dao;
 class WechatFriendLabelDao_Impl$6 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.WechatFriendLabelDao_Impl this$0;

    WechatFriendLabelDao_Impl$6(com.yunke.repository.db.dao.WechatFriendLabelDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE wechat_friend_label_table set backgroundColor=?,updateTime=? where userId=? and labelName=?";
    }
}
