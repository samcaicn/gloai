package com.yunke.repository.db.dao;
 class DailyExecutionFrequencyDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.DailyExecutionFrequencyDao_Impl this$0;

    DailyExecutionFrequencyDao_Impl$1(com.yunke.repository.db.dao.DailyExecutionFrequencyDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p5, com.yunke.repository.db.table.DailyExecutionFrequencyModel p6)
    {
        if (p6.getWechatId() != null) {
            p5.bindString(1, p6.getWechatId());
        } else {
            p5.bindNull(1);
        }
        if (p6.getType() != null) {
            p5.bindString(2, p6.getType());
        } else {
            p5.bindNull(2);
        }
        p5.bindLong(3, ((long) p6.getDayCount()));
        p5.bindLong(4, ((long) p6.getHourCount()));
        p5.bindLong(5, ((long) p6.getBatchCount()));
        p5.bindLong(6, ((long) p6.getSearchHourCount()));
        p5.bindLong(7, ((long) p6.getSearchBatchCount()));
        int v0_14 = com.yunke.repository.db.dao.DailyExecutionFrequencyDao_Impl.a(this.this$0).dateToTimestamp(p6.getLastHourTime());
        if (v0_14 != 0) {
            p5.bindLong(8, v0_14.longValue());
        } else {
            p5.bindNull(8);
        }
        int v0_18 = com.yunke.repository.db.dao.DailyExecutionFrequencyDao_Impl.a(this.this$0).dateToTimestamp(p6.getLastDayTime());
        if (v0_18 != 0) {
            p5.bindLong(9, v0_18.longValue());
        } else {
            p5.bindNull(9);
        }
        int v0_21 = com.yunke.repository.db.dao.DailyExecutionFrequencyDao_Impl.a(this.this$0).dateToTimestamp(p6.getLastBatchTime());
        if (v0_21 != 0) {
            p5.bindLong(10, v0_21.longValue());
        } else {
            p5.bindNull(10);
        }
        Long v6_2 = com.yunke.repository.db.dao.DailyExecutionFrequencyDao_Impl.a(this.this$0).dateToTimestamp(p6.getUpdateTime());
        if (v6_2 != null) {
            p5.bindLong(11, v6_2.longValue());
            return;
        } else {
            p5.bindNull(11);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.DailyExecutionFrequencyModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `daily_execution_frequency_table` (`wechatId`,`type`,`dayCount`,`hourCount`,`batchCount`,`searchHourCount`,`searchBatchCount`,`lastHourTime`,`lastDayTime`,`lastBatchTime`,`updateTime`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
    }
}
