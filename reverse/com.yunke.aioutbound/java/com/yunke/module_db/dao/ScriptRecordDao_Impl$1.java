package com.yunke.module_db.dao;
 class ScriptRecordDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.module_db.dao.ScriptRecordDao_Impl this$0;

    public ScriptRecordDao_Impl$1(com.yunke.module_db.dao.ScriptRecordDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p3, com.yunke.module_db.bean.ScriptRecordDbBean p4)
    {
        p3.bindLong(1, p4.getScriptId());
        p3.bindLong(2, p4.getServerId());
        p3.bindLong(3, ((long) p4.getType()));
        if (p4.getPath() != null) {
            p3.bindString(4, p4.getPath());
        } else {
            p3.bindNull(4);
        }
        if (p4.getTextContent() != null) {
            p3.bindString(5, p4.getTextContent());
        } else {
            p3.bindNull(5);
        }
        p3.bindLong(6, p4.getCreateTime());
        p3.bindLong(7, p4.getId());
        p3.bindLong(8, ((long) p4.getCallType()));
        p3.bindLong(9, ((long) p4.getDataSource()));
        p3.bindLong(10, ((long) p4.getDuration()));
        p3.bindLong(11, ((long) p4.getStatus()));
        if (p4.getRemark() != null) {
            p3.bindString(12, p4.getRemark());
        } else {
            p3.bindNull(12);
        }
        p3.bindLong(13, ((long) p4.getPosition()));
        if (p4.getClonePath() != null) {
            p3.bindString(14, p4.getClonePath());
        } else {
            p3.bindNull(14);
        }
        p3.bindLong(15, ((long) p4.getCloneDuration()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.module_db.bean.ScriptRecordDbBean) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `script_record` (`script_id`,`server_id`,`type`,`path`,`text_content`,`create_time`,`_id`,`call_type`,`data_source`,`duration`,`status`,`remark`,`position`,`clone_path`,`clone_duration`) VALUES (?,?,?,?,?,?,nullif(?, 0),?,?,?,?,?,?,?,?)";
    }
}
