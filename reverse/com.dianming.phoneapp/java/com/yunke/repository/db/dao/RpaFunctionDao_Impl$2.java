package com.yunke.repository.db.dao;
 class RpaFunctionDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.RpaFunctionDao_Impl this$0;

    RpaFunctionDao_Impl$2(com.yunke.repository.db.dao.RpaFunctionDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM rpa_function_table";
    }
}
