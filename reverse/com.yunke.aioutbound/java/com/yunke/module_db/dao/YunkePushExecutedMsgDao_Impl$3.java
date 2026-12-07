package com.yunke.module_db.dao;
 class YunkePushExecutedMsgDao_Impl$3 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.module_db.dao.YunkePushExecutedMsgDao_Impl this$0;

    public YunkePushExecutedMsgDao_Impl$3(com.yunke.module_db.dao.YunkePushExecutedMsgDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM yunke_push_executed_msg WHERE rowid IN (SELECT rowid FROM yunke_push_executed_msg WHERE user_id = ? ORDER BY executed_at ASC LIMIT ?)";
    }
}
