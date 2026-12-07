package com.yunke.module_db.dao;
 class CallRecordDao_Impl$3 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.module_db.dao.CallRecordDao_Impl this$0;

    public CallRecordDao_Impl$3(com.yunke.module_db.dao.CallRecordDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE  call_record set intention = ?, summary = ? where _id = ?";
    }
}
