package com.yunke.repository.db.dao;
 class WechatFriendInformationDao_Impl$4 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.WechatFriendInformationDao_Impl this$0;

    WechatFriendInformationDao_Impl$4(com.yunke.repository.db.dao.WechatFriendInformationDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "update wechat_friend_information_table set avatarLocalPath=? ,avatarUpdateTime=? where userId=? and userWxId=? and friendWxId=?";
    }
}
