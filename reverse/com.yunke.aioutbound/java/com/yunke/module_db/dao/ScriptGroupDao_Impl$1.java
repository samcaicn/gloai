package com.yunke.module_db.dao;
 class ScriptGroupDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.module_db.dao.ScriptGroupDao_Impl this$0;

    public ScriptGroupDao_Impl$1(com.yunke.module_db.dao.ScriptGroupDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p3, com.yunke.module_db.bean.ScriptGroupDbBean p4)
    {
        if (p4.getName() != null) {
            p3.bindString(1, p4.getName());
        } else {
            p3.bindNull(1);
        }
        p3.bindLong(2, p4.getCreateTime());
        p3.bindLong(3, p4.getId());
        p3.bindLong(4, ((long) p4.getCallType()));
        p3.bindLong(5, p4.getServerId());
        p3.bindLong(6, ((long) p4.getDataSource()));
        p3.bindLong(7, ((long) p4.getStatus()));
        if (p4.getRemark() != null) {
            p3.bindString(8, p4.getRemark());
        } else {
            p3.bindNull(8);
        }
        p3.bindLong(9, ((long) p4.getPosition()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.module_db.bean.ScriptGroupDbBean) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR ABORT INTO `script_group` (`name`,`create_time`,`_id`,`call_type`,`server_id`,`data_source`,`status`,`remark`,`position`) VALUES (?,?,nullif(?, 0),?,?,?,?,?,?)";
    }
}
