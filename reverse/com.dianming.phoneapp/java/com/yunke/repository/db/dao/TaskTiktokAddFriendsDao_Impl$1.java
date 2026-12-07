package com.yunke.repository.db.dao;
 class TaskTiktokAddFriendsDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.TaskTiktokAddFriendsDao_Impl this$0;

    TaskTiktokAddFriendsDao_Impl$1(com.yunke.repository.db.dao.TaskTiktokAddFriendsDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p3, com.yunke.repository.db.table.TaskTiktokAddFriendsModel p4)
    {
        if (p4.getTikTokId() != null) {
            p3.bindString(1, p4.getTikTokId());
        } else {
            p3.bindNull(1);
        }
        if (p4.getTikTokName() != null) {
            p3.bindString(2, p4.getTikTokName());
        } else {
            p3.bindNull(2);
        }
        if (p4.getCustomerTikTokId() != null) {
            p3.bindString(3, p4.getCustomerTikTokId());
        } else {
            p3.bindNull(3);
        }
        if (p4.getCustomerTikTokName() != null) {
            p3.bindString(4, p4.getCustomerTikTokName());
        } else {
            p3.bindNull(4);
        }
        if (p4.getCustomerPhone() != null) {
            p3.bindString(5, p4.getCustomerPhone());
        } else {
            p3.bindNull(5);
        }
        if (p4.getCustomerRemark() != null) {
            p3.bindString(6, p4.getCustomerRemark());
        } else {
            p3.bindNull(6);
        }
        if (p4.getJdPinCode() != null) {
            p3.bindString(7, p4.getJdPinCode());
        } else {
            p3.bindNull(7);
        }
        if (p4.getJdAccountType() != null) {
            p3.bindString(8, p4.getJdAccountType());
        } else {
            p3.bindNull(8);
        }
        p3.bindLong(9, ((long) p4.getStatus()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.TaskTiktokAddFriendsModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `task_tiktok_add_friends_table` (`tikTokId`,`tikTokName`,`customerTikTokId`,`customerTikTokName`,`customerPhone`,`customerRemark`,`jdPinCode`,`jdAccountType`,`status`) VALUES (?,?,?,?,?,?,?,?,?)";
    }
}
