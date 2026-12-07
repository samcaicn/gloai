package com.yunke.module_db.dao;
 class WxQueueItemDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.module_db.dao.WxQueueItemDao_Impl this$0;

    public WxQueueItemDao_Impl$1(com.yunke.module_db.dao.WxQueueItemDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p3, com.yunke.module_db.bean.WxQueueItemDbBean p4)
    {
        if (p4.getTaskId() != null) {
            p3.bindString(1, p4.getTaskId());
        } else {
            p3.bindNull(1);
        }
        if (p4.getTaskSubId() != null) {
            p3.bindString(2, p4.getTaskSubId());
        } else {
            p3.bindNull(2);
        }
        if (p4.getPhone() != null) {
            p3.bindString(3, p4.getPhone());
        } else {
            p3.bindNull(3);
        }
        if (p4.getCustomerName() != null) {
            p3.bindString(4, p4.getCustomerName());
        } else {
            p3.bindNull(4);
        }
        if (p4.getWechatNumber() != null) {
            p3.bindString(5, p4.getWechatNumber());
        } else {
            p3.bindNull(5);
        }
        if (p4.getActionType() != null) {
            p3.bindString(6, p4.getActionType());
        } else {
            p3.bindNull(6);
        }
        if (p4.getGroupId() != null) {
            p3.bindString(7, p4.getGroupId());
        } else {
            p3.bindNull(7);
        }
        if (p4.getScriptIdListJson() != null) {
            p3.bindString(8, p4.getScriptIdListJson());
        } else {
            p3.bindNull(8);
        }
        if (p4.getCallActionId() != null) {
            p3.bindString(9, p4.getCallActionId());
        } else {
            p3.bindNull(9);
        }
        p3.bindLong(10, p4.getCreateTime());
        p3.bindLong(11, ((long) p4.getStatus()));
        p3.bindLong(12, ((long) p4.getExecuteType()));
        if (p4.getRemark() != null) {
            p3.bindString(13, p4.getRemark());
        } else {
            p3.bindNull(13);
        }
        p3.bindLong(14, p4.getId());
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.module_db.bean.WxQueueItemDbBean) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `wx_queue_item` (`task_id`,`task_sub_id`,`phone`,`customer_name`,`wechat_number`,`action_type`,`group_id`,`script_id_list_json`,`call_action_id`,`create_time`,`status`,`execute_type`,`remark`,`_id`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,nullif(?, 0))";
    }
}
