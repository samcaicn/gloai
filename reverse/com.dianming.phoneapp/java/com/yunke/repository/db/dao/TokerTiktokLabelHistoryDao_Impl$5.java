package com.yunke.repository.db.dao;
 class TokerTiktokLabelHistoryDao_Impl$5 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.TokerTiktokLabelHistoryDao_Impl this$0;

    TokerTiktokLabelHistoryDao_Impl$5(com.yunke.repository.db.dao.TokerTiktokLabelHistoryDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM toker_tiktok_label_history_table WHERE `chooseType`=?";
    }
}
