package com.yunke.repository.db.dao;
 class TaskTimeoutRetryDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.TaskTimeoutRetryDao_Impl this$0;

    TaskTimeoutRetryDao_Impl$1(com.yunke.repository.db.dao.TaskTimeoutRetryDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.repository.db.table.TaskTimeoutRetryModel p6)
    {
        if (p6.getId() != null) {
            p5.bindLong(1, ((long) p6.getId().intValue()));
        } else {
            p5.bindNull(1);
        }
        if (p6.getUserId() != null) {
            p5.bindString(2, p6.getUserId());
        } else {
            p5.bindNull(2);
        }
        if (p6.getTaskType() != null) {
            p5.bindString(3, p6.getTaskType());
        } else {
            p5.bindNull(3);
        }
        if (p6.getTaskCompleteBodyJson() != null) {
            p5.bindString(4, p6.getTaskCompleteBodyJson());
        } else {
            p5.bindNull(4);
        }
        if (p6.getRetryCount() != null) {
            p5.bindLong(5, ((long) p6.getRetryCount().intValue()));
        } else {
            p5.bindNull(5);
        }
        if (p6.getTaskKey() != null) {
            p5.bindString(6, p6.getTaskKey());
        } else {
            p5.bindNull(6);
        }
        if (p6.getTaskFriendKey() != null) {
            p5.bindString(7, p6.getTaskFriendKey());
            return;
        } else {
            p5.bindNull(7);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.TaskTimeoutRetryModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `task_timeout_retry_table` (`id`,`userId`,`taskType`,`taskCompleteBodyJson`,`retryCount`,`taskKey`,`taskFriendKey`) VALUES (?,?,?,?,?,?,?)";
    }
}
