package com.yunke.module_db.dao;
 class WxQueueItemDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.module_db.dao.WxQueueItemDao_Impl this$0;

    public WxQueueItemDao_Impl$2(com.yunke.module_db.dao.WxQueueItemDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE wx_queue_item SET status = ?, execute_type = ? WHERE _id = ?";
    }
}
