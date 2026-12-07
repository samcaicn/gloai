package com.yunke.module_db.dao;
 class CallTaskCustomerDao_Impl$3 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.module_db.dao.CallTaskCustomerDao_Impl this$0;

    public CallTaskCustomerDao_Impl$3(com.yunke.module_db.dao.CallTaskCustomerDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "UPDATE  call_task_customer set initiate_remark = ?, receive_remark = ? where _id = ?";
    }
}
