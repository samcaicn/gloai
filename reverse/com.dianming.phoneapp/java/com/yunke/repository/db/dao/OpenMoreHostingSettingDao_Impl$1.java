package com.yunke.repository.db.dao;
 class OpenMoreHostingSettingDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.OpenMoreHostingSettingDao_Impl this$0;

    OpenMoreHostingSettingDao_Impl$1(com.yunke.repository.db.dao.OpenMoreHostingSettingDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.repository.db.table.OpenMoreHostingSettingModel p6)
    {
        if (p6.getKey() != null) {
            p5.bindString(1, p6.getKey());
        } else {
            p5.bindNull(1);
        }
        if (p6.getTaskKey() != null) {
            p5.bindString(2, p6.getTaskKey());
        } else {
            p5.bindNull(2);
        }
        if (p6.getUserId() != null) {
            p5.bindString(3, p6.getUserId());
        } else {
            p5.bindNull(3);
        }
        if (p6.getTaskType() != null) {
            p5.bindString(4, p6.getTaskType());
        } else {
            p5.bindNull(4);
        }
        if (p6.getTaskEntity() != null) {
            p5.bindString(5, p6.getTaskEntity());
        } else {
            p5.bindNull(5);
        }
        int v0_18 = com.yunke.repository.db.dao.OpenMoreHostingSettingDao_Impl.b(this.this$0).fromArrayList(p6.getSendPeople());
        if (v0_18 != 0) {
            p5.bindString(6, v0_18);
        } else {
            p5.bindNull(6);
        }
        if (p6.getUpdateTime() != null) {
            p5.bindLong(7, p6.getUpdateTime().longValue());
        } else {
            p5.bindNull(7);
        }
        if (p6.getEachExecutionInterval() != null) {
            p5.bindLong(8, p6.getEachExecutionInterval().longValue());
        } else {
            p5.bindNull(8);
        }
        p5.bindLong(9, p6.getPerformRestrictionsEachTime());
        p5.bindLong(10, p6.getMaximumDailyLimit());
        p5.bindLong(11, p6.getTotalExecutionsTodayNumber());
        int v0_29 = com.yunke.repository.db.dao.OpenMoreHostingSettingDao_Impl.a(this.this$0).dateToTimestamp(p6.getNowDate());
        if (v0_29 != 0) {
            p5.bindLong(12, v0_29.longValue());
        } else {
            p5.bindNull(12);
        }
        int v0_1 = com.yunke.repository.db.dao.OpenMoreHostingSettingDao_Impl.a(this.this$0).dateToTimestamp(p6.getTaskExpirationTime());
        if (v0_1 != 0) {
            p5.bindLong(13, v0_1.longValue());
        } else {
            p5.bindNull(13);
        }
        p5.bindLong(14, ((long) p6.getChooseAppIndex()));
        p5.bindLong(15, ((long) p6.getToDayStartNumber()));
        if (p6.getAppId() != null) {
            p5.bindString(16, p6.getAppId());
        } else {
            p5.bindNull(16);
        }
        p5.bindLong(17, ((long) p6.getTaskStartType()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.OpenMoreHostingSettingModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `open_more_hosting_setting_model` (`key`,`taskKey`,`userId`,`taskType`,`taskEntity`,`sendPeople`,`updateTime`,`eachExecutionInterval`,`performRestrictionsEachTime`,`maximumDailyLimit`,`totalExecutionsTodayNumber`,`nowDate`,`taskExpirationTime`,`chooseAppIndex`,`toDayStartNumber`,`appId`,`taskStartType`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
    }
}
