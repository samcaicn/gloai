package com.yunke.repository.db.dao;
 class WechatFriendOperationRecordDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.WechatFriendOperationRecordDao_Impl this$0;

    WechatFriendOperationRecordDao_Impl$1(com.yunke.repository.db.dao.WechatFriendOperationRecordDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.repository.db.table.WechatFriendOperationRecordModel p6)
    {
        if (p6.getId() != null) {
            p5.bindLong(1, ((long) p6.getId().intValue()));
        } else {
            p5.bindNull(1);
        }
        if (p6.getUserId() != null) {
            p5.bindString(2, p6.getUserId());
        } else {
            p5.bindNull(2);
        }
        if (p6.getUserWxId() != null) {
            p5.bindString(3, p6.getUserWxId());
        } else {
            p5.bindNull(3);
        }
        if (p6.getFriendWxId() != null) {
            p5.bindString(4, p6.getFriendWxId());
        } else {
            p5.bindNull(4);
        }
        if (p6.getType() != null) {
            p5.bindLong(5, ((long) p6.getType().intValue()));
        } else {
            p5.bindNull(5);
        }
        if (p6.getSalesProgressId() != null) {
            p5.bindString(6, p6.getSalesProgressId());
        } else {
            p5.bindNull(6);
        }
        if (p6.getContactResultsId() != null) {
            p5.bindString(7, p6.getContactResultsId());
        } else {
            p5.bindNull(7);
        }
        if (p6.getRemark() != null) {
            p5.bindString(8, p6.getRemark());
        } else {
            p5.bindNull(8);
        }
        int v0_21 = com.yunke.repository.db.dao.WechatFriendOperationRecordDao_Impl.a(this.this$0).dateToTimestamp(p6.getCommunicationTime());
        if (v0_21 != 0) {
            p5.bindLong(9, v0_21.longValue());
        } else {
            p5.bindNull(9);
        }
        if (p6.getCompanyWechat() != null) {
            p5.bindLong(10, ((long) p6.getCompanyWechat().intValue()));
        } else {
            p5.bindNull(10);
        }
        Long v6_1 = com.yunke.repository.db.dao.WechatFriendOperationRecordDao_Impl.a(this.this$0).dateToTimestamp(p6.getSyncTime());
        if (v6_1 != null) {
            p5.bindLong(11, v6_1.longValue());
            return;
        } else {
            p5.bindNull(11);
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
        return "INSERT OR REPLACE INTO `Wechat_friend_operation_record_table` (`id`,`userId`,`userWxId`,`friendWxId`,`type`,`salesProgressId`,`contactResultsId`,`remark`,`communicationTime`,`companyWechat`,`syncTime`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
    }
}
