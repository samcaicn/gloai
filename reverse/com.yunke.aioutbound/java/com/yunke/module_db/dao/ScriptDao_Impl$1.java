package com.yunke.module_db.dao;
 class ScriptDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.module_db.dao.ScriptDao_Impl this$0;

    public ScriptDao_Impl$1(com.yunke.module_db.dao.ScriptDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p3, com.yunke.module_db.bean.ScriptDbBean p4)
    {
        p3.bindLong(1, p4.getParentId());
        if (p4.getType() != null) {
            p3.bindString(2, p4.getType());
        } else {
            p3.bindNull(2);
        }
        if (p4.getName() != null) {
            p3.bindString(3, p4.getName());
        } else {
            p3.bindNull(3);
        }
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
        p3.bindLong(8, ((long) p4.getStatus()));
        if (p4.getRemark() != null) {
            p3.bindString(9, p4.getRemark());
        } else {
            p3.bindNull(9);
        }
        p3.bindLong(10, ((long) p4.getPosition()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.module_db.bean.ScriptDbBean) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `script` (`parent_id`,`type`,`name`,`path`,`text_content`,`create_time`,`_id`,`status`,`remark`,`position`) VALUES (?,?,?,?,?,?,nullif(?, 0),?,?,?)";
    }
}
