package com.yunke.api.home.model;
 class ScriptDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.api.home.model.ScriptDao_Impl this$0;

    public ScriptDao_Impl$2(com.yunke.api.home.model.ScriptDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE script_table SET content = ? WHERE id = ?";
    }
}
