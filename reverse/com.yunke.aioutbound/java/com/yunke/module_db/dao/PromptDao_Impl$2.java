package com.yunke.module_db.dao;
 class PromptDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.module_db.dao.PromptDao_Impl this$0;

    public PromptDao_Impl$2(com.yunke.module_db.dao.PromptDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE  prompt set content = ? where _id = ?";
    }
}
