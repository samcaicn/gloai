package com.yunke.repository.db.dao;
 class TokerTiktokLocalityLookHistoryDao_Impl$3 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.TokerTiktokLocalityLookHistoryDao_Impl this$0;

    TokerTiktokLocalityLookHistoryDao_Impl$3(com.yunke.repository.db.dao.TokerTiktokLocalityLookHistoryDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM toker_tiktok_locality_look_history_table";
    }
}
