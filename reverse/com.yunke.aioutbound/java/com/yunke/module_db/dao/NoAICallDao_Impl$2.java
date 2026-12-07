package com.yunke.module_db.dao;
 class NoAICallDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.module_db.dao.NoAICallDao_Impl this$0;

    public NoAICallDao_Impl$2(com.yunke.module_db.dao.NoAICallDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE no_ai_call SET end_time = ? WHERE _id = ? AND end_time = 0";
    }
}
