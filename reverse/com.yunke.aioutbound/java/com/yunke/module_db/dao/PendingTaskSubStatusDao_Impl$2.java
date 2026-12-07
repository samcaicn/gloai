package com.yunke.module_db.dao;
 class PendingTaskSubStatusDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.module_db.dao.PendingTaskSubStatusDao_Impl this$0;

    public PendingTaskSubStatusDao_Impl$2(com.yunke.module_db.dao.PendingTaskSubStatusDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE pending_task_sub_status SET kind = ?, connected = ?, unconnected_times = ?, last_call_time = ?, update_time = ? WHERE task_sub_id = ? AND cellphone = ?";
    }
}
