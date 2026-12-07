package com.yunke.module_db.dao;
 class CallConfigDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.module_db.dao.CallConfigDao_Impl this$0;

    public CallConfigDao_Impl$2(com.yunke.module_db.dao.CallConfigDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE call_config SET end_time = ? WHERE _id = ?";
    }
}
