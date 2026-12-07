package com.yunke.module_db.dao;
 class CustomerDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.module_db.dao.CustomerDao_Impl this$0;

    public CustomerDao_Impl$1(com.yunke.module_db.dao.CustomerDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p3, com.yunke.module_db.bean.CustomerDbBean p4)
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
        if (p4.getGroupId() != null) {
            p3.bindString(6, p4.getGroupId());
        } else {
            p3.bindNull(6);
        }
        if (p4.getGroupName() != null) {
            p3.bindString(7, p4.getGroupName());
        } else {
            p3.bindNull(7);
        }
        if (p4.getUserId() != null) {
            p3.bindString(8, p4.getUserId());
        } else {
            p3.bindNull(8);
        }
        if (p4.getEditorID() != null) {
            p3.bindString(9, p4.getEditorID());
        } else {
            p3.bindNull(9);
        }
        if (p4.getCreatedTime() != null) {
            p3.bindString(10, p4.getCreatedTime());
        } else {
            p3.bindNull(10);
        }
        if (p4.getUpdateTime() != null) {
            p3.bindString(11, p4.getUpdateTime());
        } else {
            p3.bindNull(11);
        }
        if (p4.getFollowTime() != null) {
            p3.bindString(12, p4.getFollowTime());
        } else {
            p3.bindNull(12);
        }
        if (p4.getLastActionTime() != null) {
            p3.bindString(13, p4.getLastActionTime());
        } else {
            p3.bindNull(13);
        }
        if (p4.getLastToSeaTime() != null) {
            p3.bindString(14, p4.getLastToSeaTime());
        } else {
            p3.bindNull(14);
        }
        if (p4.getLastConnectTime() != null) {
            p3.bindString(15, p4.getLastConnectTime());
        } else {
            p3.bindNull(15);
        }
        if (p4.getVersion() != null) {
            p3.bindString(16, p4.getVersion());
        } else {
            p3.bindNull(16);
        }
        if (p4.getFirstChar() != null) {
            p3.bindString(17, p4.getFirstChar());
        } else {
            p3.bindNull(17);
        }
        if (p4.getWechatID() != null) {
            p3.bindString(18, p4.getWechatID());
        } else {
            p3.bindNull(18);
        }
        if (p4.getTaskId() != null) {
            p3.bindString(19, p4.getTaskId());
        } else {
            p3.bindNull(19);
        }
        if (p4.getPlanId() != null) {
            p3.bindString(20, p4.getPlanId());
        } else {
            p3.bindNull(20);
        }
        p3.bindLong(21, p4.getDbID());
        if (p4.getRemark() != null) {
            p3.bindString(22, p4.getRemark());
            return;
        } else {
            p3.bindNull(22);
            return;
        }
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.module_db.bean.CustomerDbBean) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `customer` (`customer_id`,`customer_name`,`company`,`position`,`cell_phone`,`group_id`,`group_name`,`user_id`,`editor_id`,`create_time`,`update_time`,`follow_time`,`last_action_time`,`last_to_sea_time`,`last_connect_time`,`version_time`,`first_char`,`wechat_id`,`task_id`,`plan_id`,`_id`,`remark`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,nullif(?, 0),?)";
    }
}
