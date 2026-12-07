package com.yunke.repository.db.dao;
 class WechatFriendOperationRecordDao_Impl$2 extends androidx.room.EntityDeletionOrUpdateAdapter {
    final synthetic com.yunke.repository.db.dao.WechatFriendOperationRecordDao_Impl this$0;

    WechatFriendOperationRecordDao_Impl$2(com.yunke.repository.db.dao.WechatFriendOperationRecordDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.repository.db.table.WechatFriendOperationRecordModel p6)
    {
        if (p6.getId() != null) {
            p5.bindLong(1, ((long) p6.getId().intValue()));
            return;
        } else {
            p5.bindNull(1);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.WechatFriendOperationRecordModel) p2));
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM `Wechat_friend_operation_record_table` WHERE `id` = ?";
    }
}
