package com.yunke.rpa.model.db.dao;
 class LiveSingleDataDao_Impl$1 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.rpa.model.db.dao.LiveSingleDataDao_Impl this$0;

    public LiveSingleDataDao_Impl$1(com.yunke.rpa.model.db.dao.LiveSingleDataDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "update live_single_data_table set isUpload = 1 where taskId=? and isUpload = 0";
    }
}
