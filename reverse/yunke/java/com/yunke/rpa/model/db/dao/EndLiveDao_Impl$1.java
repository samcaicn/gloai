package com.yunke.rpa.model.db.dao;
 class EndLiveDao_Impl$1 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.rpa.model.db.dao.EndLiveDao_Impl this$0;

    public EndLiveDao_Impl$1(com.yunke.rpa.model.db.dao.EndLiveDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "update live_end_table set isUpload = 1 where taskId=? and isUpload = 0";
    }
}
