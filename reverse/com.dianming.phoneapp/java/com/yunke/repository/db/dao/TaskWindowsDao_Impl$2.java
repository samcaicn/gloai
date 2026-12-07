package com.yunke.repository.db.dao;
 class TaskWindowsDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.TaskWindowsDao_Impl this$0;

    TaskWindowsDao_Impl$2(com.yunke.repository.db.dao.TaskWindowsDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM task_windows_table WHERE userId = ? AND taskKey = ?";
    }
}
