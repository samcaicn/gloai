package com.yunke.module_db.dao;
 class ScriptTagDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.module_db.dao.ScriptTagDao_Impl this$0;

    public ScriptTagDao_Impl$1(com.yunke.module_db.dao.ScriptTagDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p3, com.yunke.module_db.bean.ScriptTagDbBean p4)
    {
        p3.bindLong(1, p4.getScriptId());
        if (p4.getName() != null) {
            p3.bindString(2, p4.getName());
        } else {
            p3.bindNull(2);
        }
        p3.bindLong(3, p4.getCreateTime());
        p3.bindLong(4, p4.getId());
        p3.bindLong(5, ((long) p4.getCallType()));
        p3.bindLong(6, ((long) p4.getDataSource()));
        p3.bindLong(7, ((long) p4.getStatus()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.module_db.bean.ScriptTagDbBean) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR ABORT INTO `script_tag` (`script_id`,`name`,`create_time`,`_id`,`call_type`,`data_source`,`status`) VALUES (?,?,?,nullif(?, 0),?,?,?)";
    }
}
