package com.yunke.repository.db.dao;
 class WechatFriendLabelDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.WechatFriendLabelDao_Impl this$0;

    WechatFriendLabelDao_Impl$1(com.yunke.repository.db.dao.WechatFriendLabelDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.repository.db.table.WechatFriendLabelModel p6)
    {
        if (p6.getUserId() != null) {
            p5.bindString(1, p6.getUserId());
        } else {
            p5.bindNull(1);
        }
        if (p6.getUserWxId() != null) {
            p5.bindString(2, p6.getUserWxId());
        } else {
            p5.bindNull(2);
        }
        if (p6.getFriendWxId() != null) {
            p5.bindString(3, p6.getFriendWxId());
        } else {
            p5.bindNull(3);
        }
        if (p6.getLabelName() != null) {
            p5.bindString(4, p6.getLabelName());
        } else {
            p5.bindNull(4);
        }
        String v0_8 = com.yunke.repository.db.dao.WechatFriendLabelDao_Impl.a(this.this$0).dateToTimestamp(p6.getCreateTime());
        if (v0_8 != null) {
            p5.bindLong(5, v0_8.longValue());
        } else {
            p5.bindNull(5);
        }
        String v0_12 = com.yunke.repository.db.dao.WechatFriendLabelDao_Impl.a(this.this$0).dateToTimestamp(p6.getUpdateTime());
        if (v0_12 != null) {
            p5.bindLong(6, v0_12.longValue());
        } else {
            p5.bindNull(6);
        }
        String v0_16;
        if (p6.getStartLabel() != null) {
            v0_16 = Integer.valueOf(p6.getStartLabel().booleanValue());
        } else {
            v0_16 = 0;
        }
        if (v0_16 != null) {
            p5.bindLong(7, ((long) v0_16.intValue()));
        } else {
            p5.bindNull(7);
        }
        if (p6.getBackgroundColor() != null) {
            p5.bindString(8, p6.getBackgroundColor());
            return;
        } else {
            p5.bindNull(8);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.WechatFriendLabelModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `wechat_friend_label_table` (`userId`,`userWxId`,`friendWxId`,`labelName`,`createTime`,`updateTime`,`startLabel`,`backgroundColor`) VALUES (?,?,?,?,?,?,?,?)";
    }
}
