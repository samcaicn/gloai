package com.yunke.home.model.db.livetask;
 class LiveTaskDao_Impl$10 extends androidx.room.EntityDeletionOrUpdateAdapter {
    final synthetic com.yunke.home.model.db.livetask.LiveTaskDao_Impl this$0;

    public LiveTaskDao_Impl$10(com.yunke.home.model.db.livetask.LiveTaskDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.home.model.db.livetask.LiveTaskDetailEntity p5)
    {
        p4.bindString(1, p5.getId());
        p4.bindString(2, p5.getName());
        p4.bindLong(3, p5.getStartTime());
        p4.bindLong(4, p5.getEndTime());
        p4.bindLong(5, p5.getDuration());
        p4.bindString(6, p5.getSourceUrl());
        if (p5.getTranscodeUrl() != null) {
            p4.bindString(7, p5.getTranscodeUrl());
        } else {
            p4.bindNull(7);
        }
        p4.bindLong(8, ((long) p5.getWidth()));
        p4.bindLong(9, ((long) p5.getHeight()));
        p4.bindLong(10, ((long) p5.isAudio()));
        if (p5.getAspect() != null) {
            p4.bindString(11, p5.getAspect());
        } else {
            p4.bindNull(11);
        }
        p4.bindLong(12, ((long) p5.getPortrait()));
        p4.bindLong(13, p5.getTaskId());
        p4.bindLong(14, ((long) p5.isDownloadCompleted()));
        p4.bindString(15, p5.getId());
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.home.model.db.livetask.LiveTaskDetailEntity) p2));
        return;
    }

    public String createQuery()
    {
        return "UPDATE `live_task_detail` SET `id` = ?,`name` = ?,`startTime` = ?,`endTime` = ?,`duration` = ?,`sourceUrl` = ?,`transcodeUrl` = ?,`width` = ?,`height` = ?,`isAudio` = ?,`aspect` = ?,`portrait` = ?,`taskId` = ?,`isDownloadCompleted` = ? WHERE `id` = ?";
    }
}
