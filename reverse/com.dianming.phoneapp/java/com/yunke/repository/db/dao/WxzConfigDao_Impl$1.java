package com.yunke.repository.db.dao;
 class WxzConfigDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.WxzConfigDao_Impl this$0;

    WxzConfigDao_Impl$1(com.yunke.repository.db.dao.WxzConfigDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p3, com.yunke.repository.db.table.WxzConfigModel p4)
    {
        if (p4.getConfig() != null) {
            p3.bindString(1, p4.getConfig());
            return;
        } else {
            p3.bindNull(1);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.WxzConfigModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `wxz_config_table` (`config`) VALUES (?)";
    }
}
