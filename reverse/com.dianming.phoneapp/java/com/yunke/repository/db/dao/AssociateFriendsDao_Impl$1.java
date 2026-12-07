package com.yunke.repository.db.dao;
 class AssociateFriendsDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.AssociateFriendsDao_Impl this$0;

    AssociateFriendsDao_Impl$1(com.yunke.repository.db.dao.AssociateFriendsDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.repository.db.table.AssociateFriendsModel p5)
    {
        p4.bindLong(1, ((long) p5.getId()));
        if (p5.getResult() != null) {
            p4.bindString(2, p5.getResult());
        } else {
            p4.bindNull(2);
        }
        p4.bindLong(3, ((long) p5.getPushState()));
        Long v5_2 = com.yunke.repository.db.dao.AssociateFriendsDao_Impl.a(this.this$0).dateToTimestamp(p5.getCreateTime());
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
        this.bind(p1, ((com.yunke.repository.db.table.AssociateFriendsModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `task_result_table` (`id`,`result`,`pushState`,`createTime`) VALUES (nullif(?, 0),?,?,?)";
    }
}
