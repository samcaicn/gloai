package com.yunke.home.model.db.dao;
 class KeywordDao_Impl$2 extends androidx.room.EntityDeletionOrUpdateAdapter {
    final synthetic com.yunke.home.model.db.dao.KeywordDao_Impl this$0;

    public KeywordDao_Impl$2(com.yunke.home.model.db.dao.KeywordDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p3, com.yunke.home.model.db.table.KeywordEntity p4)
    {
        p3.bindLong(1, ((long) p4.getId()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.home.model.db.table.KeywordEntity) p2));
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM `keyword_table` WHERE `id` = ?";
    }
}
