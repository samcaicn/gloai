package com.yunke.repository.db.dao;
 class AutoSendFriendsDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.AutoSendFriendsDao_Impl this$0;

    AutoSendFriendsDao_Impl$1(com.yunke.repository.db.dao.AutoSendFriendsDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.repository.db.table.AutoSendFriendsModel p5)
    {
        p4.bindLong(1, ((long) p5.getId()));
        if (p5.getUserId() != null) {
            p4.bindString(2, p5.getUserId());
        } else {
            p4.bindNull(2);
        }
        if (p5.getFriendName() != null) {
            p4.bindString(3, p5.getFriendName());
        } else {
            p4.bindNull(3);
        }
        Long v5_2 = com.yunke.repository.db.dao.AutoSendFriendsDao_Impl.a(this.this$0).dateToTimestamp(p5.getSendDate());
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
        this.bind(p1, ((com.yunke.repository.db.table.AutoSendFriendsModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `auto_send_friends_table` (`id`,`userId`,`friendName`,`sendDate`) VALUES (nullif(?, 0),?,?,?)";
    }
}
