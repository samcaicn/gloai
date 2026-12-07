package com.yunke.rpa.model.db.dao;
 class LiveFollowDao_Impl$2 extends androidx.room.EntityDeletionOrUpdateAdapter {
    final synthetic com.yunke.rpa.model.db.dao.LiveFollowDao_Impl this$0;

    public LiveFollowDao_Impl$2(com.yunke.rpa.model.db.dao.LiveFollowDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.rpa.model.db.FollowEntity p5)
    {
        p4.bindLong(1, ((long) p5.getId()));
        p4.bindLong(2, p5.getTaskId());
        p4.bindString(3, p5.getNickname());
        p4.bindLong(4, p5.getTotal());
        int v3_3 = com.yunke.rpa.model.db.dao.LiveFollowDao_Impl.a(this.this$0).dateToTimestamp(p5.getRecordTime());
        if (v3_3 != 0) {
            p4.bindLong(5, v3_3.longValue());
        } else {
            p4.bindNull(5);
        }
        p4.bindLong(6, ((long) p5.isUpload()));
        p4.bindLong(7, ((long) p5.getId()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.rpa.model.db.FollowEntity) p2));
        return;
    }

    public String createQuery()
    {
        return "UPDATE `live_follow_table` SET `id` = ?,`taskId` = ?,`nickname` = ?,`total` = ?,`recordTime` = ?,`isUpload` = ? WHERE `id` = ?";
    }
}
