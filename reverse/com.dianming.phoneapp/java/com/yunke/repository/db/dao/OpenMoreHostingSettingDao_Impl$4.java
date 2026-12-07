package com.yunke.repository.db.dao;
 class OpenMoreHostingSettingDao_Impl$4 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.OpenMoreHostingSettingDao_Impl this$0;

    OpenMoreHostingSettingDao_Impl$4(com.yunke.repository.db.dao.OpenMoreHostingSettingDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE open_more_hosting_setting_model SET updateTime=? WHERE `key`=? AND userId=?";
    }
}
