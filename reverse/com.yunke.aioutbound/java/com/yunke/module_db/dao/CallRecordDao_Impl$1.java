package com.yunke.module_db.dao;
 class CallRecordDao_Impl$1 extends androidx.room.EntityInsertionAdapter {
    final synthetic com.yunke.module_db.dao.CallRecordDao_Impl this$0;

    public CallRecordDao_Impl$1(com.yunke.module_db.dao.CallRecordDao_Impl p1, androidx.room.RoomDatabase p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void bind(androidx.sqlite.db.SupportSQLiteStatement p3, com.yunke.module_db.bean.CallRecordDbBean p4)
    {
        if (p4.getCallId() != null) {
            p3.bindString(1, p4.getCallId());
        } else {
            p3.bindNull(1);
        }
        if (p4.getTaskId() != null) {
            p3.bindString(2, p4.getTaskId());
        } else {
            p3.bindNull(2);
        }
        if (p4.getPhone() != null) {
            p3.bindString(3, p4.getPhone());
        } else {
            p3.bindNull(3);
        }
        if (p4.getCustomerId() != null) {
            p3.bindString(4, p4.getCustomerId());
        } else {
            p3.bindNull(4);
        }
        if (p4.getCustomerName() != null) {
            p3.bindString(5, p4.getCustomerName());
        } else {
            p3.bindNull(5);
        }
        if (p4.getCompany() != null) {
            p3.bindString(6, p4.getCompany());
        } else {
            p3.bindNull(6);
        }
        if (p4.getContent() != null) {
            p3.bindString(7, p4.getContent());
        } else {
            p3.bindNull(7);
        }
        p3.bindLong(8, p4.getCreateTime());
        p3.bindLong(9, p4.getId());
        if (p4.getIntention() != null) {
            p3.bindString(10, p4.getIntention());
        } else {
            p3.bindNull(10);
        }
        if (p4.getSummary() != null) {
            p3.bindString(11, p4.getSummary());
        } else {
            p3.bindNull(11);
        }
        if (p4.getNextContactTime() != null) {
            p3.bindString(12, p4.getNextContactTime());
        } else {
            p3.bindNull(12);
        }
        p3.bindLong(13, ((long) p4.getTipType()));
        p3.bindLong(14, ((long) p4.getProgress()));
        if (p4.getPhoneCallId() != null) {
            p3.bindString(15, p4.getPhoneCallId());
        } else {
            p3.bindNull(15);
        }
        p3.bindLong(16, ((long) p4.getCallType()));
        p3.bindLong(17, ((long) p4.getHangUpType()));
        if (p4.getRemark() != null) {
            p3.bindString(18, p4.getRemark());
        } else {
            p3.bindNull(18);
        }
        if (p4.getPath() != null) {
            p3.bindString(19, p4.getPath());
        } else {
            p3.bindNull(19);
        }
        p3.bindLong(20, ((long) p4.getUploadStatus()));
        p3.bindLong(21, p4.getCallStartTime());
        p3.bindLong(22, p4.getCallSeconds());
        if (p4.getActionId() != null) {
            p3.bindString(23, p4.getActionId());
        } else {
            p3.bindNull(23);
        }
        p3.bindLong(24, p4.getUsageInputText());
        p3.bindLong(25, p4.getUsageInputAudio());
        p3.bindLong(26, p4.getUsageCachedText());
        p3.bindLong(27, p4.getUsageCachedAudio());
        p3.bindLong(28, p4.getUsageOutputText());
        p3.bindLong(29, p4.getUsageOutputAudio());
        p3.bindLong(30, ((long) p4.getSubmitStatus()));
        p3.bindLong(31, ((long) p4.getOrdinaryTelephone()));
        if (p4.getNormalTag() != null) {
            p3.bindString(32, p4.getNormalTag());
        } else {
            p3.bindNull(32);
        }
        if (p4.getTaskSubId() != null) {
            p3.bindString(33, p4.getTaskSubId());
        } else {
            p3.bindNull(33);
        }
        p3.bindLong(34, ((long) p4.getReceivedStatus()));
        return;
    }

    public bridge synthetic void bind(androidx.sqlite.db.SupportSQLiteStatement p1, Object p2)
    {
        this.bind(p1, ((com.yunke.module_db.bean.CallRecordDbBean) p2));
        return;
    }

    public String createQuery()
    {
        return "INSERT OR REPLACE INTO `call_record` (`call_id`,`task_id`,`phone`,`customer_id`,`customer_name`,`company`,`content`,`create_time`,`_id`,`intention`,`summary`,`next_contact_time`,`tip_type`,`progress`,`phone_call_id`,`call_type`,`hang_up_type`,`remark`,`path`,`upload_status`,`call_start_time`,`call_seconds`,`action_id`,`usage_input_text`,`usage_input_audio`,`usage_cached_text`,`usage_cached_audio`,`usage_output_text`,`usage_output_audio`,`submit_status`,`ordinary_telephone`,`normal_tag`,`task_sub_id`,`received_status`) VALUES (?,?,?,?,?,?,?,?,nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
    }
}
