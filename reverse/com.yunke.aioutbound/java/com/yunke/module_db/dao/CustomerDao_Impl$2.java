package com.yunke.module_db.dao;
 class CustomerDao_Impl$2 extends androidx.room.SharedSQLiteStatement {
    final synthetic com.yunke.module_db.dao.CustomerDao_Impl this$0;

    public CustomerDao_Impl$2(com.yunke.module_db.dao.CustomerDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public String createQuery()
    {
        return "DELETE FROM customer where customer_id = ?";
    }
}
