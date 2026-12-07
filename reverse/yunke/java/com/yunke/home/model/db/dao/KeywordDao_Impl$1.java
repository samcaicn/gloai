package com.yunke.home.model.db.dao;
 class KeywordDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.home.model.db.dao.KeywordDao_Impl this$0;

    public KeywordDao_Impl$1(com.yunke.home.model.db.dao.KeywordDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.home.model.db.table.KeywordEntity p5)
    {
        p4.bindLong(1, ((long) p5.getId()));
        p4.bindString(2, p5.getName());
        Long v3_2 = com.yunke.home.model.db.dao.KeywordDao_Impl.a(this.this$0).dateToTimestamp(p5.getCreateTime());
        if (v3_2 != null) {
            p4.bindLong(3, v3_2.longValue());
            return;
        } else {
            p4.bindNull(3);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.home.model.db.table.KeywordEntity) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `keyword_table` (`id`,`name`,`createTime`) VALUES (nullif(?, 0),?,?)";
    }
}
