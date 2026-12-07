package com.yunke.rpa.model.db.dao;
 class LiveBarrageDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.rpa.model.db.dao.LiveBarrageDao_Impl this$0;

    public LiveBarrageDao_Impl$2(com.yunke.rpa.model.db.dao.LiveBarrageDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE live_barrage_table SET cloudUuid = ? WHERE id = ?";
    }
}
