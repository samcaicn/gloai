package com.yunke.repository.db.dao;
 class FunctionClickStatisticsDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl this$0;

    FunctionClickStatisticsDao_Impl$1(com.yunke.repository.db.dao.FunctionClickStatisticsDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.repository.db.table.FunctionClickStatisticsModel p5)
    {
        if (p5.getRecordDate() != null) {
            p4.bindString(1, p5.getRecordDate());
        } else {
            p4.bindNull(1);
        }
        p4.bindLong(2, ((long) p5.getClickType()));
        if (p5.getUserId() != null) {
            p4.bindString(3, p5.getUserId());
        } else {
            p4.bindNull(3);
        }
        if (p5.getFunctionKey() != null) {
            p4.bindString(4, p5.getFunctionKey());
        } else {
            p4.bindNull(4);
        }
        p4.bindLong(5, ((long) p5.getClickCount()));
        p4.bindLong(6, ((long) p5.getTaskOnSuccess()));
        p4.bindLong(7, ((long) p5.getTaskOnError()));
        p4.bindLong(8, ((long) p5.getTaskOnCancel()));
        p4.bindLong(9, p5.getCreateTime());
        p4.bindLong(10, p5.getUpdateTime());
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `function_click_statistics_table` (`recordDate`,`clickType`,`userId`,`functionKey`,`clickCount`,`taskOnSuccess`,`taskOnError`,`taskOnCancel`,`createTime`,`updateTime`) VALUES (?,?,?,?,?,?,?,?,?,?)";
    }
}
