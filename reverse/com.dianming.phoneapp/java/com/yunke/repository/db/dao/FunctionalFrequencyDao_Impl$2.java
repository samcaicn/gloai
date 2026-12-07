package com.yunke.repository.db.dao;
 class FunctionalFrequencyDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.repository.db.dao.FunctionalFrequencyDao_Impl this$0;

    FunctionalFrequencyDao_Impl$2(com.yunke.repository.db.dao.FunctionalFrequencyDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "update functional_frequency_table set addFriendCountDay=200,autoVerifyCountDay=300,batchMsgCountDay=2000 where `key`=?";
    }
}
