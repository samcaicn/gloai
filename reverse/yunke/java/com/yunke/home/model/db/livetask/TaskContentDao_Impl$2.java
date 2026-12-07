package com.yunke.home.model.db.livetask;
 class TaskContentDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.home.model.db.livetask.TaskContentDao_Impl this$0;

    public TaskContentDao_Impl$2(com.yunke.home.model.db.livetask.TaskContentDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE TASK_CONTENT SET status = ? WHERE liveTaskId = ? AND liveTaskId != \'\'";
    }
}
