package com.yunke.repository.db.dao;
 class GptChatHistoryDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.GptChatHistoryDao_Impl this$0;

    GptChatHistoryDao_Impl$1(com.yunke.repository.db.dao.GptChatHistoryDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.repository.db.table.GptChatHistoryModel p5)
    {
        if (p5.getId() != null) {
            p4.bindString(1, p5.getId());
        } else {
            p4.bindNull(1);
        }
        if (p5.getUserId() != null) {
            p4.bindString(2, p5.getUserId());
        } else {
            p4.bindNull(2);
        }
        if (p5.getChat() != null) {
            p4.bindString(3, p5.getChat());
        } else {
            p4.bindNull(3);
        }
        Long v5_2 = com.yunke.repository.db.dao.GptChatHistoryDao_Impl.a(this.this$0).dateToTimestamp(p5.getUpdateDate());
        if (v5_2 != null) {
            p4.bindLong(4, v5_2.longValue());
            return;
        } else {
            p4.bindNull(4);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.GptChatHistoryModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `gpt_chat_history_table` (`id`,`userId`,`chat`,`updateDate`) VALUES (?,?,?,?)";
    }
}
