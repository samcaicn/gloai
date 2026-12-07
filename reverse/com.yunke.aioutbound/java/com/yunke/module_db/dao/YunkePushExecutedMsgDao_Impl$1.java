package com.yunke.module_db.dao;
 class YunkePushExecutedMsgDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.module_db.dao.YunkePushExecutedMsgDao_Impl this$0;

    public YunkePushExecutedMsgDao_Impl$1(com.yunke.module_db.dao.YunkePushExecutedMsgDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p3, com.yunke.module_db.bean.YunkePushExecutedMsgRecord p4)
    {
        if (p4.getUserId() != null) {
            p3.bindString(1, p4.getUserId());
        } else {
            p3.bindNull(1);
        }
        if (p4.getMsgId() != null) {
            p3.bindString(2, p4.getMsgId());
        } else {
            p3.bindNull(2);
        }
        p3.bindLong(3, p4.getExecutedAt());
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.module_db.bean.YunkePushExecutedMsgRecord) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `yunke_push_executed_msg` (`user_id`,`msg_id`,`executed_at`) VALUES (?,?,?)";
    }
}
