package com.yunke.home.model.db.livetask;
 class LiveInfoDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.home.model.db.livetask.LiveInfoDao_Impl this$0;

    public LiveInfoDao_Impl$2(com.yunke.home.model.db.livetask.LiveInfoDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE live_info SET status = ? WHERE taskId = ?";
    }
}
