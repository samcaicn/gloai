package com.yunke.repository.db.dao;
 class NewPhraseryDao_Impl$5 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.NewPhraseryDao_Impl this$0;

    NewPhraseryDao_Impl$5(com.yunke.repository.db.dao.NewPhraseryDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM new_phrasery_match_text_table WHERE userId = ? AND materialId = ?";
    }
}
