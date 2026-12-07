package com.yunke.repository.db.dao;
 class TaskTimeoutRetryDao_Impl$4 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.TaskTimeoutRetryDao_Impl this$0;

    TaskTimeoutRetryDao_Impl$4(com.yunke.repository.db.dao.TaskTimeoutRetryDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "delete from task_timeout_retry_table where userId=? and taskType=? and taskKey=? and taskFriendKey=?";
    }
}
