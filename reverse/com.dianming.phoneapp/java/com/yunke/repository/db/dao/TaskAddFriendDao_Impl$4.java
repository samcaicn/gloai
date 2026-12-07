package com.yunke.repository.db.dao;
 class TaskAddFriendDao_Impl$4 extends androidx.room.EntityDeletionOrUpdateAdapter {
    final synthetic com.yunke.repository.db.dao.TaskAddFriendDao_Impl this$0;

    TaskAddFriendDao_Impl$4(com.yunke.repository.db.dao.TaskAddFriendDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.repository.db.table.TaskAddFriendModel p6)
    {
        p5.bindLong(1, ((long) p6.getAddFriendId()));
        if (p6.getTaskKey() != null) {
            p5.bindString(2, p6.getTaskKey());
        } else {
            p5.bindNull(2);
        }
        if (p6.getFriendKey() != null) {
            p5.bindString(3, p6.getFriendKey());
        } else {
            p5.bindNull(3);
        }
        if (p6.getSecurityFriendKey() != null) {
            p5.bindString(4, p6.getSecurityFriendKey());
        } else {
            p5.bindNull(4);
        }
        if (p6.getFriendCompany() != null) {
            p5.bindString(5, p6.getFriendCompany());
        } else {
            p5.bindNull(5);
        }
        if (p6.getFriendPhone() != null) {
            p5.bindString(6, p6.getFriendPhone());
        } else {
            p5.bindNull(6);
        }
        if (p6.getMessage() != null) {
            p5.bindString(7, p6.getMessage());
        } else {
            p5.bindNull(7);
        }
        if (p6.getRemark() != null) {
            p5.bindString(8, p6.getRemark());
        } else {
            p5.bindNull(8);
        }
        if (p6.getLabel() != null) {
            p5.bindString(9, p6.getLabel());
        } else {
            p5.bindNull(9);
        }
        if (p6.getDetail() != null) {
            p5.bindString(10, p6.getDetail());
        } else {
            p5.bindNull(10);
        }
        if (p6.getStatus() != null) {
            p5.bindString(11, p6.getStatus());
        } else {
            p5.bindNull(11);
        }
        p5.bindLong(12, ((long) p6.getPush_status()));
        p5.bindLong(13, p6.getCreateTime());
        p5.bindLong(14, p6.getExecuteTime());
        p5.bindLong(15, ((long) p6.getAddFriendId()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.TaskAddFriendModel) p2));
        return;
    }

    public String createQuery()
    {
        return "UPDATE OR REPLACE `task_add_friend_table` SET `addFriendId` = ?,`taskKey` = ?,`friendKey` = ?,`securityFriendKey` = ?,`friendCompany` = ?,`friendPhone` = ?,`message` = ?,`remark` = ?,`label` = ?,`detail` = ?,`status` = ?,`push_status` = ?,`createTime` = ?,`executeTime` = ? WHERE `addFriendId` = ?";
    }
}
