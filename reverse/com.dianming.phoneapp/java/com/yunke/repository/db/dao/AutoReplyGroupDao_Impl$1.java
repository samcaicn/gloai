package com.yunke.repository.db.dao;
 class AutoReplyGroupDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.AutoReplyGroupDao_Impl this$0;

    AutoReplyGroupDao_Impl$1(com.yunke.repository.db.dao.AutoReplyGroupDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.repository.db.table.AutoReplyGroupModel p6)
    {
        p5.bindLong(1, ((long) p6.getId()));
        if (p6.getUserId() != null) {
            p5.bindString(2, p6.getUserId());
        } else {
            p5.bindNull(2);
        }
        if (p6.getGroupName() != null) {
            p5.bindString(3, p6.getGroupName());
        } else {
            p5.bindNull(3);
        }
        p5.bindLong(4, p6.getStartTime());
        p5.bindLong(5, p6.getEndTime());
        if (p6.getWechatLabel() != null) {
            p5.bindString(6, p6.getWechatLabel());
        } else {
            p5.bindNull(6);
        }
        if (p6.getSuffix() != null) {
            p5.bindString(7, p6.getSuffix());
        } else {
            p5.bindNull(7);
        }
        String v0_24;
        p5.bindLong(8, p6.getCount());
        if (p6.getMessageSwitch() != null) {
            v0_24 = Integer.valueOf(p6.getMessageSwitch().booleanValue());
        } else {
            v0_24 = 0;
        }
        if (v0_24 != null) {
            p5.bindLong(9, ((long) v0_24.intValue()));
        } else {
            p5.bindNull(9);
        }
        String v0_29 = com.yunke.repository.db.dao.AutoReplyGroupDao_Impl.a(this.this$0).dateToTimestamp(p6.getCreateTime());
        if (v0_29 != null) {
            p5.bindLong(10, v0_29.longValue());
        } else {
            p5.bindNull(10);
        }
        String v0_32 = com.yunke.repository.db.dao.AutoReplyGroupDao_Impl.a(this.this$0).dateToTimestamp(p6.getUpdateTime());
        if (v0_32 != null) {
            p5.bindLong(11, v0_32.longValue());
        } else {
            p5.bindNull(11);
        }
        if (p6.getSendTime() != null) {
            p5.bindLong(12, ((long) p6.getSendTime().intValue()));
        } else {
            p5.bindNull(12);
        }
        if (p6.getLibrary() != null) {
            p5.bindLong(13, ((long) p6.getLibrary().intValue()));
        } else {
            p5.bindNull(13);
        }
        if (p6.getLargeLanguageModel() != null) {
            p5.bindLong(14, ((long) p6.getLargeLanguageModel().intValue()));
        } else {
            p5.bindNull(14);
        }
        if (p6.getPid() != null) {
            p5.bindString(15, p6.getPid());
        } else {
            p5.bindNull(15);
        }
        if (p6.getSource() != null) {
            p5.bindString(16, p6.getSource());
            return;
        } else {
            p5.bindNull(16);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.AutoReplyGroupModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `auto_reply_group_table` (`id`,`userId`,`groupName`,`startTime`,`endTime`,`wechatLabel`,`suffix`,`count`,`messageSwitch`,`createTime`,`updateTime`,`sendTime`,`library`,`largeLanguageModel`,`pid`,`source`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
    }
}
