package com.yunke.repository.db.dao;
 class ChatGptDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.ChatGptDao_Impl this$0;

    ChatGptDao_Impl$1(com.yunke.repository.db.dao.ChatGptDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.repository.db.table.ChatGptModel p6)
    {
        if (p6.getId() != null) {
            p5.bindLong(1, ((long) p6.getId().intValue()));
        } else {
            p5.bindNull(1);
        }
        if (p6.getMessage() != null) {
            p5.bindString(2, p6.getMessage());
        } else {
            p5.bindNull(2);
        }
        if (p6.getUserId() != null) {
            p5.bindString(3, p6.getUserId());
        } else {
            p5.bindNull(3);
        }
        p5.bindLong(4, ((long) p6.getType()));
        String v0_9 = com.yunke.repository.db.dao.ChatGptDao_Impl.a(this.this$0).dateToTimestamp(p6.getCreateTime());
        if (v0_9 != null) {
            p5.bindLong(5, v0_9.longValue());
        } else {
            p5.bindNull(5);
        }
        if (p6.getKey() != null) {
            p5.bindString(6, p6.getKey());
            return;
        } else {
            p5.bindNull(6);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.ChatGptModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `chat_gpt_table` (`id`,`message`,`userId`,`type`,`createTime`,`key`) VALUES (?,?,?,?,?,?)";
    }
}
