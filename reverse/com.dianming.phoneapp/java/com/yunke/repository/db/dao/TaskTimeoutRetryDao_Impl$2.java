package com.yunke.repository.db.dao;
 class TaskTimeoutRetryDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.TaskTimeoutRetryDao_Impl this$0;

    TaskTimeoutRetryDao_Impl$2(com.yunke.repository.db.dao.TaskTimeoutRetryDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "update task_timeout_retry_table set retryCount=? where userId=? and taskType=? and taskKey=? and taskFriendKey=?";
    }
}
