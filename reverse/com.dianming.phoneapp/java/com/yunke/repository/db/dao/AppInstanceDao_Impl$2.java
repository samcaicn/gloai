package com.yunke.repository.db.dao;
 class AppInstanceDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.AppInstanceDao_Impl this$0;

    AppInstanceDao_Impl$2(com.yunke.repository.db.dao.AppInstanceDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "\n    UPDATE app_instance_model \n    SET name = ?, avatarUrl = ?, updateTime = ?, errorType = ?, `index` = ?, `select` = ? \n    WHERE account = ? AND categoryName = ? AND errorType = 0\n";
    }
}
