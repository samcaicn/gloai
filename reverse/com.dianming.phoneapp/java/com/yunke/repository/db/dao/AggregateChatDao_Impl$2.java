package com.yunke.repository.db.dao;
 class AggregateChatDao_Impl$2 extends androidx.room.EntityDeletionOrUpdateAdapter {
    final synthetic com.yunke.repository.db.dao.AggregateChatDao_Impl this$0;

    AggregateChatDao_Impl$2(com.yunke.repository.db.dao.AggregateChatDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.repository.db.table.AggregateChatModel p6)
    {
        p5.bindLong(1, ((long) p6.getChatId()));
        if (p6.getUserId() != null) {
            p5.bindString(2, p6.getUserId());
        } else {
            p5.bindNull(2);
        }
        if (p6.getId() != null) {
            p5.bindString(3, p6.getId());
        } else {
            p5.bindNull(3);
        }
        if (p6.getPushType() != null) {
            p5.bindString(4, p6.getPushType());
        } else {
            p5.bindNull(4);
        }
        if (p6.getFriendType() != null) {
            p5.bindLong(5, ((long) p6.getFriendType().intValue()));
        } else {
            p5.bindNull(5);
        }
        if (p6.getWechatType() != null) {
            p5.bindLong(6, ((long) p6.getWechatType().intValue()));
        } else {
            p5.bindNull(6);
        }
        if (p6.getLogId() != null) {
            p5.bindString(7, p6.getLogId());
        } else {
            p5.bindNull(7);
        }
        if (p6.getMsgId() != null) {
            p5.bindString(8, p6.getMsgId());
        } else {
            p5.bindNull(8);
        }
        p5.bindLong(9, ((long) p6.isSend()));
        p5.bindLong(10, ((long) p6.getSendStatus()));
        long v0_55 = com.yunke.repository.db.dao.AggregateChatDao_Impl.a(this.this$0).dateToTimestamp(p6.getUpdateTime());
        if (v0_55 != 0) {
            p5.bindLong(11, v0_55.longValue());
        } else {
            p5.bindNull(11);
        }
        p5.bindLong(12, ((long) p6.getFailuresNumber()));
        p5.bindLong(13, ((long) p6.isOnlyAuto()));
        if (p6.getCusWxId() != null) {
            p5.bindString(14, p6.getCusWxId());
        } else {
            p5.bindNull(14);
        }
        if (p6.getCusWxAlias() != null) {
            p5.bindString(15, p6.getCusWxAlias());
        } else {
            p5.bindNull(15);
        }
        if (p6.getCusPhone() != null) {
            p5.bindString(16, p6.getCusPhone());
        } else {
            p5.bindNull(16);
        }
        if (p6.getCusRemark() != null) {
            p5.bindString(17, p6.getCusRemark());
        } else {
            p5.bindNull(17);
        }
        if (p6.getCusNickName() != null) {
            p5.bindString(18, p6.getCusNickName());
        } else {
            p5.bindNull(18);
        }
        if (p6.getUserWxId() != null) {
            p5.bindString(19, p6.getUserWxId());
        } else {
            p5.bindNull(19);
        }
        if (p6.getUserWxAlias() != null) {
            p5.bindString(20, p6.getUserWxAlias());
        } else {
            p5.bindNull(20);
        }
        if (p6.getUserWxName() != null) {
            p5.bindString(21, p6.getUserWxName());
        } else {
            p5.bindNull(21);
        }
        if (p6.getQuoteMessageNickName() != null) {
            p5.bindString(22, p6.getQuoteMessageNickName());
        } else {
            p5.bindNull(22);
        }
        if (p6.getQuoteMessageCompanyNickName() != null) {
            p5.bindString(23, p6.getQuoteMessageCompanyNickName());
        } else {
            p5.bindNull(23);
        }
        if (p6.getQuoteInfo() != null) {
            p5.bindString(24, p6.getQuoteInfo());
        } else {
            p5.bindNull(24);
        }
        if (p6.getSendName() != null) {
            p5.bindString(25, p6.getSendName());
        } else {
            p5.bindNull(25);
        }
        if (p6.getSendCompanyName() != null) {
            p5.bindString(26, p6.getSendCompanyName());
        } else {
            p5.bindNull(26);
        }
        long v0_33 = com.yunke.repository.db.dao.AggregateChatDao_Impl.b(this.this$0).fromMsgContentList(p6.getMsgContentList());
        if (v0_33 != 0) {
            p5.bindString(27, v0_33);
        } else {
            p5.bindNull(27);
        }
        p5.bindLong(28, ((long) p6.getIndex()));
        p5.bindLong(29, ((long) p6.getChatId()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.AggregateChatModel) p2));
        return;
    }

    public String createQuery()
    {
        return "UPDATE OR REPLACE `aggregate_chat_table` SET `chatId` = ?,`userId` = ?,`id` = ?,`pushType` = ?,`friendType` = ?,`wechatType` = ?,`logId` = ?,`msgId` = ?,`isSend` = ?,`sendStatus` = ?,`updateTime` = ?,`failuresNumber` = ?,`isOnlyAuto` = ?,`cusWxId` = ?,`cusWxAlias` = ?,`cusPhone` = ?,`cusRemark` = ?,`cusNickName` = ?,`userWxId` = ?,`userWxAlias` = ?,`userWxName` = ?,`quoteMessageNickName` = ?,`quoteMessageCompanyNickName` = ?,`quoteInfo` = ?,`sendName` = ?,`sendCompanyName` = ?,`msgContentList` = ?,`index` = ? WHERE `chatId` = ?";
    }
}
