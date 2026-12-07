package com.yunke.module_db.dao;
 class ScriptTagDao_Impl$2 extends androidx.room.EntityDeletionOrUpdateAdapter {
    final synthetic com.yunke.module_db.dao.ScriptTagDao_Impl this$0;

    public ScriptTagDao_Impl$2(com.yunke.module_db.dao.ScriptTagDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p3, com.yunke.module_db.bean.ScriptTagDbBean p4)
    {
        p3.bindLong(1, p4.getId());
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.module_db.bean.ScriptTagDbBean) p2));
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM `script_tag` WHERE `_id` = ?";
    }
}
