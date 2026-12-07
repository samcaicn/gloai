package com.yunke.home.model.db.livetask;
 class LiveTaskDao_Impl$5 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.home.model.db.livetask.LiveTaskDao_Impl this$0;

    public LiveTaskDao_Impl$5(com.yunke.home.model.db.livetask.LiveTaskDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE LIVE_TASK_DETAIL SET isDownloadCompleted = 1 WHERE id=?";
    }
}
