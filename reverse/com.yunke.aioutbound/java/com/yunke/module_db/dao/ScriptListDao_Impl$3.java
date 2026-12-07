package com.yunke.module_db.dao;
 class ScriptListDao_Impl$3 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.module_db.dao.ScriptListDao_Impl this$0;

    public ScriptListDao_Impl$3(com.yunke.module_db.dao.ScriptListDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM script_list where data_source = ?";
    }
}
