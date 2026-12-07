package com.yunke.repository.db.dao;
 class AppInstanceDao_Impl$5 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.AppInstanceDao_Impl this$0;

    AppInstanceDao_Impl$5(com.yunke.repository.db.dao.AppInstanceDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE app_instance_model SET account = ?, name = ?, avatarUrl = ?, updateTime = Date() WHERE categoryName = ? AND id = ?";
    }
}
