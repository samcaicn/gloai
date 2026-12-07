package com.yunke.repository.db.dao;
 class PendingTasksDao_Impl$2 extends androidx.room.EntityDeletionOrUpdateAdapter {
    final synthetic com.yunke.repository.db.dao.PendingTasksDao_Impl this$0;

    PendingTasksDao_Impl$2(com.yunke.repository.db.dao.PendingTasksDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.repository.db.table.PendingTasksModel p6)
    {
        if (p6.getTaskKey() != null) {
            p5.bindString(1, p6.getTaskKey());
        } else {
            p5.bindNull(1);
        }
        if (p6.getUserId() != null) {
            p5.bindString(2, p6.getUserId());
        } else {
            p5.bindNull(2);
        }
        if (p6.getTaskType() != null) {
            p5.bindString(3, p6.getTaskType());
        } else {
            p5.bindNull(3);
        }
        if (p6.getTaskName() != null) {
            p5.bindString(4, p6.getTaskName());
        } else {
            p5.bindNull(4);
        }
        if (p6.getTaskEntity() != null) {
            p5.bindString(5, p6.getTaskEntity());
        } else {
            p5.bindNull(5);
        }
        String v0_16 = com.yunke.repository.db.dao.PendingTasksDao_Impl.b(this.this$0).fromArrayList(p6.getSendPeople());
        if (v0_16 != null) {
            p5.bindString(6, v0_16);
        } else {
            p5.bindNull(6);
        }
        String v0_20 = com.yunke.repository.db.dao.PendingTasksDao_Impl.a(this.this$0).dateToTimestamp(p6.getUpdateTime());
        if (v0_20 != null) {
            p5.bindLong(7, v0_20.longValue());
        } else {
            p5.bindNull(7);
        }
        if (p6.getTaskStatus() != null) {
            p5.bindString(8, p6.getTaskStatus());
        } else {
            p5.bindNull(8);
        }
        if (p6.isCondition() != null) {
            p5.bindString(9, p6.isCondition());
        } else {
            p5.bindNull(9);
        }
        if (p6.getTaskTypeQ() != null) {
            p5.bindString(10, p6.getTaskTypeQ());
        } else {
            p5.bindNull(10);
        }
        p5.bindLong(11, ((long) p6.getFailCount()));
        p5.bindLong(12, ((long) p6.getExecuteCount()));
        String v0_2 = com.yunke.repository.db.dao.PendingTasksDao_Impl.a(this.this$0).dateToTimestamp(p6.getSuperiorLimitTime());
        if (v0_2 != null) {
            p5.bindLong(13, v0_2.longValue());
        } else {
            p5.bindNull(13);
        }
        p5.bindLong(14, ((long) p6.isGetComment()));
        if (p6.getWechatId() != null) {
            p5.bindString(15, p6.getWechatId());
        } else {
            p5.bindNull(15);
        }
        if (p6.getTaskKey() != null) {
            p5.bindString(16, p6.getTaskKey());
            return;
        } else {
            p5.bindNull(16);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.PendingTasksModel) p2));
        return;
    }

    public String createQuery()
    {
        return "UPDATE OR ABORT `pending_tasks_table` SET `taskKey` = ?,`userId` = ?,`taskType` = ?,`taskName` = ?,`taskEntity` = ?,`sendPeople` = ?,`updateTime` = ?,`taskStatus` = ?,`isCondition` = ?,`taskTypeQ` = ?,`failCount` = ?,`executeCount` = ?,`superiorLimitTime` = ?,`isGetComment` = ?,`wechatId` = ? WHERE `taskKey` = ?";
    }
}
