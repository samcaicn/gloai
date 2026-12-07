package com.yunke.module_db.dao;
 class ScriptRecordDao_Impl$11 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.module_db.dao.ScriptRecordDao_Impl this$0;

    public ScriptRecordDao_Impl$11(com.yunke.module_db.dao.ScriptRecordDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE  script_record set clone_path = ? ,clone_duration = ?  where _id = ?";
    }
}
