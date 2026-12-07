package com.yunke.module_db.dao;
 class PromptDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.module_db.dao.PromptDao_Impl this$0;

    public PromptDao_Impl$1(com.yunke.module_db.dao.PromptDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p3, com.yunke.module_db.bean.PromptDbBean p4)
    {
        if (p4.getName() != null) {
            p3.bindString(1, p4.getName());
        } else {
            p3.bindNull(1);
        }
        if (p4.getContent() != null) {
            p3.bindString(2, p4.getContent());
        } else {
            p3.bindNull(2);
        }
        p3.bindLong(3, p4.getCreateTime());
        p3.bindLong(4, p4.getId());
        if (p4.getRemark() != null) {
            p3.bindString(5, p4.getRemark());
        } else {
            p3.bindNull(5);
        }
        p3.bindLong(6, ((long) p4.getDataSource()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.module_db.bean.PromptDbBean) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR ABORT INTO `prompt` (`name`,`content`,`create_time`,`_id`,`remark`,`data_source`) VALUES (?,?,?,nullif(?, 0),?,?)";
    }
}
