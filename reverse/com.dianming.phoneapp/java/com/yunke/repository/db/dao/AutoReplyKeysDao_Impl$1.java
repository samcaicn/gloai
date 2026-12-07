package com.yunke.repository.db.dao;
 class AutoReplyKeysDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.AutoReplyKeysDao_Impl this$0;

    AutoReplyKeysDao_Impl$1(com.yunke.repository.db.dao.AutoReplyKeysDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.repository.db.table.AutoReplyKeysModel p6)
    {
        p5.bindLong(1, ((long) p6.getId()));
        if (p6.getUserId() != null) {
            p5.bindString(2, p6.getUserId());
        } else {
            p5.bindNull(2);
        }
        p5.bindLong(3, ((long) p6.getGroupId()));
        p5.bindLong(4, ((long) p6.getMatchModel()));
        if (p6.getKey() != null) {
            p5.bindString(5, p6.getKey());
        } else {
            p5.bindNull(5);
        }
        int v0_11 = com.yunke.repository.db.dao.AutoReplyKeysDao_Impl.a(this.this$0).dateToTimestamp(p6.getCreateTime());
        if (v0_11 != 0) {
            p5.bindLong(6, v0_11.longValue());
        } else {
            p5.bindNull(6);
        }
        Long v6_2 = com.yunke.repository.db.dao.AutoReplyKeysDao_Impl.a(this.this$0).dateToTimestamp(p6.getUpdateTime());
        if (v6_2 != null) {
            p5.bindLong(7, v6_2.longValue());
            return;
        } else {
            p5.bindNull(7);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.AutoReplyKeysModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `auto_reply_keys_table` (`id`,`userId`,`groupId`,`matchModel`,`key`,`createTime`,`updateTime`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
    }
}
