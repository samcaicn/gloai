package com.yunke.module_db.dao;
 class CallConfigDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.module_db.dao.CallConfigDao_Impl this$0;

    public CallConfigDao_Impl$1(com.yunke.module_db.dao.CallConfigDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p3, com.yunke.module_db.bean.CallConfigDbBean p4)
    {
        if (p4.getConfig() != null) {
            p3.bindString(1, p4.getConfig());
        } else {
            p3.bindNull(1);
        }
        p3.bindLong(2, ((long) p4.getCallType()));
        if (p4.getNewConfig() != null) {
            p3.bindString(3, p4.getNewConfig());
        } else {
            p3.bindNull(3);
        }
        p3.bindLong(4, p4.getCreateTime());
        p3.bindLong(5, p4.getId());
        if (p4.getRemark() != null) {
            p3.bindString(6, p4.getRemark());
        } else {
            p3.bindNull(6);
        }
        p3.bindLong(7, p4.getEndTime());
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.module_db.bean.CallConfigDbBean) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `call_config` (`setting_config`,`call_type`,`setting_config_new`,`create_time`,`_id`,`remark`,`end_time`) VALUES (?,?,?,?,nullif(?, 0),?,?)";
    }
}
