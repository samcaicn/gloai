package com.yunke.repository.db.dao;
 class TokerTiktokLocalityLookHistoryDao_Impl$2 extends androidx.room.EntityDeletionOrUpdateAdapter {
    final synthetic com.yunke.repository.db.dao.TokerTiktokLocalityLookHistoryDao_Impl this$0;

    TokerTiktokLocalityLookHistoryDao_Impl$2(com.yunke.repository.db.dao.TokerTiktokLocalityLookHistoryDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel p5)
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
        if (p5.getComment() != null) {
            p4.bindString(5, p5.getComment());
        } else {
            p4.bindNull(5);
        }
        if (p5.getTime() != null) {
            p4.bindString(6, p5.getTime());
        } else {
            p4.bindNull(6);
        }
        if (p5.getLikeNumber() != null) {
            p4.bindString(7, p5.getLikeNumber());
        } else {
            p4.bindNull(7);
        }
        if (p5.getCollectNumber() != null) {
            p4.bindString(8, p5.getCollectNumber());
        } else {
            p4.bindNull(8);
        }
        if (p5.getCommentNumber() != null) {
            p4.bindString(9, p5.getCommentNumber());
        } else {
            p4.bindNull(9);
        }
        if (p5.getShareNumber() != null) {
            p4.bindString(10, p5.getShareNumber());
        } else {
            p4.bindNull(10);
        }
        p4.bindLong(11, ((long) p5.getId()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel) p2));
        return;
    }

    public String createQuery()
    {
        return "UPDATE OR ABORT `toker_tiktok_locality_look_history_table` SET `id` = ?,`uid` = ?,`key` = ?,`name` = ?,`comment` = ?,`time` = ?,`likeNumber` = ?,`collectNumber` = ?,`commentNumber` = ?,`shareNumber` = ? WHERE `id` = ?";
    }
}
