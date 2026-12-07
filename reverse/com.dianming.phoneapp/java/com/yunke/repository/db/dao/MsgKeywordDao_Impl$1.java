package com.yunke.repository.db.dao;
 class MsgKeywordDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.MsgKeywordDao_Impl this$0;

    MsgKeywordDao_Impl$1(com.yunke.repository.db.dao.MsgKeywordDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.repository.db.table.MsgKeywordModel p6)
    {
        p5.bindLong(1, ((long) p6.get_id()));
        if (p6.getCombinationMsg() != null) {
            p5.bindString(2, p6.getCombinationMsg());
        } else {
            p5.bindNull(2);
        }
        String v0_4 = com.yunke.repository.db.dao.MsgKeywordDao_Impl.a(this.this$0).dateToTimestamp(p6.getScreenshotTime());
        if (v0_4 != null) {
            p5.bindLong(3, v0_4.longValue());
        } else {
            p5.bindNull(3);
        }
        if (p6.getRoomid() != null) {
            p5.bindString(4, p6.getRoomid());
        } else {
            p5.bindNull(4);
        }
        if (p6.getToNickName() != null) {
            p5.bindString(5, p6.getToNickName());
        } else {
            p5.bindNull(5);
        }
        if (p6.getUserWxNickName() != null) {
            p5.bindString(6, p6.getUserWxNickName());
        } else {
            p5.bindNull(6);
        }
        if (p6.getCustomerWxNickName() != null) {
            p5.bindString(7, p6.getCustomerWxNickName());
        } else {
            p5.bindNull(7);
        }
        if (p6.getMessage() != null) {
            p5.bindString(8, p6.getMessage());
        } else {
            p5.bindNull(8);
        }
        p5.bindLong(9, ((long) p6.getType()));
        if (p6.getPackageName() != null) {
            p5.bindString(10, p6.getPackageName());
        } else {
            p5.bindNull(10);
        }
        if (p6.getKeyword() != null) {
            p5.bindString(11, p6.getKeyword());
        } else {
            p5.bindNull(11);
        }
        if (p6.getScriptLibraryId() != null) {
            p5.bindString(12, p6.getScriptLibraryId());
            return;
        } else {
            p5.bindNull(12);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.MsgKeywordModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR ABORT INTO `msg_keyword_model` (`_id`,`combinationMsg`,`screenshotTime`,`roomid`,`toNickName`,`userWxNickName`,`customerWxNickName`,`message`,`type`,`packageName`,`keyword`,`scriptLibraryId`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
    }
}
