package com.yunke.module_db.dao;
 class ScriptTagDao_Impl$7 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.module_db.dao.ScriptTagDao_Impl this$0;

    public ScriptTagDao_Impl$7(com.yunke.module_db.dao.ScriptTagDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE  script_tag set status = ? where script_id = ?";
    }
}
