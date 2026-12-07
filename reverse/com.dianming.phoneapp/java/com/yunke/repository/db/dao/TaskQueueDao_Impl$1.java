package com.yunke.repository.db.dao;
 class TaskQueueDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.TaskQueueDao_Impl this$0;

    TaskQueueDao_Impl$1(com.yunke.repository.db.dao.TaskQueueDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.repository.db.table.TaskQueueModel p5)
    {
        p4.bindLong(1, ((long) p5.getId()));
        if (p5.getUserId() != null) {
            p4.bindString(2, p5.getUserId());
        } else {
            p4.bindNull(2);
        }
        if (p5.getTaskKey() != null) {
            p4.bindString(3, p5.getTaskKey());
        } else {
            p4.bindNull(3);
        }
        if (p5.getTaskType() != null) {
            p4.bindString(4, p5.getTaskType());
        } else {
            p4.bindNull(4);
        }
        if (p5.getTaskEntity() != null) {
            p4.bindString(5, p5.getTaskEntity());
        } else {
            p4.bindNull(5);
        }
        String v5_2 = com.yunke.repository.db.dao.TaskQueueDao_Impl.a(this.this$0).fromArrayList(p5.getSendPeople());
        if (v5_2 != null) {
            p4.bindString(6, v5_2);
            return;
        } else {
            p4.bindNull(6);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.TaskQueueModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `task_queue_table` (`id`,`userId`,`taskKey`,`taskType`,`taskEntity`,`sendPeople`) VALUES (nullif(?, 0),?,?,?,?,?)";
    }
}
