package com.yunke.home.model.db.livetask;
 class LiveInfoDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.home.model.db.livetask.LiveInfoDao_Impl this$0;

    public LiveInfoDao_Impl$1(com.yunke.home.model.db.livetask.LiveInfoDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p3, com.yunke.home.model.db.livetask.LiveInfoEntity p4)
    {
        p3.bindLong(1, p4.getTaskId());
        p3.bindString(2, p4.getLiveTaskId());
        p3.bindLong(3, p4.getStartTime());
        p3.bindLong(4, p4.getEndTime());
        p3.bindLong(5, p4.getDuration());
        p3.bindLong(6, ((long) p4.getStatus()));
        p3.bindLong(7, ((long) p4.getLivePlatform()));
        p3.bindString(8, p4.getContent());
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.home.model.db.livetask.LiveInfoEntity) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `live_info` (`taskId`,`liveTaskId`,`startTime`,`endTime`,`duration`,`status`,`livePlatform`,`content`) VALUES (?,?,?,?,?,?,?,?)";
    }
}
