package com.yunke.module_db.dao;
 class PendingTaskSubStatusDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.module_db.dao.PendingTaskSubStatusDao_Impl this$0;

    public PendingTaskSubStatusDao_Impl$1(com.yunke.module_db.dao.PendingTaskSubStatusDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.module_db.bean.PendingTaskSubStatusRecord p5)
    {
        p4.bindLong(1, p5.getId());
        if (p5.getTaskSubId() != null) {
            p4.bindString(2, p5.getTaskSubId());
        } else {
            p4.bindNull(2);
        }
        if (p5.getCellphone() != null) {
            p4.bindString(3, p5.getCellphone());
        } else {
            p4.bindNull(3);
        }
        p4.bindLong(4, p5.getCreateTime());
        p4.bindLong(5, p5.getUpdateTime());
        p4.bindLong(6, ((long) p5.getKind()));
        p4.bindLong(7, ((long) p5.getConnected()));
        p4.bindLong(8, ((long) p5.getUnconnectedTimes()));
        p4.bindLong(9, p5.getLastCallTime());
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.module_db.bean.PendingTaskSubStatusRecord) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `pending_task_sub_status` (`_id`,`task_sub_id`,`cellphone`,`create_time`,`update_time`,`kind`,`connected`,`unconnected_times`,`last_call_time`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
    }
}
