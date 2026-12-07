package com.yunke.repository.db.dao;
 class TaskWindowsDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.TaskWindowsDao_Impl this$0;

    TaskWindowsDao_Impl$1(com.yunke.repository.db.dao.TaskWindowsDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.repository.db.table.TaskWindowsModel p5)
    {
        if (p5.getUserId() != null) {
            p4.bindString(1, p5.getUserId());
        } else {
            p4.bindNull(1);
        }
        if (p5.getTaskKey() != null) {
            p4.bindString(2, p5.getTaskKey());
        } else {
            p4.bindNull(2);
        }
        if (p5.getTaskEntityJson() != null) {
            p4.bindString(3, p5.getTaskEntityJson());
        } else {
            p4.bindNull(3);
        }
        p4.bindLong(4, p5.getCreateTime());
        if (p5.getTaskTypeQ() != null) {
            p4.bindString(5, p5.getTaskTypeQ());
            return;
        } else {
            p4.bindNull(5);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.TaskWindowsModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR IGNORE INTO `task_windows_table` (`userId`,`taskKey`,`taskEntityJson`,`createTime`,`taskTypeQ`) VALUES (?,?,?,?,?)";
    }
}
