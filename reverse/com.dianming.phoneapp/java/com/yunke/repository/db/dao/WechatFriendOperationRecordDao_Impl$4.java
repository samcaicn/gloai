package com.yunke.repository.db.dao;
 class WechatFriendOperationRecordDao_Impl$4 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.WechatFriendOperationRecordDao_Impl this$0;

    WechatFriendOperationRecordDao_Impl$4(com.yunke.repository.db.dao.WechatFriendOperationRecordDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM wechat_friend_operation_record_table";
    }
}
