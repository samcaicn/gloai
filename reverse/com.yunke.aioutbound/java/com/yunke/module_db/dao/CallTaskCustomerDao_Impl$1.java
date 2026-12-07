package com.yunke.module_db.dao;
 class CallTaskCustomerDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.module_db.dao.CallTaskCustomerDao_Impl this$0;

    public CallTaskCustomerDao_Impl$1(com.yunke.module_db.dao.CallTaskCustomerDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p3, com.yunke.module_db.bean.CallTaskCustomerDbBean p4)
    {
        if (p4.getId() != null) {
            p3.bindString(1, p4.getId());
        } else {
            p3.bindNull(1);
        }
        if (p4.getCustomerName() != null) {
            p3.bindString(2, p4.getCustomerName());
        } else {
            p3.bindNull(2);
        }
        if (p4.getCompany() != null) {
            p3.bindString(3, p4.getCompany());
        } else {
            p3.bindNull(3);
        }
        if (p4.getPosition() != null) {
            p3.bindString(4, p4.getPosition());
        } else {
            p3.bindNull(4);
        }
        if (p4.getCellPhone() != null) {
            p3.bindString(5, p4.getCellPhone());
        } else {
            p3.bindNull(5);
        }
        if (p4.getRemark() != null) {
            p3.bindString(6, p4.getRemark());
        } else {
            p3.bindNull(6);
        }
        p3.bindLong(7, p4.getDbID());
        if (p4.getInitiateRemark() != null) {
            p3.bindString(8, p4.getInitiateRemark());
        } else {
            p3.bindNull(8);
        }
        if (p4.getReceiveRemark() != null) {
            p3.bindString(9, p4.getReceiveRemark());
        } else {
            p3.bindNull(9);
        }
        if (p4.getAdditionalNotes() != null) {
            p3.bindString(10, p4.getAdditionalNotes());
        } else {
            p3.bindNull(10);
        }
        if (p4.getTaskId() != null) {
            p3.bindString(11, p4.getTaskId());
            return;
        } else {
            p3.bindNull(11);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.module_db.bean.CallTaskCustomerDbBean) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `call_task_customer` (`customer_id`,`customer_name`,`company`,`position`,`cell_phone`,`remark`,`_id`,`initiate_remark`,`receive_remark`,`additional_notes`,`task_id`) VALUES (?,?,?,?,?,?,nullif(?, 0),?,?,?,?)";
    }
}
