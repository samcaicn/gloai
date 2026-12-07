package com.yunke.module_db.dao;
 class NoAICallDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.module_db.dao.NoAICallDao_Impl this$0;

    public NoAICallDao_Impl$1(com.yunke.module_db.dao.NoAICallDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p3, com.yunke.module_db.bean.NoAICallDbBean p4)
    {
        if (p4.getPhone() != null) {
            p3.bindString(1, p4.getPhone());
        } else {
            p3.bindNull(1);
        }
        p3.bindLong(2, p4.getStartTime());
        p3.bindLong(3, p4.getEndTime());
        p3.bindLong(4, p4.getId());
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.module_db.bean.NoAICallDbBean) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `no_ai_call` (`phone`,`start_time`,`end_time`,`_id`) VALUES (?,?,?,nullif(?, 0))";
    }
}
