package com.yunke.home.model.db.livetask;
 class TaskContentDao_Impl$7 extends androidx.room.EntityDeletionOrUpdateAdapter {
    final synthetic com.yunke.home.model.db.livetask.TaskContentDao_Impl this$0;

    public TaskContentDao_Impl$7(com.yunke.home.model.db.livetask.TaskContentDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p3, com.yunke.home.model.db.livetask.TaskContent p4)
    {
        p3.bindLong(1, p4.getTaskId());
        p3.bindString(2, p4.getLiveTaskId());
        p3.bindLong(3, p4.getStartTime());
        p3.bindLong(4, p4.getEndTime());
        p3.bindLong(5, p4.getDuration());
        p3.bindLong(6, ((long) p4.getStatus()));
        p3.bindLong(7, ((long) p4.getLivePlatform()));
        p3.bindString(8, p4.getContent());
        p3.bindLong(9, p4.getTaskId());
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.home.model.db.livetask.TaskContent) p2));
        return;
    }

    public String createQuery()
    {
        return "UPDATE `task_content` SET `taskId` = ?,`liveTaskId` = ?,`startTime` = ?,`endTime` = ?,`duration` = ?,`status` = ?,`livePlatform` = ?,`content` = ? WHERE `taskId` = ?";
    }
}
