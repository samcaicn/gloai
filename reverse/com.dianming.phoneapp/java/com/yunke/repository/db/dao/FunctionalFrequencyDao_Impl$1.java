package com.yunke.repository.db.dao;
 class FunctionalFrequencyDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.repository.db.dao.FunctionalFrequencyDao_Impl this$0;

    FunctionalFrequencyDao_Impl$1(com.yunke.repository.db.dao.FunctionalFrequencyDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p4, com.yunke.repository.db.table.FunctionalFrequencyModel p5)
    {
        if (p5.getKey() != null) {
            p4.bindString(1, p5.getKey());
        } else {
            p4.bindNull(1);
        }
        p4.bindLong(2, ((long) p5.getAddFriendSwitch()));
        p4.bindLong(3, ((long) p5.getAddFriendCountDay()));
        p4.bindLong(4, ((long) p5.getAddFriendCountBatch()));
        p4.bindLong(5, ((long) p5.getAddFriendBatchSearchCount()));
        p4.bindLong(6, ((long) p5.getAddFriendBatchIntervalLeft()));
        p4.bindLong(7, ((long) p5.getAddFriendBatchIntervalRight()));
        p4.bindLong(8, ((long) p5.getAutoVerifySwitch()));
        p4.bindLong(9, ((long) p5.getAutoVerifyCountDay()));
        p4.bindLong(10, ((long) p5.getBatchMsgSwitch()));
        p4.bindLong(11, ((long) p5.getBatchMsgCountDay()));
        p4.bindLong(12, ((long) p5.getBatchMsgCountHour()));
        p4.bindLong(13, ((long) p5.getBatchMsgIntervalLeft()));
        p4.bindLong(14, ((long) p5.getBatchMsgIntervalRight()));
        p4.bindLong(15, ((long) p5.getBatchMsgReceiverIntervalLeft()));
        p4.bindLong(16, ((long) p5.getBatchMsgReceiverIntervalRight()));
        p4.bindLong(17, ((long) p5.getAssFriendCountDay()));
        p4.bindLong(18, ((long) p5.getAssFriendCountHour()));
        p4.bindLong(19, ((long) p5.getAssFriendIntervalLeft()));
        p4.bindLong(20, ((long) p5.getAssFriendIntervalRight()));
        p4.bindLong(21, ((long) p5.getFriendCircleLikeMaxDay()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.repository.db.table.FunctionalFrequencyModel) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `functional_frequency_table` (`key`,`addFriendSwitch`,`addFriendCountDay`,`addFriendCountBatch`,`addFriendBatchSearchCount`,`addFriendBatchIntervalLeft`,`addFriendBatchIntervalRight`,`autoVerifySwitch`,`autoVerifyCountDay`,`batchMsgSwitch`,`batchMsgCountDay`,`batchMsgCountHour`,`batchMsgIntervalLeft`,`batchMsgIntervalRight`,`batchMsgReceiverIntervalLeft`,`batchMsgReceiverIntervalRight`,`assFriendCountDay`,`assFriendCountHour`,`assFriendIntervalLeft`,`assFriendIntervalRight`,`friendCircleLikeMaxDay`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
    }
}
