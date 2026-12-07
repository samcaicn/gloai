package com.yunke.repository.db.dao;
 class WxzConfigDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.WxzConfigDao_Impl this$0;

    WxzConfigDao_Impl$2(com.yunke.repository.db.dao.WxzConfigDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM wxz_config_table";
    }
}
