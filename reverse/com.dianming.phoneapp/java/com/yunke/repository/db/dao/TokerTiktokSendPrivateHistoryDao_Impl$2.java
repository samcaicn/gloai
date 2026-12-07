package com.yunke.repository.db.dao;
 class TokerTiktokSendPrivateHistoryDao_Impl$2 extends androidx.room.EntityDeletionOrUpdateAdapter {
    final synthetic com.yunke.repository.db.dao.TokerTiktokSendPrivateHistoryDao_Impl this$0;

    TokerTiktokSendPrivateHistoryDao_Impl$2(com.yunke.repository.db.dao.TokerTiktokSendPrivateHistoryDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.repository.db.table.TokerTiktokSendPrivateHistoryModel p5)
    {
        p4.bindLong(1, ((long) p5.getId()));
        if (p5.getUid() != null) {
            p4.bindString(2, p5.getUid());
        } else {
            p4.bindNull(2);
        }
        if (p5.getKey() != null) {
            p4.bindString(3, p5.getKey());
        } else {
            p4.bindNull(3);
        }
        if (p5.getName() != null) {
            p4.bindString(4, p5.getName());
        } else {
            p4.bindNull(4);
        }
        p4.bindLong(5, ((long) p5.getId()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.TokerTiktokSendPrivateHistoryModel) p2));
        return;
    }

    public String createQuery()
    {
        return "UPDATE OR ABORT `toker_tiktok_send_private_history_table` SET `id` = ?,`uid` = ?,`key` = ?,`name` = ? WHERE `id` = ?";
    }
}
