package com.yunke.module_db.dao;
 class ScriptDao_Impl$5 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.module_db.dao.ScriptDao_Impl this$0;

    public ScriptDao_Impl$5(com.yunke.module_db.dao.ScriptDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM script where parent_id = ?";
    }
}
