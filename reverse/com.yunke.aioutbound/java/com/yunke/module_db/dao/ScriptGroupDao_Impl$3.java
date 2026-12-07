package com.yunke.module_db.dao;
 class ScriptGroupDao_Impl$3 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.module_db.dao.ScriptGroupDao_Impl this$0;

    public ScriptGroupDao_Impl$3(com.yunke.module_db.dao.ScriptGroupDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM script_group where data_source = ?";
    }
}
