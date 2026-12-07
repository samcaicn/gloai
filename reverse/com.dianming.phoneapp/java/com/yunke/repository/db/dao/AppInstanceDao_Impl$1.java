package com.yunke.repository.db.dao;
 class AppInstanceDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.AppInstanceDao_Impl this$0;

    AppInstanceDao_Impl$1(com.yunke.repository.db.dao.AppInstanceDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.repository.db.table.AppInstanceModel p6)
    {
        p5.bindLong(1, ((long) p6.getId()));
        if (p6.getCategoryName() != null) {
            p5.bindString(2, p6.getCategoryName());
        } else {
            p5.bindNull(2);
        }
        if (p6.getAccount() != null) {
            p5.bindString(3, p6.getAccount());
        } else {
            p5.bindNull(3);
        }
        if (p6.getName() != null) {
            p5.bindString(4, p6.getName());
        } else {
            p5.bindNull(4);
        }
        if (p6.getAvatarUrl() != null) {
            p5.bindString(5, p6.getAvatarUrl());
        } else {
            p5.bindNull(5);
        }
        int v0_11 = com.yunke.repository.db.dao.AppInstanceDao_Impl.a(this.this$0).dateToTimestamp(p6.getUpdateTime());
        if (v0_11 != 0) {
            p5.bindLong(6, v0_11.longValue());
        } else {
            p5.bindNull(6);
        }
        p5.bindLong(7, ((long) p6.getErrorType()));
        p5.bindLong(8, ((long) p6.getIndex()));
        p5.bindLong(9, ((long) p6.getSelect()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.AppInstanceModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `app_instance_model` (`id`,`categoryName`,`account`,`name`,`avatarUrl`,`updateTime`,`errorType`,`index`,`select`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
    }
}
