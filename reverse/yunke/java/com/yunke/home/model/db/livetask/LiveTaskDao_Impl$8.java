package com.yunke.home.model.db.livetask;
 class LiveTaskDao_Impl$8 extends androidx.room.EntityDeletionOrUpdateAdapter {
    final synthetic com.yunke.home.model.db.livetask.LiveTaskDao_Impl this$0;

    public LiveTaskDao_Impl$8(com.yunke.home.model.db.livetask.LiveTaskDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.home.model.db.livetask.LiveTaskEntity p5)
    {
        p4.bindLong(1, p5.getTaskId());
        if (p5.getName() != null) {
            p4.bindString(2, p5.getName());
        } else {
            p4.bindNull(2);
        }
        p4.bindString(3, p5.getRoomCode());
        p4.bindString(4, p5.getRoomNumber());
        p4.bindLong(5, p5.getStartTime());
        p4.bindLong(6, p5.getEndTime());
        p4.bindLong(7, p5.getDuration());
        p4.bindLong(8, ((long) p5.getLiveRadio()));
        p4.bindLong(9, ((long) p5.getAutoStart()));
        p4.bindString(10, p5.getDate());
        p4.bindLong(11, ((long) p5.isCreateByUser()));
        p4.bindLong(12, ((long) p5.getStopByUser()));
        p4.bindLong(13, ((long) p5.getLivePlatform()));
        if (p5.getLiveTitle() != null) {
            p4.bindString(14, p5.getLiveTitle());
        } else {
            p4.bindNull(14);
        }
        if (p5.getLiveUrl() != null) {
            p4.bindString(15, p5.getLiveUrl());
        } else {
            p4.bindNull(15);
        }
        p4.bindLong(16, ((long) p5.getType()));
        p4.bindLong(17, p5.getTaskId());
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.home.model.db.livetask.LiveTaskEntity) p2));
        return;
    }

    public String createQuery()
    {
        return "UPDATE `live_task` SET `taskId` = ?,`name` = ?,`roomCode` = ?,`roomNumber` = ?,`startTime` = ?,`endTime` = ?,`duration` = ?,`liveRadio` = ?,`autoStart` = ?,`date` = ?,`isCreateByUser` = ?,`stopByUser` = ?,`livePlatform` = ?,`liveTitle` = ?,`liveUrl` = ?,`type` = ? WHERE `taskId` = ?";
    }
}
