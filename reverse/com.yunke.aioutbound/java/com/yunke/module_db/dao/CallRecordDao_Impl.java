package com.yunke.module_db.dao;
public final class CallRecordDao_Impl implements com.yunke.module_db.dao.CallRecordDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfCallRecordDbBean;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateIntention;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateIntention_1;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdatePath;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateReceivedStatus;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateSubmitStatus;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateUploadStatus;

    public CallRecordDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfCallRecordDbBean = new com.yunke.module_db.dao.CallRecordDao_Impl$1(this, p2);
        this.__preparedStmtOfUpdateIntention = new com.yunke.module_db.dao.CallRecordDao_Impl$2(this, p2);
        this.__preparedStmtOfUpdateIntention_1 = new com.yunke.module_db.dao.CallRecordDao_Impl$3(this, p2);
        this.__preparedStmtOfUpdateSubmitStatus = new com.yunke.module_db.dao.CallRecordDao_Impl$4(this, p2);
        this.__preparedStmtOfUpdateReceivedStatus = new com.yunke.module_db.dao.CallRecordDao_Impl$5(this, p2);
        this.__preparedStmtOfUpdatePath = new com.yunke.module_db.dao.CallRecordDao_Impl$6(this, p2);
        this.__preparedStmtOfUpdateUploadStatus = new com.yunke.module_db.dao.CallRecordDao_Impl$7(this, p2);
        return;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public long insert(com.yunke.module_db.bean.CallRecordDbBean p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long v0_3 = this.__insertionAdapterOfCallRecordDbBean.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v2_2 = this.__db;
            v2_2.endTransaction();
            return v0_3;
        } catch (Throwable v3_1) {
            v2_2.__db.endTransaction();
            throw v3_1;
        }
    }

    public com.yunke.module_db.bean.CallRecordDbBean query(long p45)
    {
        int v1_21 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM call_record where _id = ? ", 1);
        v1_21.bindLong(1, p45);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v1_21, 0, 0);
        try {
            com.yunke.module_db.bean.CallRecordDbBean v0_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "call_id");
            boolean v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "task_id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "phone");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "customer_id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "customer_name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "company");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "content");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "create_time");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "intention");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "summary");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "next_contact_time");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "tip_type");
            com.yunke.module_db.bean.CallRecordDbBean v3_43 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "progress");
            androidx.room.RoomSQLiteQuery v16 = v1_21;
            try {
                com.yunke.module_db.bean.CallRecordDbBean v3_1;
                int v45_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "phone_call_id");
                int v46 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "call_type");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "hang_up_type");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "remark");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "path");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "upload_status");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "call_start_time");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "call_seconds");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "action_id");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "usage_input_text");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "usage_input_audio");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "usage_cached_text");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "usage_cached_audio");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "usage_output_text");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "usage_output_audio");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "submit_status");
                int v31 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "ordinary_telephone");
                int v32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "normal_tag");
                int v33 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "task_sub_id");
                int v1_19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "received_status");
            } catch (com.yunke.module_db.bean.CallRecordDbBean v0_17) {
                v2_1.close();
                v16.release();
                throw v0_17;
            }
            if (!v2_1.moveToFirst()) {
                v3_1 = 0;
            } else {
                String v35;
                if (!v2_1.isNull(v0_6)) {
                    v35 = v2_1.getString(v0_6);
                } else {
                    v35 = 0;
                }
                String v36;
                if (!v2_1.isNull(v4_1)) {
                    v36 = v2_1.getString(v4_1);
                } else {
                    v36 = 0;
                }
                String v37;
                if (!v2_1.isNull(v5_1)) {
                    v37 = v2_1.getString(v5_1);
                } else {
                    v37 = 0;
                }
                String v38;
                if (!v2_1.isNull(v6_1)) {
                    v38 = v2_1.getString(v6_1);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v2_1.isNull(v7_1)) {
                    v39 = v2_1.getString(v7_1);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v2_1.isNull(v8_1)) {
                    v40 = v2_1.getString(v8_1);
                } else {
                    v40 = 0;
                }
                String v41;
                if (!v2_1.isNull(v9_1)) {
                    v41 = v2_1.getString(v9_1);
                } else {
                    v41 = 0;
                }
                boolean v4_4;
                com.yunke.module_db.bean.CallRecordDbBean v0_16 = new com.yunke.module_db.bean.CallRecordDbBean(v35, v36, v37, v38, v39, v40, v41, v2_1.getLong(v10_1));
                v0_16.setId(v2_1.getLong(v11_1));
                if (!v2_1.isNull(v12_1)) {
                    v4_4 = v2_1.getString(v12_1);
                } else {
                    v4_4 = 0;
                }
                boolean v4_6;
                v0_16.setIntention(v4_4);
                if (!v2_1.isNull(v13_1)) {
                    v4_6 = v2_1.getString(v13_1);
                } else {
                    v4_6 = 0;
                }
                boolean v4_8;
                v0_16.setSummary(v4_6);
                if (!v2_1.isNull(v14_1)) {
                    v4_8 = v2_1.getString(v14_1);
                } else {
                    v4_8 = 0;
                }
                com.yunke.module_db.bean.CallRecordDbBean v3_4;
                v0_16.setNextContactTime(v4_8);
                v0_16.setTipType(v2_1.getInt(v15_1));
                v0_16.setProgress(v2_1.getInt(v3_43));
                com.yunke.module_db.bean.CallRecordDbBean v3_3 = v45_1;
                if (!v2_1.isNull(v3_3)) {
                    v3_4 = v2_1.getString(v3_3);
                } else {
                    v3_4 = 0;
                }
                com.yunke.module_db.bean.CallRecordDbBean v3_10;
                v0_16.setPhoneCallId(v3_4);
                v0_16.setCallType(v2_1.getInt(v46));
                v0_16.setHangUpType(v2_1.getInt(v17));
                com.yunke.module_db.bean.CallRecordDbBean v3_9 = v18;
                if (!v2_1.isNull(v3_9)) {
                    v3_10 = v2_1.getString(v3_9);
                } else {
                    v3_10 = 0;
                }
                com.yunke.module_db.bean.CallRecordDbBean v3_12;
                v0_16.setRemark(v3_10);
                com.yunke.module_db.bean.CallRecordDbBean v3_11 = v19;
                if (!v2_1.isNull(v3_11)) {
                    v3_12 = v2_1.getString(v3_11);
                } else {
                    v3_12 = 0;
                }
                com.yunke.module_db.bean.CallRecordDbBean v3_20;
                v0_16.setPath(v3_12);
                v0_16.setUploadStatus(v2_1.getInt(v20));
                v0_16.setCallStartTime(v2_1.getLong(v21));
                v0_16.setCallSeconds(v2_1.getLong(v22));
                com.yunke.module_db.bean.CallRecordDbBean v3_19 = v23;
                if (!v2_1.isNull(v3_19)) {
                    v3_20 = v2_1.getString(v3_19);
                } else {
                    v3_20 = 0;
                }
                com.yunke.module_db.bean.CallRecordDbBean v3_38;
                v0_16.setActionId(v3_20);
                v0_16.setUsageInputText(v2_1.getLong(v24));
                v0_16.setUsageInputAudio(v2_1.getLong(v25));
                v0_16.setUsageCachedText(v2_1.getLong(v26));
                v0_16.setUsageCachedAudio(v2_1.getLong(v27));
                v0_16.setUsageOutputText(v2_1.getLong(v28));
                v0_16.setUsageOutputAudio(v2_1.getLong(v29));
                v0_16.setSubmitStatus(v2_1.getInt(v30));
                v0_16.setOrdinaryTelephone(v2_1.getInt(v31));
                com.yunke.module_db.bean.CallRecordDbBean v3_37 = v32;
                if (!v2_1.isNull(v3_37)) {
                    v3_38 = v2_1.getString(v3_37);
                } else {
                    v3_38 = 0;
                }
                com.yunke.module_db.bean.CallRecordDbBean v3_40;
                v0_16.setNormalTag(v3_38);
                com.yunke.module_db.bean.CallRecordDbBean v3_39 = v33;
                if (!v2_1.isNull(v3_39)) {
                    v3_40 = v2_1.getString(v3_39);
                } else {
                    v3_40 = 0;
                }
                v0_16.setTaskSubId(v3_40);
                v0_16.setReceivedStatus(v2_1.getInt(v1_19));
                v3_1 = v0_16;
            }
            v2_1.close();
            v16.release();
            return v3_1;
        } catch (com.yunke.module_db.bean.CallRecordDbBean v0_17) {
            v16 = v1_21;
        }
    }

    public com.yunke.module_db.bean.CallRecordDbBean query(String p45, String p46)
    {
        int v3_24 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM call_record where task_id = ? and phone = ?  order by create_time desc  LIMIT 1", 2);
        if (p45 != 0) {
            v3_24.bindString(1, p45);
        } else {
            v3_24.bindNull(1);
        }
        if (p46 != 0) {
            v3_24.bindString(2, p46);
        } else {
            v3_24.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v1_3 = androidx.room.util.DBUtil.query(this.__db, v3_24, 0, 0);
        try {
            com.yunke.module_db.bean.CallRecordDbBean v0_17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "call_id");
            boolean v4_12 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "task_id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "phone");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "customer_id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "customer_name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "company");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "content");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "create_time");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "intention");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "summary");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "next_contact_time");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "tip_type");
            com.yunke.module_db.bean.CallRecordDbBean v2_36 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "progress");
            androidx.room.RoomSQLiteQuery v16 = v3_24;
            try {
                com.yunke.module_db.bean.CallRecordDbBean v2_0;
                int v45_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "phone_call_id");
                int v46_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "call_type");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "hang_up_type");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "remark");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "path");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "upload_status");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "call_start_time");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "call_seconds");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "action_id");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "usage_input_text");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "usage_input_audio");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "usage_cached_text");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "usage_cached_audio");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "usage_output_text");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "usage_output_audio");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "submit_status");
                int v31 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "ordinary_telephone");
                int v32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "normal_tag");
                int v33 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "task_sub_id");
                int v3_22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "received_status");
            } catch (com.yunke.module_db.bean.CallRecordDbBean v0_18) {
                v1_3.close();
                v16.release();
                throw v0_18;
            }
            if (!v1_3.moveToFirst()) {
                v2_0 = 0;
            } else {
                String v35;
                if (!v1_3.isNull(v0_17)) {
                    v35 = v1_3.getString(v0_17);
                } else {
                    v35 = 0;
                }
                String v36;
                if (!v1_3.isNull(v4_12)) {
                    v36 = v1_3.getString(v4_12);
                } else {
                    v36 = 0;
                }
                String v37;
                if (!v1_3.isNull(v5_1)) {
                    v37 = v1_3.getString(v5_1);
                } else {
                    v37 = 0;
                }
                String v38;
                if (!v1_3.isNull(v6_1)) {
                    v38 = v1_3.getString(v6_1);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v1_3.isNull(v7_1)) {
                    v39 = v1_3.getString(v7_1);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v1_3.isNull(v8_1)) {
                    v40 = v1_3.getString(v8_1);
                } else {
                    v40 = 0;
                }
                String v41;
                if (!v1_3.isNull(v9_1)) {
                    v41 = v1_3.getString(v9_1);
                } else {
                    v41 = 0;
                }
                boolean v4_2;
                com.yunke.module_db.bean.CallRecordDbBean v0_15 = new com.yunke.module_db.bean.CallRecordDbBean(v35, v36, v37, v38, v39, v40, v41, v1_3.getLong(v10_1));
                v0_15.setId(v1_3.getLong(v11_1));
                if (!v1_3.isNull(v12_1)) {
                    v4_2 = v1_3.getString(v12_1);
                } else {
                    v4_2 = 0;
                }
                boolean v4_4;
                v0_15.setIntention(v4_2);
                if (!v1_3.isNull(v13_1)) {
                    v4_4 = v1_3.getString(v13_1);
                } else {
                    v4_4 = 0;
                }
                boolean v4_6;
                v0_15.setSummary(v4_4);
                if (!v1_3.isNull(v14_1)) {
                    v4_6 = v1_3.getString(v14_1);
                } else {
                    v4_6 = 0;
                }
                com.yunke.module_db.bean.CallRecordDbBean v2_5;
                v0_15.setNextContactTime(v4_6);
                v0_15.setTipType(v1_3.getInt(v15_1));
                v0_15.setProgress(v1_3.getInt(v2_36));
                com.yunke.module_db.bean.CallRecordDbBean v2_4 = v45_1;
                if (!v1_3.isNull(v2_4)) {
                    v2_5 = v1_3.getString(v2_4);
                } else {
                    v2_5 = 0;
                }
                com.yunke.module_db.bean.CallRecordDbBean v2_11;
                v0_15.setPhoneCallId(v2_5);
                v0_15.setCallType(v1_3.getInt(v46_1));
                v0_15.setHangUpType(v1_3.getInt(v17));
                com.yunke.module_db.bean.CallRecordDbBean v2_10 = v18;
                if (!v1_3.isNull(v2_10)) {
                    v2_11 = v1_3.getString(v2_10);
                } else {
                    v2_11 = 0;
                }
                com.yunke.module_db.bean.CallRecordDbBean v2_13;
                v0_15.setRemark(v2_11);
                com.yunke.module_db.bean.CallRecordDbBean v2_12 = v19;
                if (!v1_3.isNull(v2_12)) {
                    v2_13 = v1_3.getString(v2_12);
                } else {
                    v2_13 = 0;
                }
                com.yunke.module_db.bean.CallRecordDbBean v2_19;
                v0_15.setPath(v2_13);
                v0_15.setUploadStatus(v1_3.getInt(v20));
                v0_15.setCallStartTime(v1_3.getLong(v21));
                v0_15.setCallSeconds(v1_3.getLong(v22));
                com.yunke.module_db.bean.CallRecordDbBean v2_18 = v23;
                if (!v1_3.isNull(v2_18)) {
                    v2_19 = v1_3.getString(v2_18);
                } else {
                    v2_19 = 0;
                }
                com.yunke.module_db.bean.CallRecordDbBean v2_31;
                v0_15.setActionId(v2_19);
                v0_15.setUsageInputText(v1_3.getLong(v24));
                v0_15.setUsageInputAudio(v1_3.getLong(v25));
                v0_15.setUsageCachedText(v1_3.getLong(v26));
                v0_15.setUsageCachedAudio(v1_3.getLong(v27));
                v0_15.setUsageOutputText(v1_3.getLong(v28));
                v0_15.setUsageOutputAudio(v1_3.getLong(v29));
                v0_15.setSubmitStatus(v1_3.getInt(v30));
                v0_15.setOrdinaryTelephone(v1_3.getInt(v31));
                com.yunke.module_db.bean.CallRecordDbBean v2_30 = v32;
                if (!v1_3.isNull(v2_30)) {
                    v2_31 = v1_3.getString(v2_30);
                } else {
                    v2_31 = 0;
                }
                com.yunke.module_db.bean.CallRecordDbBean v2_33;
                v0_15.setNormalTag(v2_31);
                com.yunke.module_db.bean.CallRecordDbBean v2_32 = v33;
                if (!v1_3.isNull(v2_32)) {
                    v2_33 = v1_3.getString(v2_32);
                } else {
                    v2_33 = 0;
                }
                v0_15.setTaskSubId(v2_33);
                v0_15.setReceivedStatus(v1_3.getInt(v3_22));
                v2_0 = v0_15;
            }
            v1_3.close();
            v16.release();
            return v2_0;
        } catch (com.yunke.module_db.bean.CallRecordDbBean v0_18) {
            v16 = v3_24;
        }
    }

    public java.util.List query(String p48)
    {
        java.util.ArrayList v2_23 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM call_record where call_id = ? ", 1);
        if (p48 != 0) {
            v2_23.bindString(1, p48);
        } else {
            v2_23.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v1_2 = androidx.room.util.DBUtil.query(this.__db, v2_23, 0, 0);
        try {
            int v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_id");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "task_id");
            int v5_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "phone");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "customer_id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "customer_name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "company");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "content");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "create_time");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "intention");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "summary");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "next_contact_time");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "tip_type");
            androidx.room.RoomSQLiteQuery v16 = v2_23;
            try {
                int v48_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "phone_call_id");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_type");
                int v18_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "hang_up_type");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "remark");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "path");
                int v21_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "upload_status");
                int v22_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_start_time");
                int v23_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_seconds");
                int v24_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "action_id");
                int v25_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_input_text");
                int v26_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_input_audio");
                int v27_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_cached_text");
                int v28_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_cached_audio");
                int v29_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_output_text");
                int v30_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_output_audio");
                int v31_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "submit_status");
                int v32_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "ordinary_telephone");
                int v33 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "normal_tag");
                int v34 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "task_sub_id");
                int v35 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "received_status");
                int v36_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "progress");
                java.util.ArrayList v2_21 = new java.util.ArrayList(v1_2.getCount());
            } catch (int v0_17) {
                v1_2.close();
                v16.release();
                throw v0_17;
            }
            while (v1_2.moveToNext()) {
                int v38_0;
                if (!v1_2.isNull(v0_3)) {
                    v38_0 = v1_2.getString(v0_3);
                } else {
                    v38_0 = 0;
                }
                String v39;
                if (!v1_2.isNull(v4_2)) {
                    v39 = v1_2.getString(v4_2);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v1_2.isNull(v5_3)) {
                    v40 = v1_2.getString(v5_3);
                } else {
                    v40 = 0;
                }
                String v41;
                if (!v1_2.isNull(v6_1)) {
                    v41 = v1_2.getString(v6_1);
                } else {
                    v41 = 0;
                }
                String v42;
                if (!v1_2.isNull(v7_1)) {
                    v42 = v1_2.getString(v7_1);
                } else {
                    v42 = 0;
                }
                String v43;
                if (!v1_2.isNull(v8_1)) {
                    v43 = v1_2.getString(v8_1);
                } else {
                    v43 = 0;
                }
                String v44;
                if (!v1_2.isNull(v9_1)) {
                    v44 = v1_2.getString(v9_1);
                } else {
                    v44 = 0;
                }
                int v4_4;
                com.yunke.module_db.bean.CallRecordDbBean v3_17 = new com.yunke.module_db.bean.CallRecordDbBean(v38_0, v39, v40, v41, v42, v43, v44, v1_2.getLong(v10_1));
                int v37_2 = v4_2;
                int v38_1 = v5_3;
                v3_17.setId(v1_2.getLong(v11_1));
                if (!v1_2.isNull(v12_1)) {
                    v4_4 = v1_2.getString(v12_1);
                } else {
                    v4_4 = 0;
                }
                int v4_6;
                v3_17.setIntention(v4_4);
                if (!v1_2.isNull(v13_1)) {
                    v4_6 = v1_2.getString(v13_1);
                } else {
                    v4_6 = 0;
                }
                int v4_8;
                v3_17.setSummary(v4_6);
                if (!v1_2.isNull(v14_1)) {
                    v4_8 = v1_2.getString(v14_1);
                } else {
                    v4_8 = 0;
                }
                int v48_1;
                int v0_4;
                v3_17.setNextContactTime(v4_8);
                v3_17.setTipType(v1_2.getInt(v15_1));
                int v4_10 = v36_0;
                v3_17.setProgress(v1_2.getInt(v4_10));
                int v5_2 = v48_2;
                if (!v1_2.isNull(v5_2)) {
                    v48_1 = v0_3;
                    v0_4 = v1_2.getString(v5_2);
                } else {
                    v48_1 = v0_3;
                    v0_4 = 0;
                }
                int v0_8;
                v3_17.setPhoneCallId(v0_4);
                v36_0 = v4_10;
                int v0_5 = v17;
                v3_17.setCallType(v1_2.getInt(v0_5));
                v17 = v0_5;
                int v4_12 = v18_4;
                v3_17.setHangUpType(v1_2.getInt(v4_12));
                int v0_7 = v19;
                if (!v1_2.isNull(v0_7)) {
                    v19 = v0_7;
                    v0_8 = v1_2.getString(v0_7);
                } else {
                    v19 = v0_7;
                    v0_8 = 0;
                }
                int v0_10;
                v3_17.setRemark(v0_8);
                int v0_9 = v20;
                if (!v1_2.isNull(v0_9)) {
                    v20 = v0_9;
                    v0_10 = v1_2.getString(v0_9);
                } else {
                    v20 = v0_9;
                    v0_10 = 0;
                }
                int v7_3;
                v3_17.setPath(v0_10);
                v18_4 = v4_12;
                int v0_11 = v21_1;
                v3_17.setUploadStatus(v1_2.getInt(v0_11));
                int v21_0 = v6_1;
                int v4_14 = v22_1;
                int v22_0 = v5_2;
                v3_17.setCallStartTime(v1_2.getLong(v4_14));
                int v5_5 = v23_1;
                int v23_0 = v7_1;
                v3_17.setCallSeconds(v1_2.getLong(v5_5));
                int v6_3 = v24_1;
                if (!v1_2.isNull(v6_3)) {
                    v7_3 = v1_2.getString(v6_3);
                } else {
                    v7_3 = 0;
                }
                int v0_14;
                v3_17.setActionId(v7_3);
                int v24_0 = v4_14;
                int v7_4 = v25_0;
                int v25_1 = v5_5;
                v3_17.setUsageInputText(v1_2.getLong(v7_4));
                int v4_16 = v26_0;
                int v26_1 = v6_3;
                v3_17.setUsageInputAudio(v1_2.getLong(v4_16));
                int v5_7 = v27_0;
                int v27_1 = v7_4;
                v3_17.setUsageCachedText(v1_2.getLong(v5_7));
                int v7_5 = v4_16;
                int v6_5 = v28_0;
                int v28_1 = v5_7;
                v3_17.setUsageCachedAudio(v1_2.getLong(v6_5));
                int v4_18 = v29_0;
                int v29_1 = v6_5;
                v3_17.setUsageOutputText(v1_2.getLong(v4_18));
                int v5_9 = v30_0;
                int v30_1 = v7_5;
                v3_17.setUsageOutputAudio(v1_2.getLong(v5_9));
                int v6_7 = v31_0;
                v3_17.setSubmitStatus(v1_2.getInt(v6_7));
                int v31_1 = v0_11;
                int v7_7 = v32_0;
                v3_17.setOrdinaryTelephone(v1_2.getInt(v7_7));
                int v0_13 = v33;
                if (!v1_2.isNull(v0_13)) {
                    v33 = v0_13;
                    v0_14 = v1_2.getString(v0_13);
                } else {
                    v33 = v0_13;
                    v0_14 = 0;
                }
                int v0_16;
                v3_17.setNormalTag(v0_14);
                int v0_15 = v34;
                if (!v1_2.isNull(v0_15)) {
                    v34 = v0_15;
                    v0_16 = v1_2.getString(v0_15);
                } else {
                    v34 = v0_15;
                    v0_16 = 0;
                }
                v3_17.setTaskSubId(v0_16);
                int v32_5 = v4_18;
                int v0_18 = v35;
                v3_17.setReceivedStatus(v1_2.getInt(v0_18));
                v2_21.add(v3_17);
                v31_0 = v6_7;
                v6_1 = v21_0;
                v21_1 = v31_1;
                v32_0 = v7_7;
                v7_1 = v23_0;
                v23_1 = v25_1;
                v25_0 = v27_1;
                v27_0 = v28_1;
                v28_0 = v29_1;
                v29_0 = v32_5;
                v35 = v0_18;
                v4_2 = v37_2;
                v0_3 = v48_1;
                v48_2 = v22_0;
                v22_1 = v24_0;
                v24_1 = v26_1;
                v26_0 = v30_1;
                v30_0 = v5_9;
                v5_3 = v38_1;
            }
            v1_2.close();
            v16.release();
            return v2_21;
        } catch (int v0_17) {
            v16 = v2_23;
        }
    }

    public java.util.List queryByDialFamily(String p42, String p43, String p44, String p45, int p46, String p47, int p48)
    {
        java.util.ArrayList v6_40 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM call_record WHERE (phone = ? OR phone = ? OR phone LIKE ? OR phone LIKE ?) AND (? = 0 OR hang_up_type = ?) AND (? = \'\' OR task_id = ?) AND tip_type != ?  ORDER BY create_time DESC", 9);
        if (p42 != 0) {
            v6_40.bindString(1, p42);
        } else {
            v6_40.bindNull(1);
        }
        if (p43 != 0) {
            v6_40.bindString(2, p43);
        } else {
            v6_40.bindNull(2);
        }
        if (p44 != 0) {
            v6_40.bindString(3, p44);
        } else {
            v6_40.bindNull(3);
        }
        if (p45 != 0) {
            v6_40.bindString(4, p45);
        } else {
            v6_40.bindNull(4);
        }
        v6_40.bindLong(5, ((long) p46));
        v6_40.bindLong(6, ((long) p46));
        if (p47 != 0) {
            v6_40.bindString(7, p47);
        } else {
            v6_40.bindNull(7);
        }
        if (p47 != 0) {
            v6_40.bindString(8, p47);
        } else {
            v6_40.bindNull(8);
        }
        v6_40.bindLong(9, ((long) p48));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v1_12 = androidx.room.util.DBUtil.query(this.__db, v6_40, 0, 0);
        try {
            int v0_16 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "call_id");
            int v3_21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "task_id");
            int v4_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "phone");
            int v5_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "customer_id");
            int v7_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "customer_name");
            int v8_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "company");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "content");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "create_time");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "intention");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "summary");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "next_contact_time");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "tip_type");
            androidx.room.RoomSQLiteQuery v16 = v6_40;
            try {
                int v42_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "phone_call_id");
                int v43_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "call_type");
                int v44_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "hang_up_type");
                int v45_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "remark");
                int v46_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "path");
                int v47_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "upload_status");
                int v48_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "call_start_time");
                int v17_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "call_seconds");
                int v18_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "action_id");
                int v19_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "usage_input_text");
                int v20_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "usage_input_audio");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "usage_cached_text");
                int v22_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "usage_cached_audio");
                int v23_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "usage_output_text");
                int v24_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "usage_output_audio");
                int v25_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "submit_status");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "ordinary_telephone");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "normal_tag");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "task_sub_id");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "received_status");
                int v30_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_12, "progress");
                java.util.ArrayList v6_38 = new java.util.ArrayList(v1_12.getCount());
            } catch (int v0_14) {
                v1_12.close();
                v16.release();
                throw v0_14;
            }
            while (v1_12.moveToNext()) {
                int v32_0;
                if (!v1_12.isNull(v0_16)) {
                    v32_0 = v1_12.getString(v0_16);
                } else {
                    v32_0 = 0;
                }
                int v33_0;
                if (!v1_12.isNull(v3_21)) {
                    v33_0 = v1_12.getString(v3_21);
                } else {
                    v33_0 = 0;
                }
                String v34;
                if (!v1_12.isNull(v4_9)) {
                    v34 = v1_12.getString(v4_9);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v1_12.isNull(v5_3)) {
                    v35 = v1_12.getString(v5_3);
                } else {
                    v35 = 0;
                }
                String v36;
                if (!v1_12.isNull(v7_6)) {
                    v36 = v1_12.getString(v7_6);
                } else {
                    v36 = 0;
                }
                String v37;
                if (!v1_12.isNull(v8_7)) {
                    v37 = v1_12.getString(v8_7);
                } else {
                    v37 = 0;
                }
                String v38;
                if (!v1_12.isNull(v9_1)) {
                    v38 = v1_12.getString(v9_1);
                } else {
                    v38 = 0;
                }
                int v3_2;
                com.yunke.module_db.bean.CallRecordDbBean v2_17 = new com.yunke.module_db.bean.CallRecordDbBean(v32_0, v33_0, v34, v35, v36, v37, v38, v1_12.getLong(v10_1));
                int v31_2 = v3_21;
                int v32_1 = v4_9;
                v2_17.setId(v1_12.getLong(v11_1));
                if (!v1_12.isNull(v12_1)) {
                    v3_2 = v1_12.getString(v12_1);
                } else {
                    v3_2 = 0;
                }
                int v3_4;
                v2_17.setIntention(v3_2);
                if (!v1_12.isNull(v13_1)) {
                    v3_4 = v1_12.getString(v13_1);
                } else {
                    v3_4 = 0;
                }
                int v3_6;
                v2_17.setSummary(v3_4);
                if (!v1_12.isNull(v14_1)) {
                    v3_6 = v1_12.getString(v14_1);
                } else {
                    v3_6 = 0;
                }
                int v0_1;
                int v42_1;
                v2_17.setNextContactTime(v3_6);
                v2_17.setTipType(v1_12.getInt(v15_1));
                int v3_8 = v30_0;
                v2_17.setProgress(v1_12.getInt(v3_8));
                int v4_1 = v42_2;
                if (!v1_12.isNull(v4_1)) {
                    v42_1 = v0_16;
                    v0_1 = v1_12.getString(v4_1);
                } else {
                    v42_1 = v0_16;
                    v0_1 = 0;
                }
                int v0_5;
                v2_17.setPhoneCallId(v0_1);
                int v0_2 = v43_1;
                v30_0 = v3_8;
                v2_17.setCallType(v1_12.getInt(v0_2));
                int v3_11 = v44_1;
                v43_1 = v0_2;
                v2_17.setHangUpType(v1_12.getInt(v3_11));
                int v0_4 = v45_1;
                if (!v1_12.isNull(v0_4)) {
                    v45_1 = v0_4;
                    v0_5 = v1_12.getString(v0_4);
                } else {
                    v45_1 = v0_4;
                    v0_5 = 0;
                }
                int v0_7;
                v2_17.setRemark(v0_5);
                int v0_6 = v46_1;
                if (!v1_12.isNull(v0_6)) {
                    v46_1 = v0_6;
                    v0_7 = v1_12.getString(v0_6);
                } else {
                    v46_1 = v0_6;
                    v0_7 = 0;
                }
                int v8_2;
                v2_17.setPath(v0_7);
                int v0_8 = v47_1;
                v44_1 = v3_11;
                v2_17.setUploadStatus(v1_12.getInt(v0_8));
                int v3_15 = v48_1;
                int v33_5 = v4_1;
                int v47_2 = v5_3;
                v2_17.setCallStartTime(v1_12.getLong(v3_15));
                int v48_2 = v7_6;
                int v5_0 = v8_7;
                int v4_3 = v17_0;
                v2_17.setCallSeconds(v1_12.getLong(v4_3));
                int v7_1 = v18_0;
                if (!v1_12.isNull(v7_1)) {
                    v8_2 = v1_12.getString(v7_1);
                } else {
                    v8_2 = 0;
                }
                int v0_11;
                v2_17.setActionId(v8_2);
                int v17_1 = v3_15;
                int v18_1 = v4_3;
                int v8_3 = v19_0;
                v2_17.setUsageInputText(v1_12.getLong(v8_3));
                int v19_1 = v5_0;
                int v3_17 = v20_0;
                v2_17.setUsageInputAudio(v1_12.getLong(v3_17));
                int v5_1 = v7_1;
                int v20_1 = v8_3;
                int v4_5 = v21;
                v2_17.setUsageCachedText(v1_12.getLong(v4_5));
                int v8_4 = v3_17;
                v21 = v4_5;
                int v7_3 = v22_0;
                v2_17.setUsageCachedAudio(v1_12.getLong(v7_3));
                int v22_1 = v5_1;
                int v3_19 = v23_0;
                v2_17.setUsageOutputText(v1_12.getLong(v3_19));
                int v5_2 = v7_3;
                int v23_1 = v8_4;
                int v4_7 = v24_0;
                v2_17.setUsageOutputAudio(v1_12.getLong(v4_7));
                int v7_5 = v25_0;
                v2_17.setSubmitStatus(v1_12.getInt(v7_5));
                int v24_1 = v0_8;
                int v8_6 = v26;
                v2_17.setOrdinaryTelephone(v1_12.getInt(v8_6));
                int v0_10 = v27;
                if (!v1_12.isNull(v0_10)) {
                    v27 = v0_10;
                    v0_11 = v1_12.getString(v0_10);
                } else {
                    v27 = v0_10;
                    v0_11 = 0;
                }
                int v0_13;
                v2_17.setNormalTag(v0_11);
                int v0_12 = v28;
                if (!v1_12.isNull(v0_12)) {
                    v28 = v0_12;
                    v0_13 = v1_12.getString(v0_12);
                } else {
                    v28 = v0_12;
                    v0_13 = 0;
                }
                v2_17.setTaskSubId(v0_13);
                int v25_5 = v3_19;
                int v0_15 = v29;
                v2_17.setReceivedStatus(v1_12.getInt(v0_15));
                v6_38.add(v2_17);
                v29 = v0_15;
                v26 = v8_6;
                v8_7 = v19_1;
                v19_0 = v20_1;
                v20_0 = v23_1;
                v23_0 = v25_5;
                v3_21 = v31_2;
                v0_16 = v42_1;
                v25_0 = v7_5;
                v42_2 = v33_5;
                v7_6 = v48_2;
                v48_1 = v17_1;
                v17_0 = v18_1;
                v18_0 = v22_1;
                v22_0 = v5_2;
                v5_3 = v47_2;
                v47_1 = v24_1;
                v24_0 = v4_7;
                v4_9 = v32_1;
            }
            v1_12.close();
            v16.release();
            return v6_38;
        } catch (int v0_14) {
            v16 = v6_40;
        }
    }

    public com.yunke.module_db.bean.CallRecordDbBean queryByPhoneCallId(String p46)
    {
        int v2_22 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM call_record where phone_call_id = ? order by create_time desc LIMIT 1", 1);
        if (p46 != 0) {
            v2_22.bindString(1, p46);
        } else {
            v2_22.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v1_2 = androidx.room.util.DBUtil.query(this.__db, v2_22, 0, 0);
        try {
            com.yunke.module_db.bean.CallRecordDbBean v0_12 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_id");
            boolean v4_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "task_id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "phone");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "customer_id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "customer_name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "company");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "content");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "create_time");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "intention");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "summary");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "next_contact_time");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "tip_type");
            com.yunke.module_db.bean.CallRecordDbBean v3_43 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "progress");
            androidx.room.RoomSQLiteQuery v16 = v2_22;
            try {
                com.yunke.module_db.bean.CallRecordDbBean v3_1;
                int v46_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "phone_call_id");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_type");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "hang_up_type");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "remark");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "path");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "upload_status");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_start_time");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_seconds");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "action_id");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_input_text");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_input_audio");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_cached_text");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_cached_audio");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_output_text");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_output_audio");
                int v31 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "submit_status");
                int v32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "ordinary_telephone");
                int v33 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "normal_tag");
                int v34 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "task_sub_id");
                int v2_19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "received_status");
            } catch (com.yunke.module_db.bean.CallRecordDbBean v0_18) {
                v1_2.close();
                v16.release();
                throw v0_18;
            }
            if (!v1_2.moveToFirst()) {
                v3_1 = 0;
            } else {
                String v36;
                if (!v1_2.isNull(v0_12)) {
                    v36 = v1_2.getString(v0_12);
                } else {
                    v36 = 0;
                }
                String v37;
                if (!v1_2.isNull(v4_5)) {
                    v37 = v1_2.getString(v4_5);
                } else {
                    v37 = 0;
                }
                String v38;
                if (!v1_2.isNull(v5_1)) {
                    v38 = v1_2.getString(v5_1);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v1_2.isNull(v6_1)) {
                    v39 = v1_2.getString(v6_1);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v1_2.isNull(v7_1)) {
                    v40 = v1_2.getString(v7_1);
                } else {
                    v40 = 0;
                }
                String v41;
                if (!v1_2.isNull(v8_1)) {
                    v41 = v1_2.getString(v8_1);
                } else {
                    v41 = 0;
                }
                String v42;
                if (!v1_2.isNull(v9_1)) {
                    v42 = v1_2.getString(v9_1);
                } else {
                    v42 = 0;
                }
                boolean v4_3;
                com.yunke.module_db.bean.CallRecordDbBean v0_17 = new com.yunke.module_db.bean.CallRecordDbBean(v36, v37, v38, v39, v40, v41, v42, v1_2.getLong(v10_1));
                v0_17.setId(v1_2.getLong(v11_1));
                if (!v1_2.isNull(v12_1)) {
                    v4_3 = v1_2.getString(v12_1);
                } else {
                    v4_3 = 0;
                }
                boolean v4_6;
                v0_17.setIntention(v4_3);
                if (!v1_2.isNull(v13_1)) {
                    v4_6 = v1_2.getString(v13_1);
                } else {
                    v4_6 = 0;
                }
                boolean v4_8;
                v0_17.setSummary(v4_6);
                if (!v1_2.isNull(v14_1)) {
                    v4_8 = v1_2.getString(v14_1);
                } else {
                    v4_8 = 0;
                }
                com.yunke.module_db.bean.CallRecordDbBean v3_4;
                v0_17.setNextContactTime(v4_8);
                v0_17.setTipType(v1_2.getInt(v15_1));
                v0_17.setProgress(v1_2.getInt(v3_43));
                com.yunke.module_db.bean.CallRecordDbBean v3_3 = v46_1;
                if (!v1_2.isNull(v3_3)) {
                    v3_4 = v1_2.getString(v3_3);
                } else {
                    v3_4 = 0;
                }
                com.yunke.module_db.bean.CallRecordDbBean v3_10;
                v0_17.setPhoneCallId(v3_4);
                v0_17.setCallType(v1_2.getInt(v17));
                v0_17.setHangUpType(v1_2.getInt(v18));
                com.yunke.module_db.bean.CallRecordDbBean v3_9 = v19;
                if (!v1_2.isNull(v3_9)) {
                    v3_10 = v1_2.getString(v3_9);
                } else {
                    v3_10 = 0;
                }
                com.yunke.module_db.bean.CallRecordDbBean v3_12;
                v0_17.setRemark(v3_10);
                com.yunke.module_db.bean.CallRecordDbBean v3_11 = v20;
                if (!v1_2.isNull(v3_11)) {
                    v3_12 = v1_2.getString(v3_11);
                } else {
                    v3_12 = 0;
                }
                com.yunke.module_db.bean.CallRecordDbBean v3_20;
                v0_17.setPath(v3_12);
                v0_17.setUploadStatus(v1_2.getInt(v21));
                v0_17.setCallStartTime(v1_2.getLong(v22));
                v0_17.setCallSeconds(v1_2.getLong(v23));
                com.yunke.module_db.bean.CallRecordDbBean v3_19 = v24;
                if (!v1_2.isNull(v3_19)) {
                    v3_20 = v1_2.getString(v3_19);
                } else {
                    v3_20 = 0;
                }
                com.yunke.module_db.bean.CallRecordDbBean v3_39;
                v0_17.setActionId(v3_20);
                v0_17.setUsageInputText(v1_2.getLong(v25));
                v0_17.setUsageInputAudio(v1_2.getLong(v26));
                v0_17.setUsageCachedText(v1_2.getLong(v27));
                v0_17.setUsageCachedAudio(v1_2.getLong(v28));
                v0_17.setUsageOutputText(v1_2.getLong(v29));
                v0_17.setUsageOutputAudio(v1_2.getLong(v30));
                v0_17.setSubmitStatus(v1_2.getInt(v31));
                v0_17.setOrdinaryTelephone(v1_2.getInt(v32));
                com.yunke.module_db.bean.CallRecordDbBean v3_38 = v33;
                if (!v1_2.isNull(v3_38)) {
                    v3_39 = v1_2.getString(v3_38);
                } else {
                    v3_39 = 0;
                }
                com.yunke.module_db.bean.CallRecordDbBean v3_41;
                v0_17.setNormalTag(v3_39);
                com.yunke.module_db.bean.CallRecordDbBean v3_40 = v34;
                if (!v1_2.isNull(v3_40)) {
                    v3_41 = v1_2.getString(v3_40);
                } else {
                    v3_41 = 0;
                }
                v0_17.setTaskSubId(v3_41);
                v0_17.setReceivedStatus(v1_2.getInt(v2_19));
                v3_1 = v0_17;
            }
            v1_2.close();
            v16.release();
            return v3_1;
        } catch (com.yunke.module_db.bean.CallRecordDbBean v0_18) {
            v16 = v2_22;
        }
    }

    public java.util.List queryByPhoneCallIds(java.util.List p48)
    {
        java.util.ArrayList v1_30 = androidx.room.util.StringUtil.newStringBuilder();
        v1_30.append("SELECT * FROM call_record where phone_call_id IN (");
        android.database.Cursor v2_5 = p48.size();
        androidx.room.util.StringUtil.appendPlaceholders(v1_30, v2_5);
        v1_30.append(")");
        java.util.ArrayList v1_16 = androidx.room.RoomSQLiteQuery.acquire(v1_30.toString(), v2_5);
        android.database.Cursor v2_0 = p48.iterator();
        com.yunke.module_db.bean.CallRecordDbBean v3_2 = 1;
        while (v2_0.hasNext()) {
            int v4_24 = ((String) v2_0.next());
            if (v4_24 != 0) {
                v1_16.bindString(v3_2, v4_24);
            } else {
                v1_16.bindNull(v3_2);
            }
            v3_2++;
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_3 = androidx.room.util.DBUtil.query(this.__db, v1_16, 0, 0);
        try {
            int v0_10 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "call_id");
            int v4_15 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "task_id");
            int v5_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "phone");
            int v6_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "customer_id");
            int v7_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "customer_name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "company");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "content");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "create_time");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "intention");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "summary");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "next_contact_time");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "tip_type");
            androidx.room.RoomSQLiteQuery v16 = v1_16;
            try {
                int v48_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "phone_call_id");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "call_type");
                int v18_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "hang_up_type");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "remark");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "path");
                int v21_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "upload_status");
                int v22_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "call_start_time");
                int v23_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "call_seconds");
                int v24_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "action_id");
                int v25_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "usage_input_text");
                int v26_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "usage_input_audio");
                int v27_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "usage_cached_text");
                int v28_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "usage_cached_audio");
                int v29_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "usage_output_text");
                int v30_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "usage_output_audio");
                int v31_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "submit_status");
                int v32_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "ordinary_telephone");
                int v33 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "normal_tag");
                int v34 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "task_sub_id");
                int v35 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "received_status");
                int v36_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "progress");
                java.util.ArrayList v1_29 = new java.util.ArrayList(v2_3.getCount());
            } catch (int v0_17) {
                v2_3.close();
                v16.release();
                throw v0_17;
            }
            while (v2_3.moveToNext()) {
                int v38_0;
                if (!v2_3.isNull(v0_10)) {
                    v38_0 = v2_3.getString(v0_10);
                } else {
                    v38_0 = 0;
                }
                String v39;
                if (!v2_3.isNull(v4_15)) {
                    v39 = v2_3.getString(v4_15);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v2_3.isNull(v5_9)) {
                    v40 = v2_3.getString(v5_9);
                } else {
                    v40 = 0;
                }
                String v41;
                if (!v2_3.isNull(v6_7)) {
                    v41 = v2_3.getString(v6_7);
                } else {
                    v41 = 0;
                }
                String v42;
                if (!v2_3.isNull(v7_7)) {
                    v42 = v2_3.getString(v7_7);
                } else {
                    v42 = 0;
                }
                String v43;
                if (!v2_3.isNull(v8_1)) {
                    v43 = v2_3.getString(v8_1);
                } else {
                    v43 = 0;
                }
                String v44;
                if (!v2_3.isNull(v9_1)) {
                    v44 = v2_3.getString(v9_1);
                } else {
                    v44 = 0;
                }
                int v4_3;
                com.yunke.module_db.bean.CallRecordDbBean v3_17 = new com.yunke.module_db.bean.CallRecordDbBean(v38_0, v39, v40, v41, v42, v43, v44, v2_3.getLong(v10_1));
                int v37_2 = v4_15;
                int v38_1 = v5_9;
                v3_17.setId(v2_3.getLong(v11_1));
                if (!v2_3.isNull(v12_1)) {
                    v4_3 = v2_3.getString(v12_1);
                } else {
                    v4_3 = 0;
                }
                int v4_5;
                v3_17.setIntention(v4_3);
                if (!v2_3.isNull(v13_1)) {
                    v4_5 = v2_3.getString(v13_1);
                } else {
                    v4_5 = 0;
                }
                int v4_7;
                v3_17.setSummary(v4_5);
                if (!v2_3.isNull(v14_1)) {
                    v4_7 = v2_3.getString(v14_1);
                } else {
                    v4_7 = 0;
                }
                int v48_1;
                int v0_2;
                v3_17.setNextContactTime(v4_7);
                v3_17.setTipType(v2_3.getInt(v15_1));
                int v4_9 = v36_0;
                v3_17.setProgress(v2_3.getInt(v4_9));
                int v5_1 = v48_2;
                if (!v2_3.isNull(v5_1)) {
                    v48_1 = v0_10;
                    v0_2 = v2_3.getString(v5_1);
                } else {
                    v48_1 = v0_10;
                    v0_2 = 0;
                }
                int v0_7;
                v3_17.setPhoneCallId(v0_2);
                v36_0 = v4_9;
                int v0_3 = v17;
                v3_17.setCallType(v2_3.getInt(v0_3));
                v17 = v0_3;
                int v4_11 = v18_4;
                v3_17.setHangUpType(v2_3.getInt(v4_11));
                int v0_6 = v19;
                if (!v2_3.isNull(v0_6)) {
                    v19 = v0_6;
                    v0_7 = v2_3.getString(v0_6);
                } else {
                    v19 = v0_6;
                    v0_7 = 0;
                }
                int v0_9;
                v3_17.setRemark(v0_7);
                int v0_8 = v20;
                if (!v2_3.isNull(v0_8)) {
                    v20 = v0_8;
                    v0_9 = v2_3.getString(v0_8);
                } else {
                    v20 = v0_8;
                    v0_9 = 0;
                }
                int v7_1;
                v3_17.setPath(v0_9);
                v18_4 = v4_11;
                int v0_11 = v21_1;
                v3_17.setUploadStatus(v2_3.getInt(v0_11));
                int v21_0 = v6_7;
                int v4_13 = v22_1;
                int v22_0 = v5_1;
                v3_17.setCallStartTime(v2_3.getLong(v4_13));
                int v5_3 = v23_0;
                int v23_1 = v7_7;
                v3_17.setCallSeconds(v2_3.getLong(v5_3));
                int v6_1 = v24_0;
                if (!v2_3.isNull(v6_1)) {
                    v7_1 = v2_3.getString(v6_1);
                } else {
                    v7_1 = 0;
                }
                int v0_14;
                v3_17.setActionId(v7_1);
                int v24_1 = v4_13;
                int v7_2 = v25_0;
                int v25_1 = v5_3;
                v3_17.setUsageInputText(v2_3.getLong(v7_2));
                int v4_17 = v26_0;
                int v26_1 = v6_1;
                v3_17.setUsageInputAudio(v2_3.getLong(v4_17));
                int v5_5 = v27_0;
                int v27_1 = v7_2;
                v3_17.setUsageCachedText(v2_3.getLong(v5_5));
                int v7_3 = v4_17;
                int v6_3 = v28_0;
                int v28_1 = v5_5;
                v3_17.setUsageCachedAudio(v2_3.getLong(v6_3));
                int v4_19 = v29_0;
                int v29_1 = v6_3;
                v3_17.setUsageOutputText(v2_3.getLong(v4_19));
                int v5_8 = v30_0;
                int v30_1 = v7_3;
                v3_17.setUsageOutputAudio(v2_3.getLong(v5_8));
                int v6_5 = v31_0;
                v3_17.setSubmitStatus(v2_3.getInt(v6_5));
                int v31_1 = v0_11;
                int v7_5 = v32_0;
                v3_17.setOrdinaryTelephone(v2_3.getInt(v7_5));
                int v0_13 = v33;
                if (!v2_3.isNull(v0_13)) {
                    v33 = v0_13;
                    v0_14 = v2_3.getString(v0_13);
                } else {
                    v33 = v0_13;
                    v0_14 = 0;
                }
                int v0_16;
                v3_17.setNormalTag(v0_14);
                int v0_15 = v34;
                if (!v2_3.isNull(v0_15)) {
                    v34 = v0_15;
                    v0_16 = v2_3.getString(v0_15);
                } else {
                    v34 = v0_15;
                    v0_16 = 0;
                }
                v3_17.setTaskSubId(v0_16);
                int v32_5 = v4_19;
                int v0_18 = v35;
                v3_17.setReceivedStatus(v2_3.getInt(v0_18));
                v1_29.add(v3_17);
                v31_0 = v6_5;
                v6_7 = v21_0;
                v21_1 = v31_1;
                v32_0 = v7_5;
                v7_7 = v23_1;
                v23_0 = v25_1;
                v25_0 = v27_1;
                v27_0 = v28_1;
                v28_0 = v29_1;
                v29_0 = v32_5;
                v35 = v0_18;
                v4_15 = v37_2;
                v0_10 = v48_1;
                v48_2 = v22_0;
                v22_1 = v24_1;
                v24_0 = v26_1;
                v26_0 = v30_1;
                v30_0 = v5_8;
                v5_9 = v38_1;
            }
            v2_3.close();
            v16.release();
            return v1_29;
        } catch (int v0_17) {
            v16 = v1_16;
        }
    }

    public java.util.List queryCallActionId(String p48)
    {
        java.util.ArrayList v2_23 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM call_record where action_id = ? ", 1);
        if (p48 != 0) {
            v2_23.bindString(1, p48);
        } else {
            v2_23.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v1_2 = androidx.room.util.DBUtil.query(this.__db, v2_23, 0, 0);
        try {
            int v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_id");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "task_id");
            int v5_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "phone");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "customer_id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "customer_name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "company");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "content");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "create_time");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "intention");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "summary");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "next_contact_time");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "tip_type");
            androidx.room.RoomSQLiteQuery v16 = v2_23;
            try {
                int v48_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "phone_call_id");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_type");
                int v18_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "hang_up_type");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "remark");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "path");
                int v21_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "upload_status");
                int v22_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_start_time");
                int v23_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_seconds");
                int v24_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "action_id");
                int v25_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_input_text");
                int v26_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_input_audio");
                int v27_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_cached_text");
                int v28_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_cached_audio");
                int v29_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_output_text");
                int v30_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_output_audio");
                int v31_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "submit_status");
                int v32_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "ordinary_telephone");
                int v33 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "normal_tag");
                int v34 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "task_sub_id");
                int v35 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "received_status");
                int v36_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "progress");
                java.util.ArrayList v2_21 = new java.util.ArrayList(v1_2.getCount());
            } catch (int v0_17) {
                v1_2.close();
                v16.release();
                throw v0_17;
            }
            while (v1_2.moveToNext()) {
                int v38_0;
                if (!v1_2.isNull(v0_3)) {
                    v38_0 = v1_2.getString(v0_3);
                } else {
                    v38_0 = 0;
                }
                String v39;
                if (!v1_2.isNull(v4_2)) {
                    v39 = v1_2.getString(v4_2);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v1_2.isNull(v5_3)) {
                    v40 = v1_2.getString(v5_3);
                } else {
                    v40 = 0;
                }
                String v41;
                if (!v1_2.isNull(v6_1)) {
                    v41 = v1_2.getString(v6_1);
                } else {
                    v41 = 0;
                }
                String v42;
                if (!v1_2.isNull(v7_1)) {
                    v42 = v1_2.getString(v7_1);
                } else {
                    v42 = 0;
                }
                String v43;
                if (!v1_2.isNull(v8_1)) {
                    v43 = v1_2.getString(v8_1);
                } else {
                    v43 = 0;
                }
                String v44;
                if (!v1_2.isNull(v9_1)) {
                    v44 = v1_2.getString(v9_1);
                } else {
                    v44 = 0;
                }
                int v4_4;
                com.yunke.module_db.bean.CallRecordDbBean v3_17 = new com.yunke.module_db.bean.CallRecordDbBean(v38_0, v39, v40, v41, v42, v43, v44, v1_2.getLong(v10_1));
                int v37_2 = v4_2;
                int v38_1 = v5_3;
                v3_17.setId(v1_2.getLong(v11_1));
                if (!v1_2.isNull(v12_1)) {
                    v4_4 = v1_2.getString(v12_1);
                } else {
                    v4_4 = 0;
                }
                int v4_6;
                v3_17.setIntention(v4_4);
                if (!v1_2.isNull(v13_1)) {
                    v4_6 = v1_2.getString(v13_1);
                } else {
                    v4_6 = 0;
                }
                int v4_8;
                v3_17.setSummary(v4_6);
                if (!v1_2.isNull(v14_1)) {
                    v4_8 = v1_2.getString(v14_1);
                } else {
                    v4_8 = 0;
                }
                int v48_1;
                int v0_4;
                v3_17.setNextContactTime(v4_8);
                v3_17.setTipType(v1_2.getInt(v15_1));
                int v4_10 = v36_0;
                v3_17.setProgress(v1_2.getInt(v4_10));
                int v5_2 = v48_2;
                if (!v1_2.isNull(v5_2)) {
                    v48_1 = v0_3;
                    v0_4 = v1_2.getString(v5_2);
                } else {
                    v48_1 = v0_3;
                    v0_4 = 0;
                }
                int v0_8;
                v3_17.setPhoneCallId(v0_4);
                v36_0 = v4_10;
                int v0_5 = v17;
                v3_17.setCallType(v1_2.getInt(v0_5));
                v17 = v0_5;
                int v4_12 = v18_4;
                v3_17.setHangUpType(v1_2.getInt(v4_12));
                int v0_7 = v19;
                if (!v1_2.isNull(v0_7)) {
                    v19 = v0_7;
                    v0_8 = v1_2.getString(v0_7);
                } else {
                    v19 = v0_7;
                    v0_8 = 0;
                }
                int v0_10;
                v3_17.setRemark(v0_8);
                int v0_9 = v20;
                if (!v1_2.isNull(v0_9)) {
                    v20 = v0_9;
                    v0_10 = v1_2.getString(v0_9);
                } else {
                    v20 = v0_9;
                    v0_10 = 0;
                }
                int v7_3;
                v3_17.setPath(v0_10);
                v18_4 = v4_12;
                int v0_11 = v21_1;
                v3_17.setUploadStatus(v1_2.getInt(v0_11));
                int v21_0 = v6_1;
                int v4_14 = v22_1;
                int v22_0 = v5_2;
                v3_17.setCallStartTime(v1_2.getLong(v4_14));
                int v5_5 = v23_1;
                int v23_0 = v7_1;
                v3_17.setCallSeconds(v1_2.getLong(v5_5));
                int v6_3 = v24_1;
                if (!v1_2.isNull(v6_3)) {
                    v7_3 = v1_2.getString(v6_3);
                } else {
                    v7_3 = 0;
                }
                int v0_14;
                v3_17.setActionId(v7_3);
                int v24_0 = v4_14;
                int v7_4 = v25_0;
                int v25_1 = v5_5;
                v3_17.setUsageInputText(v1_2.getLong(v7_4));
                int v4_16 = v26_0;
                int v26_1 = v6_3;
                v3_17.setUsageInputAudio(v1_2.getLong(v4_16));
                int v5_7 = v27_0;
                int v27_1 = v7_4;
                v3_17.setUsageCachedText(v1_2.getLong(v5_7));
                int v7_5 = v4_16;
                int v6_5 = v28_0;
                int v28_1 = v5_7;
                v3_17.setUsageCachedAudio(v1_2.getLong(v6_5));
                int v4_18 = v29_0;
                int v29_1 = v6_5;
                v3_17.setUsageOutputText(v1_2.getLong(v4_18));
                int v5_9 = v30_0;
                int v30_1 = v7_5;
                v3_17.setUsageOutputAudio(v1_2.getLong(v5_9));
                int v6_7 = v31_0;
                v3_17.setSubmitStatus(v1_2.getInt(v6_7));
                int v31_1 = v0_11;
                int v7_7 = v32_0;
                v3_17.setOrdinaryTelephone(v1_2.getInt(v7_7));
                int v0_13 = v33;
                if (!v1_2.isNull(v0_13)) {
                    v33 = v0_13;
                    v0_14 = v1_2.getString(v0_13);
                } else {
                    v33 = v0_13;
                    v0_14 = 0;
                }
                int v0_16;
                v3_17.setNormalTag(v0_14);
                int v0_15 = v34;
                if (!v1_2.isNull(v0_15)) {
                    v34 = v0_15;
                    v0_16 = v1_2.getString(v0_15);
                } else {
                    v34 = v0_15;
                    v0_16 = 0;
                }
                v3_17.setTaskSubId(v0_16);
                int v32_5 = v4_18;
                int v0_18 = v35;
                v3_17.setReceivedStatus(v1_2.getInt(v0_18));
                v2_21.add(v3_17);
                v31_0 = v6_7;
                v6_1 = v21_0;
                v21_1 = v31_1;
                v32_0 = v7_7;
                v7_1 = v23_0;
                v23_1 = v25_1;
                v25_0 = v27_1;
                v27_0 = v28_1;
                v28_0 = v29_1;
                v29_0 = v32_5;
                v35 = v0_18;
                v4_2 = v37_2;
                v0_3 = v48_1;
                v48_2 = v22_0;
                v22_1 = v24_0;
                v24_1 = v26_1;
                v26_0 = v30_1;
                v30_0 = v5_9;
                v5_3 = v38_1;
            }
            v1_2.close();
            v16.release();
            return v2_21;
        } catch (int v0_17) {
            v16 = v2_23;
        }
    }

    public java.util.List queryFailedReports(int p46, long p47)
    {
        java.util.ArrayList v1_24 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM call_record WHERE action_id != \'\' AND create_time >= ? AND (received_status = 0 OR (submit_status = 0 AND tip_type != 0)) ORDER BY create_time DESC LIMIT ?", 2);
        v1_24.bindLong(1, p47);
        v1_24.bindLong(2, ((long) p46));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v1_24, 0, 0);
        try {
            int v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "call_id");
            int v4_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "task_id");
            int v5_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "phone");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "customer_id");
            int v7_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "customer_name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "company");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "content");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "create_time");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "intention");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "summary");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "next_contact_time");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "tip_type");
            androidx.room.RoomSQLiteQuery v16 = v1_24;
            try {
                int v46_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "phone_call_id");
                int v47_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "call_type");
                int v48 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "hang_up_type");
                int v17_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "remark");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "path");
                int v19_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "upload_status");
                int v20_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "call_start_time");
                int v21_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "call_seconds");
                int v22_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "action_id");
                int v23_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "usage_input_text");
                int v24_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "usage_input_audio");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "usage_cached_text");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "usage_cached_audio");
                int v27_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "usage_output_text");
                int v28_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "usage_output_audio");
                int v29_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "submit_status");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "ordinary_telephone");
                int v31 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "normal_tag");
                int v32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "task_sub_id");
                int v33 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "received_status");
                int v34_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "progress");
                java.util.ArrayList v1_23 = new java.util.ArrayList(v2_2.getCount());
            } catch (int v0_17) {
                v2_2.close();
                v16.release();
                throw v0_17;
            }
            while (v2_2.moveToNext()) {
                int v36_0;
                if (!v2_2.isNull(v0_3)) {
                    v36_0 = v2_2.getString(v0_3);
                } else {
                    v36_0 = 0;
                }
                int v37_0;
                if (!v2_2.isNull(v4_7)) {
                    v37_0 = v2_2.getString(v4_7);
                } else {
                    v37_0 = 0;
                }
                String v38;
                if (!v2_2.isNull(v5_3)) {
                    v38 = v2_2.getString(v5_3);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v2_2.isNull(v6_1)) {
                    v39 = v2_2.getString(v6_1);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v2_2.isNull(v7_4)) {
                    v40 = v2_2.getString(v7_4);
                } else {
                    v40 = 0;
                }
                String v41;
                if (!v2_2.isNull(v8_1)) {
                    v41 = v2_2.getString(v8_1);
                } else {
                    v41 = 0;
                }
                String v42;
                if (!v2_2.isNull(v9_1)) {
                    v42 = v2_2.getString(v9_1);
                } else {
                    v42 = 0;
                }
                int v4_3;
                com.yunke.module_db.bean.CallRecordDbBean v3_17 = new com.yunke.module_db.bean.CallRecordDbBean(v36_0, v37_0, v38, v39, v40, v41, v42, v2_2.getLong(v10_1));
                int v35_2 = v4_7;
                int v36_1 = v5_3;
                v3_17.setId(v2_2.getLong(v11_1));
                if (!v2_2.isNull(v12_1)) {
                    v4_3 = v2_2.getString(v12_1);
                } else {
                    v4_3 = 0;
                }
                int v4_5;
                v3_17.setIntention(v4_3);
                if (!v2_2.isNull(v13_1)) {
                    v4_5 = v2_2.getString(v13_1);
                } else {
                    v4_5 = 0;
                }
                int v4_8;
                v3_17.setSummary(v4_5);
                if (!v2_2.isNull(v14_1)) {
                    v4_8 = v2_2.getString(v14_1);
                } else {
                    v4_8 = 0;
                }
                int v46_1;
                int v0_4;
                v3_17.setNextContactTime(v4_8);
                v3_17.setTipType(v2_2.getInt(v15_1));
                int v4_10 = v34_0;
                v3_17.setProgress(v2_2.getInt(v4_10));
                int v5_2 = v46_2;
                if (!v2_2.isNull(v5_2)) {
                    v46_1 = v0_3;
                    v0_4 = v2_2.getString(v5_2);
                } else {
                    v46_1 = v0_3;
                    v0_4 = 0;
                }
                int v37_1;
                int v0_8;
                v3_17.setPhoneCallId(v0_4);
                int v0_5 = v47_1;
                v34_0 = v4_10;
                v3_17.setCallType(v2_2.getInt(v0_5));
                int v4_12 = v48;
                v47_1 = v0_5;
                v3_17.setHangUpType(v2_2.getInt(v4_12));
                int v0_7 = v17_5;
                if (!v2_2.isNull(v0_7)) {
                    v37_1 = v0_7;
                    v0_8 = v2_2.getString(v0_7);
                } else {
                    v37_1 = v0_7;
                    v0_8 = 0;
                }
                int v0_10;
                v3_17.setRemark(v0_8);
                int v0_9 = v18;
                if (!v2_2.isNull(v0_9)) {
                    v18 = v0_9;
                    v0_10 = v2_2.getString(v0_9);
                } else {
                    v18 = v0_9;
                    v0_10 = 0;
                }
                int v7_2;
                v3_17.setPath(v0_10);
                v48 = v4_12;
                int v0_11 = v19_1;
                v3_17.setUploadStatus(v2_2.getInt(v0_11));
                int v19_0 = v5_2;
                int v17_4 = v6_1;
                int v4_14 = v20_1;
                v3_17.setCallStartTime(v2_2.getLong(v4_14));
                int v20_0 = v7_4;
                int v5_5 = v21_1;
                v3_17.setCallSeconds(v2_2.getLong(v5_5));
                int v6_3 = v22_1;
                if (!v2_2.isNull(v6_3)) {
                    v7_2 = v2_2.getString(v6_3);
                } else {
                    v7_2 = 0;
                }
                int v0_14;
                v3_17.setActionId(v7_2);
                int v21_0 = v4_14;
                int v22_0 = v5_5;
                int v7_3 = v23_0;
                v3_17.setUsageInputText(v2_2.getLong(v7_3));
                int v23_1 = v6_3;
                int v4_16 = v24_0;
                v3_17.setUsageInputAudio(v2_2.getLong(v4_16));
                int v24_1 = v7_3;
                int v5_7 = v25;
                v3_17.setUsageCachedText(v2_2.getLong(v5_7));
                int v7_5 = v4_16;
                v25 = v5_7;
                int v6_5 = v26;
                v3_17.setUsageCachedAudio(v2_2.getLong(v6_5));
                v26 = v6_5;
                int v4_18 = v27_0;
                v3_17.setUsageOutputText(v2_2.getLong(v4_18));
                int v27_1 = v7_5;
                int v5_9 = v28_0;
                v3_17.setUsageOutputAudio(v2_2.getLong(v5_9));
                int v6_7 = v29_0;
                v3_17.setSubmitStatus(v2_2.getInt(v6_7));
                int v28_1 = v0_11;
                int v7_7 = v30;
                v3_17.setOrdinaryTelephone(v2_2.getInt(v7_7));
                int v0_13 = v31;
                if (!v2_2.isNull(v0_13)) {
                    v31 = v0_13;
                    v0_14 = v2_2.getString(v0_13);
                } else {
                    v31 = v0_13;
                    v0_14 = 0;
                }
                int v0_16;
                v3_17.setNormalTag(v0_14);
                int v0_15 = v32;
                if (!v2_2.isNull(v0_15)) {
                    v32 = v0_15;
                    v0_16 = v2_2.getString(v0_15);
                } else {
                    v32 = v0_15;
                    v0_16 = 0;
                }
                v3_17.setTaskSubId(v0_16);
                int v29_5 = v4_18;
                int v0_18 = v33;
                v3_17.setReceivedStatus(v2_2.getInt(v0_18));
                v1_23.add(v3_17);
                v33 = v0_18;
                v30 = v7_7;
                v7_4 = v20_0;
                v20_1 = v21_0;
                v21_1 = v22_0;
                v22_1 = v23_1;
                v23_0 = v24_1;
                v24_0 = v27_1;
                v27_0 = v29_5;
                v4_7 = v35_2;
                v0_3 = v46_1;
                v29_0 = v6_7;
                v6_1 = v17_4;
                v46_2 = v19_0;
                v19_1 = v28_1;
                v17_5 = v37_1;
                v28_0 = v5_9;
                v5_3 = v36_1;
            }
            v2_2.close();
            v16.release();
            return v1_23;
        } catch (int v0_17) {
            v16 = v1_24;
        }
    }

    public java.util.List queryFromPhone(String p48)
    {
        java.util.ArrayList v2_23 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM call_record where phone = ? order by create_time desc", 1);
        if (p48 != 0) {
            v2_23.bindString(1, p48);
        } else {
            v2_23.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v1_2 = androidx.room.util.DBUtil.query(this.__db, v2_23, 0, 0);
        try {
            int v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_id");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "task_id");
            int v5_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "phone");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "customer_id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "customer_name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "company");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "content");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "create_time");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "intention");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "summary");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "next_contact_time");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "tip_type");
            androidx.room.RoomSQLiteQuery v16 = v2_23;
            try {
                int v48_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "phone_call_id");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_type");
                int v18_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "hang_up_type");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "remark");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "path");
                int v21_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "upload_status");
                int v22_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_start_time");
                int v23_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_seconds");
                int v24_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "action_id");
                int v25_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_input_text");
                int v26_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_input_audio");
                int v27_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_cached_text");
                int v28_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_cached_audio");
                int v29_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_output_text");
                int v30_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_output_audio");
                int v31_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "submit_status");
                int v32_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "ordinary_telephone");
                int v33 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "normal_tag");
                int v34 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "task_sub_id");
                int v35 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "received_status");
                int v36_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "progress");
                java.util.ArrayList v2_21 = new java.util.ArrayList(v1_2.getCount());
            } catch (int v0_17) {
                v1_2.close();
                v16.release();
                throw v0_17;
            }
            while (v1_2.moveToNext()) {
                int v38_0;
                if (!v1_2.isNull(v0_3)) {
                    v38_0 = v1_2.getString(v0_3);
                } else {
                    v38_0 = 0;
                }
                String v39;
                if (!v1_2.isNull(v4_2)) {
                    v39 = v1_2.getString(v4_2);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v1_2.isNull(v5_3)) {
                    v40 = v1_2.getString(v5_3);
                } else {
                    v40 = 0;
                }
                String v41;
                if (!v1_2.isNull(v6_1)) {
                    v41 = v1_2.getString(v6_1);
                } else {
                    v41 = 0;
                }
                String v42;
                if (!v1_2.isNull(v7_1)) {
                    v42 = v1_2.getString(v7_1);
                } else {
                    v42 = 0;
                }
                String v43;
                if (!v1_2.isNull(v8_1)) {
                    v43 = v1_2.getString(v8_1);
                } else {
                    v43 = 0;
                }
                String v44;
                if (!v1_2.isNull(v9_1)) {
                    v44 = v1_2.getString(v9_1);
                } else {
                    v44 = 0;
                }
                int v4_4;
                com.yunke.module_db.bean.CallRecordDbBean v3_17 = new com.yunke.module_db.bean.CallRecordDbBean(v38_0, v39, v40, v41, v42, v43, v44, v1_2.getLong(v10_1));
                int v37_2 = v4_2;
                int v38_1 = v5_3;
                v3_17.setId(v1_2.getLong(v11_1));
                if (!v1_2.isNull(v12_1)) {
                    v4_4 = v1_2.getString(v12_1);
                } else {
                    v4_4 = 0;
                }
                int v4_6;
                v3_17.setIntention(v4_4);
                if (!v1_2.isNull(v13_1)) {
                    v4_6 = v1_2.getString(v13_1);
                } else {
                    v4_6 = 0;
                }
                int v4_8;
                v3_17.setSummary(v4_6);
                if (!v1_2.isNull(v14_1)) {
                    v4_8 = v1_2.getString(v14_1);
                } else {
                    v4_8 = 0;
                }
                int v48_1;
                int v0_4;
                v3_17.setNextContactTime(v4_8);
                v3_17.setTipType(v1_2.getInt(v15_1));
                int v4_10 = v36_0;
                v3_17.setProgress(v1_2.getInt(v4_10));
                int v5_2 = v48_2;
                if (!v1_2.isNull(v5_2)) {
                    v48_1 = v0_3;
                    v0_4 = v1_2.getString(v5_2);
                } else {
                    v48_1 = v0_3;
                    v0_4 = 0;
                }
                int v0_8;
                v3_17.setPhoneCallId(v0_4);
                v36_0 = v4_10;
                int v0_5 = v17;
                v3_17.setCallType(v1_2.getInt(v0_5));
                v17 = v0_5;
                int v4_12 = v18_4;
                v3_17.setHangUpType(v1_2.getInt(v4_12));
                int v0_7 = v19;
                if (!v1_2.isNull(v0_7)) {
                    v19 = v0_7;
                    v0_8 = v1_2.getString(v0_7);
                } else {
                    v19 = v0_7;
                    v0_8 = 0;
                }
                int v0_10;
                v3_17.setRemark(v0_8);
                int v0_9 = v20;
                if (!v1_2.isNull(v0_9)) {
                    v20 = v0_9;
                    v0_10 = v1_2.getString(v0_9);
                } else {
                    v20 = v0_9;
                    v0_10 = 0;
                }
                int v7_3;
                v3_17.setPath(v0_10);
                v18_4 = v4_12;
                int v0_11 = v21_1;
                v3_17.setUploadStatus(v1_2.getInt(v0_11));
                int v21_0 = v6_1;
                int v4_14 = v22_1;
                int v22_0 = v5_2;
                v3_17.setCallStartTime(v1_2.getLong(v4_14));
                int v5_5 = v23_1;
                int v23_0 = v7_1;
                v3_17.setCallSeconds(v1_2.getLong(v5_5));
                int v6_3 = v24_1;
                if (!v1_2.isNull(v6_3)) {
                    v7_3 = v1_2.getString(v6_3);
                } else {
                    v7_3 = 0;
                }
                int v0_14;
                v3_17.setActionId(v7_3);
                int v24_0 = v4_14;
                int v7_4 = v25_0;
                int v25_1 = v5_5;
                v3_17.setUsageInputText(v1_2.getLong(v7_4));
                int v4_16 = v26_0;
                int v26_1 = v6_3;
                v3_17.setUsageInputAudio(v1_2.getLong(v4_16));
                int v5_7 = v27_0;
                int v27_1 = v7_4;
                v3_17.setUsageCachedText(v1_2.getLong(v5_7));
                int v7_5 = v4_16;
                int v6_5 = v28_0;
                int v28_1 = v5_7;
                v3_17.setUsageCachedAudio(v1_2.getLong(v6_5));
                int v4_18 = v29_0;
                int v29_1 = v6_5;
                v3_17.setUsageOutputText(v1_2.getLong(v4_18));
                int v5_9 = v30_0;
                int v30_1 = v7_5;
                v3_17.setUsageOutputAudio(v1_2.getLong(v5_9));
                int v6_7 = v31_0;
                v3_17.setSubmitStatus(v1_2.getInt(v6_7));
                int v31_1 = v0_11;
                int v7_7 = v32_0;
                v3_17.setOrdinaryTelephone(v1_2.getInt(v7_7));
                int v0_13 = v33;
                if (!v1_2.isNull(v0_13)) {
                    v33 = v0_13;
                    v0_14 = v1_2.getString(v0_13);
                } else {
                    v33 = v0_13;
                    v0_14 = 0;
                }
                int v0_16;
                v3_17.setNormalTag(v0_14);
                int v0_15 = v34;
                if (!v1_2.isNull(v0_15)) {
                    v34 = v0_15;
                    v0_16 = v1_2.getString(v0_15);
                } else {
                    v34 = v0_15;
                    v0_16 = 0;
                }
                v3_17.setTaskSubId(v0_16);
                int v32_5 = v4_18;
                int v0_18 = v35;
                v3_17.setReceivedStatus(v1_2.getInt(v0_18));
                v2_21.add(v3_17);
                v31_0 = v6_7;
                v6_1 = v21_0;
                v21_1 = v31_1;
                v32_0 = v7_7;
                v7_1 = v23_0;
                v23_1 = v25_1;
                v25_0 = v27_1;
                v27_0 = v28_1;
                v28_0 = v29_1;
                v29_0 = v32_5;
                v35 = v0_18;
                v4_2 = v37_2;
                v0_3 = v48_1;
                v48_2 = v22_0;
                v22_1 = v24_0;
                v24_1 = v26_1;
                v26_0 = v30_1;
                v30_0 = v5_9;
                v5_3 = v38_1;
            }
            v1_2.close();
            v16.release();
            return v2_21;
        } catch (int v0_17) {
            v16 = v2_23;
        }
    }

    public java.util.List queryFromPhone(String p47, int p48)
    {
        java.util.ArrayList v2_25 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM call_record where phone = ? and hang_up_type = ? order by create_time desc", 2);
        if (p47 != 0) {
            v2_25.bindString(1, p47);
        } else {
            v2_25.bindNull(1);
        }
        v2_25.bindLong(2, ((long) p48));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v1_4 = androidx.room.util.DBUtil.query(this.__db, v2_25, 0, 0);
        try {
            int v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "call_id");
            int v4_11 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "task_id");
            int v5_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "phone");
            int v6_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "customer_id");
            int v7_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "customer_name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "company");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "content");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "create_time");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "intention");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "summary");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "next_contact_time");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "tip_type");
            androidx.room.RoomSQLiteQuery v16 = v2_25;
            try {
                int v47_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "phone_call_id");
                int v48_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "call_type");
                int v17_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "hang_up_type");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "remark");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "path");
                int v20_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "upload_status");
                int v21_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "call_start_time");
                int v22_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "call_seconds");
                int v23_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "action_id");
                int v24_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "usage_input_text");
                int v25_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "usage_input_audio");
                int v26_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "usage_cached_text");
                int v27_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "usage_cached_audio");
                int v28_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "usage_output_text");
                int v29_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "usage_output_audio");
                int v30_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "submit_status");
                int v31_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "ordinary_telephone");
                int v32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "normal_tag");
                int v33 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "task_sub_id");
                int v34 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "received_status");
                int v35_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "progress");
                java.util.ArrayList v2_23 = new java.util.ArrayList(v1_4.getCount());
            } catch (int v0_17) {
                v1_4.close();
                v16.release();
                throw v0_17;
            }
            while (v1_4.moveToNext()) {
                int v37_0;
                if (!v1_4.isNull(v0_3)) {
                    v37_0 = v1_4.getString(v0_3);
                } else {
                    v37_0 = 0;
                }
                String v38;
                if (!v1_4.isNull(v4_11)) {
                    v38 = v1_4.getString(v4_11);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v1_4.isNull(v5_3)) {
                    v39 = v1_4.getString(v5_3);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v1_4.isNull(v6_3)) {
                    v40 = v1_4.getString(v6_3);
                } else {
                    v40 = 0;
                }
                String v41;
                if (!v1_4.isNull(v7_5)) {
                    v41 = v1_4.getString(v7_5);
                } else {
                    v41 = 0;
                }
                String v42;
                if (!v1_4.isNull(v8_1)) {
                    v42 = v1_4.getString(v8_1);
                } else {
                    v42 = 0;
                }
                String v43;
                if (!v1_4.isNull(v9_1)) {
                    v43 = v1_4.getString(v9_1);
                } else {
                    v43 = 0;
                }
                int v4_3;
                com.yunke.module_db.bean.CallRecordDbBean v3_17 = new com.yunke.module_db.bean.CallRecordDbBean(v37_0, v38, v39, v40, v41, v42, v43, v1_4.getLong(v10_1));
                int v36_2 = v4_11;
                int v37_1 = v5_3;
                v3_17.setId(v1_4.getLong(v11_1));
                if (!v1_4.isNull(v12_1)) {
                    v4_3 = v1_4.getString(v12_1);
                } else {
                    v4_3 = 0;
                }
                int v4_5;
                v3_17.setIntention(v4_3);
                if (!v1_4.isNull(v13_1)) {
                    v4_5 = v1_4.getString(v13_1);
                } else {
                    v4_5 = 0;
                }
                int v4_8;
                v3_17.setSummary(v4_5);
                if (!v1_4.isNull(v14_1)) {
                    v4_8 = v1_4.getString(v14_1);
                } else {
                    v4_8 = 0;
                }
                int v47_1;
                int v0_4;
                v3_17.setNextContactTime(v4_8);
                v3_17.setTipType(v1_4.getInt(v15_1));
                int v4_10 = v35_0;
                v3_17.setProgress(v1_4.getInt(v4_10));
                int v5_1 = v47_2;
                if (!v1_4.isNull(v5_1)) {
                    v47_1 = v0_3;
                    v0_4 = v1_4.getString(v5_1);
                } else {
                    v47_1 = v0_3;
                    v0_4 = 0;
                }
                int v0_8;
                v3_17.setPhoneCallId(v0_4);
                int v0_5 = v48_1;
                v35_0 = v4_10;
                v3_17.setCallType(v1_4.getInt(v0_5));
                v48_1 = v0_5;
                int v4_13 = v17_4;
                v3_17.setHangUpType(v1_4.getInt(v4_13));
                int v0_7 = v18;
                if (!v1_4.isNull(v0_7)) {
                    v18 = v0_7;
                    v0_8 = v1_4.getString(v0_7);
                } else {
                    v18 = v0_7;
                    v0_8 = 0;
                }
                int v0_10;
                v3_17.setRemark(v0_8);
                int v0_9 = v19;
                if (!v1_4.isNull(v0_9)) {
                    v19 = v0_9;
                    v0_10 = v1_4.getString(v0_9);
                } else {
                    v19 = v0_9;
                    v0_10 = 0;
                }
                int v7_1;
                v3_17.setPath(v0_10);
                v17_4 = v4_13;
                int v0_11 = v20_1;
                v3_17.setUploadStatus(v1_4.getInt(v0_11));
                int v20_0 = v6_3;
                int v4_15 = v21_1;
                int v21_0 = v5_1;
                v3_17.setCallStartTime(v1_4.getLong(v4_15));
                int v5_5 = v22_1;
                int v22_0 = v7_5;
                v3_17.setCallSeconds(v1_4.getLong(v5_5));
                int v6_2 = v23_0;
                if (!v1_4.isNull(v6_2)) {
                    v7_1 = v1_4.getString(v6_2);
                } else {
                    v7_1 = 0;
                }
                int v0_14;
                v3_17.setActionId(v7_1);
                int v23_1 = v4_15;
                int v7_2 = v24_0;
                int v24_1 = v5_5;
                v3_17.setUsageInputText(v1_4.getLong(v7_2));
                int v4_17 = v25_0;
                int v25_1 = v6_2;
                v3_17.setUsageInputAudio(v1_4.getLong(v4_17));
                int v5_7 = v26_0;
                int v26_1 = v7_2;
                v3_17.setUsageCachedText(v1_4.getLong(v5_7));
                int v7_4 = v4_17;
                int v6_5 = v27_0;
                int v27_1 = v5_7;
                v3_17.setUsageCachedAudio(v1_4.getLong(v6_5));
                int v4_19 = v28_0;
                int v28_1 = v6_5;
                v3_17.setUsageOutputText(v1_4.getLong(v4_19));
                int v5_9 = v29_0;
                int v29_1 = v7_4;
                v3_17.setUsageOutputAudio(v1_4.getLong(v5_9));
                int v6_7 = v30_0;
                v3_17.setSubmitStatus(v1_4.getInt(v6_7));
                int v30_1 = v0_11;
                int v7_7 = v31_0;
                v3_17.setOrdinaryTelephone(v1_4.getInt(v7_7));
                int v0_13 = v32;
                if (!v1_4.isNull(v0_13)) {
                    v32 = v0_13;
                    v0_14 = v1_4.getString(v0_13);
                } else {
                    v32 = v0_13;
                    v0_14 = 0;
                }
                int v0_16;
                v3_17.setNormalTag(v0_14);
                int v0_15 = v33;
                if (!v1_4.isNull(v0_15)) {
                    v33 = v0_15;
                    v0_16 = v1_4.getString(v0_15);
                } else {
                    v33 = v0_15;
                    v0_16 = 0;
                }
                v3_17.setTaskSubId(v0_16);
                int v31_5 = v4_19;
                int v0_18 = v34;
                v3_17.setReceivedStatus(v1_4.getInt(v0_18));
                v2_23.add(v3_17);
                v30_0 = v6_7;
                v6_3 = v20_0;
                v20_1 = v30_1;
                v31_0 = v7_7;
                v7_5 = v22_0;
                v22_1 = v24_1;
                v24_0 = v26_1;
                v26_0 = v27_1;
                v27_0 = v28_1;
                v28_0 = v31_5;
                v34 = v0_18;
                v4_11 = v36_2;
                v0_3 = v47_1;
                v47_2 = v21_0;
                v21_1 = v23_1;
                v23_0 = v25_1;
                v25_0 = v29_1;
                v29_0 = v5_9;
                v5_3 = v37_1;
            }
            v1_4.close();
            v16.release();
            return v2_23;
        } catch (int v0_17) {
            v16 = v2_25;
        }
    }

    public java.util.List queryFromPhone(String p46, int p47, String p48)
    {
        java.util.ArrayList v3_28 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM call_record where phone = ? and hang_up_type = ? and task_id = ? order by create_time desc", 3);
        if (p46 != 0) {
            v3_28.bindString(1, p46);
        } else {
            v3_28.bindNull(1);
        }
        v3_28.bindLong(2, ((long) p47));
        if (p48 != 0) {
            v3_28.bindString(3, p48);
        } else {
            v3_28.bindNull(3);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v1_4 = androidx.room.util.DBUtil.query(this.__db, v3_28, 0, 0);
        try {
            int v0_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "call_id");
            int v4_14 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "task_id");
            int v5_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "phone");
            int v6_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "customer_id");
            int v7_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "customer_name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "company");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "content");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "create_time");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "intention");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "summary");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "next_contact_time");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "tip_type");
            androidx.room.RoomSQLiteQuery v16 = v3_28;
            try {
                int v46_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "phone_call_id");
                int v47_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "call_type");
                int v48_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "hang_up_type");
                int v17_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "remark");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "path");
                int v19_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "upload_status");
                int v20_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "call_start_time");
                int v21_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "call_seconds");
                int v22_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "action_id");
                int v23_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "usage_input_text");
                int v24_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "usage_input_audio");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "usage_cached_text");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "usage_cached_audio");
                int v27_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "usage_output_text");
                int v28_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "usage_output_audio");
                int v29_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "submit_status");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "ordinary_telephone");
                int v31 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "normal_tag");
                int v32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "task_sub_id");
                int v33 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "received_status");
                int v34_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "progress");
                java.util.ArrayList v3_26 = new java.util.ArrayList(v1_4.getCount());
            } catch (int v0_17) {
                v1_4.close();
                v16.release();
                throw v0_17;
            }
            while (v1_4.moveToNext()) {
                int v36_0;
                if (!v1_4.isNull(v0_7)) {
                    v36_0 = v1_4.getString(v0_7);
                } else {
                    v36_0 = 0;
                }
                int v37_0;
                if (!v1_4.isNull(v4_14)) {
                    v37_0 = v1_4.getString(v4_14);
                } else {
                    v37_0 = 0;
                }
                String v38;
                if (!v1_4.isNull(v5_9)) {
                    v38 = v1_4.getString(v5_9);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v1_4.isNull(v6_7)) {
                    v39 = v1_4.getString(v6_7);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v1_4.isNull(v7_7)) {
                    v40 = v1_4.getString(v7_7);
                } else {
                    v40 = 0;
                }
                String v41;
                if (!v1_4.isNull(v8_1)) {
                    v41 = v1_4.getString(v8_1);
                } else {
                    v41 = 0;
                }
                String v42;
                if (!v1_4.isNull(v9_1)) {
                    v42 = v1_4.getString(v9_1);
                } else {
                    v42 = 0;
                }
                int v4_2;
                com.yunke.module_db.bean.CallRecordDbBean v2_17 = new com.yunke.module_db.bean.CallRecordDbBean(v36_0, v37_0, v38, v39, v40, v41, v42, v1_4.getLong(v10_1));
                int v35_2 = v4_14;
                int v36_1 = v5_9;
                v2_17.setId(v1_4.getLong(v11_1));
                if (!v1_4.isNull(v12_1)) {
                    v4_2 = v1_4.getString(v12_1);
                } else {
                    v4_2 = 0;
                }
                int v4_4;
                v2_17.setIntention(v4_2);
                if (!v1_4.isNull(v13_1)) {
                    v4_4 = v1_4.getString(v13_1);
                } else {
                    v4_4 = 0;
                }
                int v4_6;
                v2_17.setSummary(v4_4);
                if (!v1_4.isNull(v14_1)) {
                    v4_6 = v1_4.getString(v14_1);
                } else {
                    v4_6 = 0;
                }
                int v0_3;
                int v46_1;
                v2_17.setNextContactTime(v4_6);
                v2_17.setTipType(v1_4.getInt(v15_1));
                int v4_8 = v34_0;
                v2_17.setProgress(v1_4.getInt(v4_8));
                int v5_3 = v46_2;
                if (!v1_4.isNull(v5_3)) {
                    v46_1 = v0_7;
                    v0_3 = v1_4.getString(v5_3);
                } else {
                    v46_1 = v0_7;
                    v0_3 = 0;
                }
                int v0_8;
                int v37_1;
                v2_17.setPhoneCallId(v0_3);
                int v0_4 = v47_1;
                v34_0 = v4_8;
                v2_17.setCallType(v1_4.getInt(v0_4));
                int v4_10 = v48_1;
                v47_1 = v0_4;
                v2_17.setHangUpType(v1_4.getInt(v4_10));
                int v0_6 = v17_5;
                if (!v1_4.isNull(v0_6)) {
                    v37_1 = v0_6;
                    v0_8 = v1_4.getString(v0_6);
                } else {
                    v37_1 = v0_6;
                    v0_8 = 0;
                }
                int v0_10;
                v2_17.setRemark(v0_8);
                int v0_9 = v18;
                if (!v1_4.isNull(v0_9)) {
                    v18 = v0_9;
                    v0_10 = v1_4.getString(v0_9);
                } else {
                    v18 = v0_9;
                    v0_10 = 0;
                }
                int v7_1;
                v2_17.setPath(v0_10);
                v48_1 = v4_10;
                int v0_11 = v19_1;
                v2_17.setUploadStatus(v1_4.getInt(v0_11));
                int v19_0 = v5_3;
                int v17_4 = v6_7;
                int v4_13 = v20_1;
                v2_17.setCallStartTime(v1_4.getLong(v4_13));
                int v20_0 = v7_7;
                int v5_5 = v21_0;
                v2_17.setCallSeconds(v1_4.getLong(v5_5));
                int v6_1 = v22_0;
                if (!v1_4.isNull(v6_1)) {
                    v7_1 = v1_4.getString(v6_1);
                } else {
                    v7_1 = 0;
                }
                int v0_14;
                v2_17.setActionId(v7_1);
                int v21_1 = v4_13;
                int v22_1 = v5_5;
                int v7_2 = v23_0;
                v2_17.setUsageInputText(v1_4.getLong(v7_2));
                int v23_1 = v6_1;
                int v4_16 = v24_0;
                v2_17.setUsageInputAudio(v1_4.getLong(v4_16));
                int v24_1 = v7_2;
                int v5_8 = v25;
                v2_17.setUsageCachedText(v1_4.getLong(v5_8));
                int v7_3 = v4_16;
                v25 = v5_8;
                int v6_3 = v26;
                v2_17.setUsageCachedAudio(v1_4.getLong(v6_3));
                v26 = v6_3;
                int v4_18 = v27_0;
                v2_17.setUsageOutputText(v1_4.getLong(v4_18));
                int v27_1 = v7_3;
                int v5_11 = v28_0;
                v2_17.setUsageOutputAudio(v1_4.getLong(v5_11));
                int v6_6 = v29_0;
                v2_17.setSubmitStatus(v1_4.getInt(v6_6));
                int v28_1 = v0_11;
                int v7_5 = v30;
                v2_17.setOrdinaryTelephone(v1_4.getInt(v7_5));
                int v0_13 = v31;
                if (!v1_4.isNull(v0_13)) {
                    v31 = v0_13;
                    v0_14 = v1_4.getString(v0_13);
                } else {
                    v31 = v0_13;
                    v0_14 = 0;
                }
                int v0_16;
                v2_17.setNormalTag(v0_14);
                int v0_15 = v32;
                if (!v1_4.isNull(v0_15)) {
                    v32 = v0_15;
                    v0_16 = v1_4.getString(v0_15);
                } else {
                    v32 = v0_15;
                    v0_16 = 0;
                }
                v2_17.setTaskSubId(v0_16);
                int v29_5 = v4_18;
                int v0_18 = v33;
                v2_17.setReceivedStatus(v1_4.getInt(v0_18));
                v3_26.add(v2_17);
                v33 = v0_18;
                v30 = v7_5;
                v7_7 = v20_0;
                v20_1 = v21_1;
                v21_0 = v22_1;
                v22_0 = v23_1;
                v23_0 = v24_1;
                v24_0 = v27_1;
                v27_0 = v29_5;
                v4_14 = v35_2;
                v0_7 = v46_1;
                v29_0 = v6_6;
                v6_7 = v17_4;
                v46_2 = v19_0;
                v19_1 = v28_1;
                v17_5 = v37_1;
                v28_0 = v5_11;
                v5_9 = v36_1;
            }
            v1_4.close();
            v16.release();
            return v3_26;
        } catch (int v0_17) {
            v16 = v3_28;
        }
    }

    public java.util.List queryFromPhone(String p47, String p48)
    {
        java.util.ArrayList v3_26 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM call_record where phone = ? and  task_id = ?  order by create_time desc", 2);
        if (p47 != 0) {
            v3_26.bindString(1, p47);
        } else {
            v3_26.bindNull(1);
        }
        if (p48 != 0) {
            v3_26.bindString(2, p48);
        } else {
            v3_26.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v1_3 = androidx.room.util.DBUtil.query(this.__db, v3_26, 0, 0);
        try {
            int v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "call_id");
            int v4_11 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "task_id");
            int v5_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "phone");
            int v6_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "customer_id");
            int v7_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "customer_name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "company");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "content");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "create_time");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "intention");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "summary");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "next_contact_time");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "tip_type");
            androidx.room.RoomSQLiteQuery v16 = v3_26;
            try {
                int v47_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "phone_call_id");
                int v48_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "call_type");
                int v17_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "hang_up_type");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "remark");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "path");
                int v20_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "upload_status");
                int v21_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "call_start_time");
                int v22_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "call_seconds");
                int v23_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "action_id");
                int v24_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "usage_input_text");
                int v25_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "usage_input_audio");
                int v26_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "usage_cached_text");
                int v27_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "usage_cached_audio");
                int v28_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "usage_output_text");
                int v29_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "usage_output_audio");
                int v30_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "submit_status");
                int v31_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "ordinary_telephone");
                int v32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "normal_tag");
                int v33 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "task_sub_id");
                int v34 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "received_status");
                int v35_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_3, "progress");
                java.util.ArrayList v3_24 = new java.util.ArrayList(v1_3.getCount());
            } catch (int v0_17) {
                v1_3.close();
                v16.release();
                throw v0_17;
            }
            while (v1_3.moveToNext()) {
                int v37_0;
                if (!v1_3.isNull(v0_3)) {
                    v37_0 = v1_3.getString(v0_3);
                } else {
                    v37_0 = 0;
                }
                String v38;
                if (!v1_3.isNull(v4_11)) {
                    v38 = v1_3.getString(v4_11);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v1_3.isNull(v5_3)) {
                    v39 = v1_3.getString(v5_3);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v1_3.isNull(v6_3)) {
                    v40 = v1_3.getString(v6_3);
                } else {
                    v40 = 0;
                }
                String v41;
                if (!v1_3.isNull(v7_7)) {
                    v41 = v1_3.getString(v7_7);
                } else {
                    v41 = 0;
                }
                String v42;
                if (!v1_3.isNull(v8_1)) {
                    v42 = v1_3.getString(v8_1);
                } else {
                    v42 = 0;
                }
                String v43;
                if (!v1_3.isNull(v9_1)) {
                    v43 = v1_3.getString(v9_1);
                } else {
                    v43 = 0;
                }
                int v4_2;
                com.yunke.module_db.bean.CallRecordDbBean v2_18 = new com.yunke.module_db.bean.CallRecordDbBean(v37_0, v38, v39, v40, v41, v42, v43, v1_3.getLong(v10_1));
                int v36_2 = v4_11;
                int v37_1 = v5_3;
                v2_18.setId(v1_3.getLong(v11_1));
                if (!v1_3.isNull(v12_1)) {
                    v4_2 = v1_3.getString(v12_1);
                } else {
                    v4_2 = 0;
                }
                int v4_4;
                v2_18.setIntention(v4_2);
                if (!v1_3.isNull(v13_1)) {
                    v4_4 = v1_3.getString(v13_1);
                } else {
                    v4_4 = 0;
                }
                int v4_6;
                v2_18.setSummary(v4_4);
                if (!v1_3.isNull(v14_1)) {
                    v4_6 = v1_3.getString(v14_1);
                } else {
                    v4_6 = 0;
                }
                int v47_1;
                int v0_4;
                v2_18.setNextContactTime(v4_6);
                v2_18.setTipType(v1_3.getInt(v15_1));
                int v4_9 = v35_0;
                v2_18.setProgress(v1_3.getInt(v4_9));
                int v5_1 = v47_2;
                if (!v1_3.isNull(v5_1)) {
                    v47_1 = v0_3;
                    v0_4 = v1_3.getString(v5_1);
                } else {
                    v47_1 = v0_3;
                    v0_4 = 0;
                }
                int v0_8;
                v2_18.setPhoneCallId(v0_4);
                int v0_5 = v48_1;
                v35_0 = v4_9;
                v2_18.setCallType(v1_3.getInt(v0_5));
                v48_1 = v0_5;
                int v4_12 = v17_4;
                v2_18.setHangUpType(v1_3.getInt(v4_12));
                int v0_7 = v18;
                if (!v1_3.isNull(v0_7)) {
                    v18 = v0_7;
                    v0_8 = v1_3.getString(v0_7);
                } else {
                    v18 = v0_7;
                    v0_8 = 0;
                }
                int v0_10;
                v2_18.setRemark(v0_8);
                int v0_9 = v19;
                if (!v1_3.isNull(v0_9)) {
                    v19 = v0_9;
                    v0_10 = v1_3.getString(v0_9);
                } else {
                    v19 = v0_9;
                    v0_10 = 0;
                }
                int v7_1;
                v2_18.setPath(v0_10);
                v17_4 = v4_12;
                int v0_11 = v20_1;
                v2_18.setUploadStatus(v1_3.getInt(v0_11));
                int v20_0 = v6_3;
                int v4_14 = v21_1;
                int v21_0 = v5_1;
                v2_18.setCallStartTime(v1_3.getLong(v4_14));
                int v5_5 = v22_1;
                int v22_0 = v7_7;
                v2_18.setCallSeconds(v1_3.getLong(v5_5));
                int v6_2 = v23_0;
                if (!v1_3.isNull(v6_2)) {
                    v7_1 = v1_3.getString(v6_2);
                } else {
                    v7_1 = 0;
                }
                int v0_14;
                v2_18.setActionId(v7_1);
                int v23_1 = v4_14;
                int v7_2 = v24_0;
                int v24_1 = v5_5;
                v2_18.setUsageInputText(v1_3.getLong(v7_2));
                int v4_16 = v25_0;
                int v25_1 = v6_2;
                v2_18.setUsageInputAudio(v1_3.getLong(v4_16));
                int v5_7 = v26_0;
                int v26_1 = v7_2;
                v2_18.setUsageCachedText(v1_3.getLong(v5_7));
                int v7_3 = v4_16;
                int v6_5 = v27_0;
                int v27_1 = v5_7;
                v2_18.setUsageCachedAudio(v1_3.getLong(v6_5));
                int v4_18 = v28_0;
                int v28_1 = v6_5;
                v2_18.setUsageOutputText(v1_3.getLong(v4_18));
                int v5_9 = v29_0;
                int v29_1 = v7_3;
                v2_18.setUsageOutputAudio(v1_3.getLong(v5_9));
                int v6_7 = v30_0;
                v2_18.setSubmitStatus(v1_3.getInt(v6_7));
                int v30_1 = v0_11;
                int v7_6 = v31_0;
                v2_18.setOrdinaryTelephone(v1_3.getInt(v7_6));
                int v0_13 = v32;
                if (!v1_3.isNull(v0_13)) {
                    v32 = v0_13;
                    v0_14 = v1_3.getString(v0_13);
                } else {
                    v32 = v0_13;
                    v0_14 = 0;
                }
                int v0_16;
                v2_18.setNormalTag(v0_14);
                int v0_15 = v33;
                if (!v1_3.isNull(v0_15)) {
                    v33 = v0_15;
                    v0_16 = v1_3.getString(v0_15);
                } else {
                    v33 = v0_15;
                    v0_16 = 0;
                }
                v2_18.setTaskSubId(v0_16);
                int v31_5 = v4_18;
                int v0_18 = v34;
                v2_18.setReceivedStatus(v1_3.getInt(v0_18));
                v3_24.add(v2_18);
                v30_0 = v6_7;
                v6_3 = v20_0;
                v20_1 = v30_1;
                v31_0 = v7_6;
                v7_7 = v22_0;
                v22_1 = v24_1;
                v24_0 = v26_1;
                v26_0 = v27_1;
                v27_0 = v28_1;
                v28_0 = v31_5;
                v34 = v0_18;
                v4_11 = v36_2;
                v0_3 = v47_1;
                v47_2 = v21_0;
                v21_1 = v23_1;
                v23_0 = v25_1;
                v25_0 = v29_1;
                v29_0 = v5_9;
                v5_3 = v37_1;
            }
            v1_3.close();
            v16.release();
            return v3_24;
        } catch (int v0_17) {
            v16 = v3_26;
        }
    }

    public java.util.List queryFromTask(String p48)
    {
        java.util.ArrayList v2_23 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM call_record where task_id = ? order by create_time desc", 1);
        if (p48 != 0) {
            v2_23.bindString(1, p48);
        } else {
            v2_23.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v1_2 = androidx.room.util.DBUtil.query(this.__db, v2_23, 0, 0);
        try {
            int v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_id");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "task_id");
            int v5_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "phone");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "customer_id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "customer_name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "company");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "content");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "create_time");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "intention");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "summary");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "next_contact_time");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "tip_type");
            androidx.room.RoomSQLiteQuery v16 = v2_23;
            try {
                int v48_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "phone_call_id");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_type");
                int v18_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "hang_up_type");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "remark");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "path");
                int v21_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "upload_status");
                int v22_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_start_time");
                int v23_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_seconds");
                int v24_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "action_id");
                int v25_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_input_text");
                int v26_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_input_audio");
                int v27_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_cached_text");
                int v28_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_cached_audio");
                int v29_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_output_text");
                int v30_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_output_audio");
                int v31_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "submit_status");
                int v32_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "ordinary_telephone");
                int v33 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "normal_tag");
                int v34 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "task_sub_id");
                int v35 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "received_status");
                int v36_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "progress");
                java.util.ArrayList v2_21 = new java.util.ArrayList(v1_2.getCount());
            } catch (int v0_17) {
                v1_2.close();
                v16.release();
                throw v0_17;
            }
            while (v1_2.moveToNext()) {
                int v38_0;
                if (!v1_2.isNull(v0_3)) {
                    v38_0 = v1_2.getString(v0_3);
                } else {
                    v38_0 = 0;
                }
                String v39;
                if (!v1_2.isNull(v4_2)) {
                    v39 = v1_2.getString(v4_2);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v1_2.isNull(v5_3)) {
                    v40 = v1_2.getString(v5_3);
                } else {
                    v40 = 0;
                }
                String v41;
                if (!v1_2.isNull(v6_1)) {
                    v41 = v1_2.getString(v6_1);
                } else {
                    v41 = 0;
                }
                String v42;
                if (!v1_2.isNull(v7_1)) {
                    v42 = v1_2.getString(v7_1);
                } else {
                    v42 = 0;
                }
                String v43;
                if (!v1_2.isNull(v8_1)) {
                    v43 = v1_2.getString(v8_1);
                } else {
                    v43 = 0;
                }
                String v44;
                if (!v1_2.isNull(v9_1)) {
                    v44 = v1_2.getString(v9_1);
                } else {
                    v44 = 0;
                }
                int v4_4;
                com.yunke.module_db.bean.CallRecordDbBean v3_17 = new com.yunke.module_db.bean.CallRecordDbBean(v38_0, v39, v40, v41, v42, v43, v44, v1_2.getLong(v10_1));
                int v37_2 = v4_2;
                int v38_1 = v5_3;
                v3_17.setId(v1_2.getLong(v11_1));
                if (!v1_2.isNull(v12_1)) {
                    v4_4 = v1_2.getString(v12_1);
                } else {
                    v4_4 = 0;
                }
                int v4_6;
                v3_17.setIntention(v4_4);
                if (!v1_2.isNull(v13_1)) {
                    v4_6 = v1_2.getString(v13_1);
                } else {
                    v4_6 = 0;
                }
                int v4_8;
                v3_17.setSummary(v4_6);
                if (!v1_2.isNull(v14_1)) {
                    v4_8 = v1_2.getString(v14_1);
                } else {
                    v4_8 = 0;
                }
                int v48_1;
                int v0_4;
                v3_17.setNextContactTime(v4_8);
                v3_17.setTipType(v1_2.getInt(v15_1));
                int v4_10 = v36_0;
                v3_17.setProgress(v1_2.getInt(v4_10));
                int v5_2 = v48_2;
                if (!v1_2.isNull(v5_2)) {
                    v48_1 = v0_3;
                    v0_4 = v1_2.getString(v5_2);
                } else {
                    v48_1 = v0_3;
                    v0_4 = 0;
                }
                int v0_8;
                v3_17.setPhoneCallId(v0_4);
                v36_0 = v4_10;
                int v0_5 = v17;
                v3_17.setCallType(v1_2.getInt(v0_5));
                v17 = v0_5;
                int v4_12 = v18_4;
                v3_17.setHangUpType(v1_2.getInt(v4_12));
                int v0_7 = v19;
                if (!v1_2.isNull(v0_7)) {
                    v19 = v0_7;
                    v0_8 = v1_2.getString(v0_7);
                } else {
                    v19 = v0_7;
                    v0_8 = 0;
                }
                int v0_10;
                v3_17.setRemark(v0_8);
                int v0_9 = v20;
                if (!v1_2.isNull(v0_9)) {
                    v20 = v0_9;
                    v0_10 = v1_2.getString(v0_9);
                } else {
                    v20 = v0_9;
                    v0_10 = 0;
                }
                int v7_3;
                v3_17.setPath(v0_10);
                v18_4 = v4_12;
                int v0_11 = v21_1;
                v3_17.setUploadStatus(v1_2.getInt(v0_11));
                int v21_0 = v6_1;
                int v4_14 = v22_1;
                int v22_0 = v5_2;
                v3_17.setCallStartTime(v1_2.getLong(v4_14));
                int v5_5 = v23_1;
                int v23_0 = v7_1;
                v3_17.setCallSeconds(v1_2.getLong(v5_5));
                int v6_3 = v24_1;
                if (!v1_2.isNull(v6_3)) {
                    v7_3 = v1_2.getString(v6_3);
                } else {
                    v7_3 = 0;
                }
                int v0_14;
                v3_17.setActionId(v7_3);
                int v24_0 = v4_14;
                int v7_4 = v25_0;
                int v25_1 = v5_5;
                v3_17.setUsageInputText(v1_2.getLong(v7_4));
                int v4_16 = v26_0;
                int v26_1 = v6_3;
                v3_17.setUsageInputAudio(v1_2.getLong(v4_16));
                int v5_7 = v27_0;
                int v27_1 = v7_4;
                v3_17.setUsageCachedText(v1_2.getLong(v5_7));
                int v7_5 = v4_16;
                int v6_5 = v28_0;
                int v28_1 = v5_7;
                v3_17.setUsageCachedAudio(v1_2.getLong(v6_5));
                int v4_18 = v29_0;
                int v29_1 = v6_5;
                v3_17.setUsageOutputText(v1_2.getLong(v4_18));
                int v5_9 = v30_0;
                int v30_1 = v7_5;
                v3_17.setUsageOutputAudio(v1_2.getLong(v5_9));
                int v6_7 = v31_0;
                v3_17.setSubmitStatus(v1_2.getInt(v6_7));
                int v31_1 = v0_11;
                int v7_7 = v32_0;
                v3_17.setOrdinaryTelephone(v1_2.getInt(v7_7));
                int v0_13 = v33;
                if (!v1_2.isNull(v0_13)) {
                    v33 = v0_13;
                    v0_14 = v1_2.getString(v0_13);
                } else {
                    v33 = v0_13;
                    v0_14 = 0;
                }
                int v0_16;
                v3_17.setNormalTag(v0_14);
                int v0_15 = v34;
                if (!v1_2.isNull(v0_15)) {
                    v34 = v0_15;
                    v0_16 = v1_2.getString(v0_15);
                } else {
                    v34 = v0_15;
                    v0_16 = 0;
                }
                v3_17.setTaskSubId(v0_16);
                int v32_5 = v4_18;
                int v0_18 = v35;
                v3_17.setReceivedStatus(v1_2.getInt(v0_18));
                v2_21.add(v3_17);
                v31_0 = v6_7;
                v6_1 = v21_0;
                v21_1 = v31_1;
                v32_0 = v7_7;
                v7_1 = v23_0;
                v23_1 = v25_1;
                v25_0 = v27_1;
                v27_0 = v28_1;
                v28_0 = v29_1;
                v29_0 = v32_5;
                v35 = v0_18;
                v4_2 = v37_2;
                v0_3 = v48_1;
                v48_2 = v22_0;
                v22_1 = v24_0;
                v24_1 = v26_1;
                v26_0 = v30_1;
                v30_0 = v5_9;
                v5_3 = v38_1;
            }
            v1_2.close();
            v16.release();
            return v2_21;
        } catch (int v0_17) {
            v16 = v2_23;
        }
    }

    public java.util.List queryFromTask(String p47, int p48)
    {
        java.util.ArrayList v2_25 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM call_record where task_id = ? and tip_type != ? order by create_time desc", 2);
        if (p47 != 0) {
            v2_25.bindString(1, p47);
        } else {
            v2_25.bindNull(1);
        }
        v2_25.bindLong(2, ((long) p48));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v1_4 = androidx.room.util.DBUtil.query(this.__db, v2_25, 0, 0);
        try {
            int v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "call_id");
            int v4_11 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "task_id");
            int v5_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "phone");
            int v6_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "customer_id");
            int v7_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "customer_name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "company");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "content");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "create_time");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "intention");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "summary");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "next_contact_time");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "tip_type");
            androidx.room.RoomSQLiteQuery v16 = v2_25;
            try {
                int v47_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "phone_call_id");
                int v48_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "call_type");
                int v17_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "hang_up_type");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "remark");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "path");
                int v20_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "upload_status");
                int v21_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "call_start_time");
                int v22_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "call_seconds");
                int v23_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "action_id");
                int v24_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "usage_input_text");
                int v25_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "usage_input_audio");
                int v26_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "usage_cached_text");
                int v27_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "usage_cached_audio");
                int v28_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "usage_output_text");
                int v29_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "usage_output_audio");
                int v30_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "submit_status");
                int v31_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "ordinary_telephone");
                int v32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "normal_tag");
                int v33 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "task_sub_id");
                int v34 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "received_status");
                int v35_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_4, "progress");
                java.util.ArrayList v2_23 = new java.util.ArrayList(v1_4.getCount());
            } catch (int v0_17) {
                v1_4.close();
                v16.release();
                throw v0_17;
            }
            while (v1_4.moveToNext()) {
                int v37_0;
                if (!v1_4.isNull(v0_3)) {
                    v37_0 = v1_4.getString(v0_3);
                } else {
                    v37_0 = 0;
                }
                String v38;
                if (!v1_4.isNull(v4_11)) {
                    v38 = v1_4.getString(v4_11);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v1_4.isNull(v5_3)) {
                    v39 = v1_4.getString(v5_3);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v1_4.isNull(v6_3)) {
                    v40 = v1_4.getString(v6_3);
                } else {
                    v40 = 0;
                }
                String v41;
                if (!v1_4.isNull(v7_5)) {
                    v41 = v1_4.getString(v7_5);
                } else {
                    v41 = 0;
                }
                String v42;
                if (!v1_4.isNull(v8_1)) {
                    v42 = v1_4.getString(v8_1);
                } else {
                    v42 = 0;
                }
                String v43;
                if (!v1_4.isNull(v9_1)) {
                    v43 = v1_4.getString(v9_1);
                } else {
                    v43 = 0;
                }
                int v4_3;
                com.yunke.module_db.bean.CallRecordDbBean v3_17 = new com.yunke.module_db.bean.CallRecordDbBean(v37_0, v38, v39, v40, v41, v42, v43, v1_4.getLong(v10_1));
                int v36_2 = v4_11;
                int v37_1 = v5_3;
                v3_17.setId(v1_4.getLong(v11_1));
                if (!v1_4.isNull(v12_1)) {
                    v4_3 = v1_4.getString(v12_1);
                } else {
                    v4_3 = 0;
                }
                int v4_5;
                v3_17.setIntention(v4_3);
                if (!v1_4.isNull(v13_1)) {
                    v4_5 = v1_4.getString(v13_1);
                } else {
                    v4_5 = 0;
                }
                int v4_8;
                v3_17.setSummary(v4_5);
                if (!v1_4.isNull(v14_1)) {
                    v4_8 = v1_4.getString(v14_1);
                } else {
                    v4_8 = 0;
                }
                int v47_1;
                int v0_4;
                v3_17.setNextContactTime(v4_8);
                v3_17.setTipType(v1_4.getInt(v15_1));
                int v4_10 = v35_0;
                v3_17.setProgress(v1_4.getInt(v4_10));
                int v5_1 = v47_2;
                if (!v1_4.isNull(v5_1)) {
                    v47_1 = v0_3;
                    v0_4 = v1_4.getString(v5_1);
                } else {
                    v47_1 = v0_3;
                    v0_4 = 0;
                }
                int v0_8;
                v3_17.setPhoneCallId(v0_4);
                int v0_5 = v48_1;
                v35_0 = v4_10;
                v3_17.setCallType(v1_4.getInt(v0_5));
                v48_1 = v0_5;
                int v4_13 = v17_4;
                v3_17.setHangUpType(v1_4.getInt(v4_13));
                int v0_7 = v18;
                if (!v1_4.isNull(v0_7)) {
                    v18 = v0_7;
                    v0_8 = v1_4.getString(v0_7);
                } else {
                    v18 = v0_7;
                    v0_8 = 0;
                }
                int v0_10;
                v3_17.setRemark(v0_8);
                int v0_9 = v19;
                if (!v1_4.isNull(v0_9)) {
                    v19 = v0_9;
                    v0_10 = v1_4.getString(v0_9);
                } else {
                    v19 = v0_9;
                    v0_10 = 0;
                }
                int v7_1;
                v3_17.setPath(v0_10);
                v17_4 = v4_13;
                int v0_11 = v20_1;
                v3_17.setUploadStatus(v1_4.getInt(v0_11));
                int v20_0 = v6_3;
                int v4_15 = v21_1;
                int v21_0 = v5_1;
                v3_17.setCallStartTime(v1_4.getLong(v4_15));
                int v5_5 = v22_1;
                int v22_0 = v7_5;
                v3_17.setCallSeconds(v1_4.getLong(v5_5));
                int v6_2 = v23_0;
                if (!v1_4.isNull(v6_2)) {
                    v7_1 = v1_4.getString(v6_2);
                } else {
                    v7_1 = 0;
                }
                int v0_14;
                v3_17.setActionId(v7_1);
                int v23_1 = v4_15;
                int v7_2 = v24_0;
                int v24_1 = v5_5;
                v3_17.setUsageInputText(v1_4.getLong(v7_2));
                int v4_17 = v25_0;
                int v25_1 = v6_2;
                v3_17.setUsageInputAudio(v1_4.getLong(v4_17));
                int v5_7 = v26_0;
                int v26_1 = v7_2;
                v3_17.setUsageCachedText(v1_4.getLong(v5_7));
                int v7_4 = v4_17;
                int v6_5 = v27_0;
                int v27_1 = v5_7;
                v3_17.setUsageCachedAudio(v1_4.getLong(v6_5));
                int v4_19 = v28_0;
                int v28_1 = v6_5;
                v3_17.setUsageOutputText(v1_4.getLong(v4_19));
                int v5_9 = v29_0;
                int v29_1 = v7_4;
                v3_17.setUsageOutputAudio(v1_4.getLong(v5_9));
                int v6_7 = v30_0;
                v3_17.setSubmitStatus(v1_4.getInt(v6_7));
                int v30_1 = v0_11;
                int v7_7 = v31_0;
                v3_17.setOrdinaryTelephone(v1_4.getInt(v7_7));
                int v0_13 = v32;
                if (!v1_4.isNull(v0_13)) {
                    v32 = v0_13;
                    v0_14 = v1_4.getString(v0_13);
                } else {
                    v32 = v0_13;
                    v0_14 = 0;
                }
                int v0_16;
                v3_17.setNormalTag(v0_14);
                int v0_15 = v33;
                if (!v1_4.isNull(v0_15)) {
                    v33 = v0_15;
                    v0_16 = v1_4.getString(v0_15);
                } else {
                    v33 = v0_15;
                    v0_16 = 0;
                }
                v3_17.setTaskSubId(v0_16);
                int v31_5 = v4_19;
                int v0_18 = v34;
                v3_17.setReceivedStatus(v1_4.getInt(v0_18));
                v2_23.add(v3_17);
                v30_0 = v6_7;
                v6_3 = v20_0;
                v20_1 = v30_1;
                v31_0 = v7_7;
                v7_5 = v22_0;
                v22_1 = v24_1;
                v24_0 = v26_1;
                v26_0 = v27_1;
                v27_0 = v28_1;
                v28_0 = v31_5;
                v34 = v0_18;
                v4_11 = v36_2;
                v0_3 = v47_1;
                v47_2 = v21_0;
                v21_1 = v23_1;
                v23_0 = v25_1;
                v25_0 = v29_1;
                v29_0 = v5_9;
                v5_3 = v37_1;
            }
            v1_4.close();
            v16.release();
            return v2_23;
        } catch (int v0_17) {
            v16 = v2_25;
        }
    }

    public java.util.List queryFromUpload(int p47, int p48)
    {
        java.util.ArrayList v1_25 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM call_record where upload_status = ? order by create_time desc LIMIT ?", 2);
        v1_25.bindLong(1, ((long) p47));
        v1_25.bindLong(2, ((long) p48));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v1_25, 0, 0);
        try {
            int v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "call_id");
            int v4_10 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "task_id");
            int v5_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "phone");
            int v6_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "customer_id");
            int v7_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "customer_name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "company");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "content");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "create_time");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "intention");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "summary");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "next_contact_time");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "tip_type");
            androidx.room.RoomSQLiteQuery v16 = v1_25;
            try {
                int v47_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "phone_call_id");
                int v48_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "call_type");
                int v17_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "hang_up_type");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "remark");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "path");
                int v20_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "upload_status");
                int v21_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "call_start_time");
                int v22_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "call_seconds");
                int v23_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "action_id");
                int v24_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "usage_input_text");
                int v25_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "usage_input_audio");
                int v26_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "usage_cached_text");
                int v27_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "usage_cached_audio");
                int v28_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "usage_output_text");
                int v29_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "usage_output_audio");
                int v30_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "submit_status");
                int v31_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "ordinary_telephone");
                int v32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "normal_tag");
                int v33 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "task_sub_id");
                int v34 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "received_status");
                int v35_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "progress");
                java.util.ArrayList v1_24 = new java.util.ArrayList(v2_2.getCount());
            } catch (int v0_17) {
                v2_2.close();
                v16.release();
                throw v0_17;
            }
            while (v2_2.moveToNext()) {
                int v37_0;
                if (!v2_2.isNull(v0_3)) {
                    v37_0 = v2_2.getString(v0_3);
                } else {
                    v37_0 = 0;
                }
                String v38;
                if (!v2_2.isNull(v4_10)) {
                    v38 = v2_2.getString(v4_10);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v2_2.isNull(v5_3)) {
                    v39 = v2_2.getString(v5_3);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v2_2.isNull(v6_2)) {
                    v40 = v2_2.getString(v6_2);
                } else {
                    v40 = 0;
                }
                String v41;
                if (!v2_2.isNull(v7_5)) {
                    v41 = v2_2.getString(v7_5);
                } else {
                    v41 = 0;
                }
                String v42;
                if (!v2_2.isNull(v8_1)) {
                    v42 = v2_2.getString(v8_1);
                } else {
                    v42 = 0;
                }
                String v43;
                if (!v2_2.isNull(v9_1)) {
                    v43 = v2_2.getString(v9_1);
                } else {
                    v43 = 0;
                }
                int v4_2;
                com.yunke.module_db.bean.CallRecordDbBean v3_18 = new com.yunke.module_db.bean.CallRecordDbBean(v37_0, v38, v39, v40, v41, v42, v43, v2_2.getLong(v10_1));
                int v36_2 = v4_10;
                int v37_1 = v5_3;
                v3_18.setId(v2_2.getLong(v11_1));
                if (!v2_2.isNull(v12_1)) {
                    v4_2 = v2_2.getString(v12_1);
                } else {
                    v4_2 = 0;
                }
                int v4_5;
                v3_18.setIntention(v4_2);
                if (!v2_2.isNull(v13_1)) {
                    v4_5 = v2_2.getString(v13_1);
                } else {
                    v4_5 = 0;
                }
                int v4_7;
                v3_18.setSummary(v4_5);
                if (!v2_2.isNull(v14_1)) {
                    v4_7 = v2_2.getString(v14_1);
                } else {
                    v4_7 = 0;
                }
                int v47_1;
                int v0_4;
                v3_18.setNextContactTime(v4_7);
                v3_18.setTipType(v2_2.getInt(v15_1));
                int v4_9 = v35_0;
                v3_18.setProgress(v2_2.getInt(v4_9));
                int v5_1 = v47_2;
                if (!v2_2.isNull(v5_1)) {
                    v47_1 = v0_3;
                    v0_4 = v2_2.getString(v5_1);
                } else {
                    v47_1 = v0_3;
                    v0_4 = 0;
                }
                int v0_8;
                v3_18.setPhoneCallId(v0_4);
                int v0_5 = v48_1;
                v35_0 = v4_9;
                v3_18.setCallType(v2_2.getInt(v0_5));
                v48_1 = v0_5;
                int v4_12 = v17_4;
                v3_18.setHangUpType(v2_2.getInt(v4_12));
                int v0_7 = v18;
                if (!v2_2.isNull(v0_7)) {
                    v18 = v0_7;
                    v0_8 = v2_2.getString(v0_7);
                } else {
                    v18 = v0_7;
                    v0_8 = 0;
                }
                int v0_10;
                v3_18.setRemark(v0_8);
                int v0_9 = v19;
                if (!v2_2.isNull(v0_9)) {
                    v19 = v0_9;
                    v0_10 = v2_2.getString(v0_9);
                } else {
                    v19 = v0_9;
                    v0_10 = 0;
                }
                int v7_1;
                v3_18.setPath(v0_10);
                v17_4 = v4_12;
                int v0_11 = v20_1;
                v3_18.setUploadStatus(v2_2.getInt(v0_11));
                int v20_0 = v6_2;
                int v4_14 = v21_1;
                int v21_0 = v5_1;
                v3_18.setCallStartTime(v2_2.getLong(v4_14));
                int v5_5 = v22_1;
                int v22_0 = v7_5;
                v3_18.setCallSeconds(v2_2.getLong(v5_5));
                int v6_3 = v23_1;
                if (!v2_2.isNull(v6_3)) {
                    v7_1 = v2_2.getString(v6_3);
                } else {
                    v7_1 = 0;
                }
                int v0_14;
                v3_18.setActionId(v7_1);
                int v23_0 = v4_14;
                int v7_3 = v24_0;
                int v24_1 = v5_5;
                v3_18.setUsageInputText(v2_2.getLong(v7_3));
                int v4_16 = v25_0;
                int v25_1 = v6_3;
                v3_18.setUsageInputAudio(v2_2.getLong(v4_16));
                int v5_7 = v26_0;
                int v26_1 = v7_3;
                v3_18.setUsageCachedText(v2_2.getLong(v5_7));
                int v7_4 = v4_16;
                int v6_5 = v27_0;
                int v27_1 = v5_7;
                v3_18.setUsageCachedAudio(v2_2.getLong(v6_5));
                int v4_18 = v28_0;
                int v28_1 = v6_5;
                v3_18.setUsageOutputText(v2_2.getLong(v4_18));
                int v5_9 = v29_0;
                int v29_1 = v7_4;
                v3_18.setUsageOutputAudio(v2_2.getLong(v5_9));
                int v6_7 = v30_0;
                v3_18.setSubmitStatus(v2_2.getInt(v6_7));
                int v30_1 = v0_11;
                int v7_7 = v31_0;
                v3_18.setOrdinaryTelephone(v2_2.getInt(v7_7));
                int v0_13 = v32;
                if (!v2_2.isNull(v0_13)) {
                    v32 = v0_13;
                    v0_14 = v2_2.getString(v0_13);
                } else {
                    v32 = v0_13;
                    v0_14 = 0;
                }
                int v0_16;
                v3_18.setNormalTag(v0_14);
                int v0_15 = v33;
                if (!v2_2.isNull(v0_15)) {
                    v33 = v0_15;
                    v0_16 = v2_2.getString(v0_15);
                } else {
                    v33 = v0_15;
                    v0_16 = 0;
                }
                v3_18.setTaskSubId(v0_16);
                int v31_5 = v4_18;
                int v0_18 = v34;
                v3_18.setReceivedStatus(v2_2.getInt(v0_18));
                v1_24.add(v3_18);
                v30_0 = v6_7;
                v6_2 = v20_0;
                v20_1 = v30_1;
                v31_0 = v7_7;
                v7_5 = v22_0;
                v22_1 = v24_1;
                v24_0 = v26_1;
                v26_0 = v27_1;
                v27_0 = v28_1;
                v28_0 = v31_5;
                v34 = v0_18;
                v4_10 = v36_2;
                v0_3 = v47_1;
                v47_2 = v21_0;
                v21_1 = v23_0;
                v23_1 = v25_1;
                v25_0 = v29_1;
                v29_0 = v5_9;
                v5_3 = v37_1;
            }
            v2_2.close();
            v16.release();
            return v1_24;
        } catch (int v0_17) {
            v16 = v1_25;
        }
    }

    public com.yunke.module_db.bean.CallRecordDbBean queryIntention(String p46)
    {
        int v2_22 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM call_record where phone = ? order by create_time desc LIMIT 1", 1);
        if (p46 != 0) {
            v2_22.bindString(1, p46);
        } else {
            v2_22.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v1_2 = androidx.room.util.DBUtil.query(this.__db, v2_22, 0, 0);
        try {
            com.yunke.module_db.bean.CallRecordDbBean v0_12 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_id");
            boolean v4_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "task_id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "phone");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "customer_id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "customer_name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "company");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "content");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "create_time");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "_id");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "intention");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "summary");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "next_contact_time");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "tip_type");
            com.yunke.module_db.bean.CallRecordDbBean v3_43 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "progress");
            androidx.room.RoomSQLiteQuery v16 = v2_22;
            try {
                com.yunke.module_db.bean.CallRecordDbBean v3_1;
                int v46_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "phone_call_id");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_type");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "hang_up_type");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "remark");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "path");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "upload_status");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_start_time");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "call_seconds");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "action_id");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_input_text");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_input_audio");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_cached_text");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_cached_audio");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_output_text");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "usage_output_audio");
                int v31 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "submit_status");
                int v32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "ordinary_telephone");
                int v33 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "normal_tag");
                int v34 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "task_sub_id");
                int v2_19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v1_2, "received_status");
            } catch (com.yunke.module_db.bean.CallRecordDbBean v0_18) {
                v1_2.close();
                v16.release();
                throw v0_18;
            }
            if (!v1_2.moveToFirst()) {
                v3_1 = 0;
            } else {
                String v36;
                if (!v1_2.isNull(v0_12)) {
                    v36 = v1_2.getString(v0_12);
                } else {
                    v36 = 0;
                }
                String v37;
                if (!v1_2.isNull(v4_5)) {
                    v37 = v1_2.getString(v4_5);
                } else {
                    v37 = 0;
                }
                String v38;
                if (!v1_2.isNull(v5_1)) {
                    v38 = v1_2.getString(v5_1);
                } else {
                    v38 = 0;
                }
                String v39;
                if (!v1_2.isNull(v6_1)) {
                    v39 = v1_2.getString(v6_1);
                } else {
                    v39 = 0;
                }
                String v40;
                if (!v1_2.isNull(v7_1)) {
                    v40 = v1_2.getString(v7_1);
                } else {
                    v40 = 0;
                }
                String v41;
                if (!v1_2.isNull(v8_1)) {
                    v41 = v1_2.getString(v8_1);
                } else {
                    v41 = 0;
                }
                String v42;
                if (!v1_2.isNull(v9_1)) {
                    v42 = v1_2.getString(v9_1);
                } else {
                    v42 = 0;
                }
                boolean v4_3;
                com.yunke.module_db.bean.CallRecordDbBean v0_17 = new com.yunke.module_db.bean.CallRecordDbBean(v36, v37, v38, v39, v40, v41, v42, v1_2.getLong(v10_1));
                v0_17.setId(v1_2.getLong(v11_1));
                if (!v1_2.isNull(v12_1)) {
                    v4_3 = v1_2.getString(v12_1);
                } else {
                    v4_3 = 0;
                }
                boolean v4_6;
                v0_17.setIntention(v4_3);
                if (!v1_2.isNull(v13_1)) {
                    v4_6 = v1_2.getString(v13_1);
                } else {
                    v4_6 = 0;
                }
                boolean v4_8;
                v0_17.setSummary(v4_6);
                if (!v1_2.isNull(v14_1)) {
                    v4_8 = v1_2.getString(v14_1);
                } else {
                    v4_8 = 0;
                }
                com.yunke.module_db.bean.CallRecordDbBean v3_4;
                v0_17.setNextContactTime(v4_8);
                v0_17.setTipType(v1_2.getInt(v15_1));
                v0_17.setProgress(v1_2.getInt(v3_43));
                com.yunke.module_db.bean.CallRecordDbBean v3_3 = v46_1;
                if (!v1_2.isNull(v3_3)) {
                    v3_4 = v1_2.getString(v3_3);
                } else {
                    v3_4 = 0;
                }
                com.yunke.module_db.bean.CallRecordDbBean v3_10;
                v0_17.setPhoneCallId(v3_4);
                v0_17.setCallType(v1_2.getInt(v17));
                v0_17.setHangUpType(v1_2.getInt(v18));
                com.yunke.module_db.bean.CallRecordDbBean v3_9 = v19;
                if (!v1_2.isNull(v3_9)) {
                    v3_10 = v1_2.getString(v3_9);
                } else {
                    v3_10 = 0;
                }
                com.yunke.module_db.bean.CallRecordDbBean v3_12;
                v0_17.setRemark(v3_10);
                com.yunke.module_db.bean.CallRecordDbBean v3_11 = v20;
                if (!v1_2.isNull(v3_11)) {
                    v3_12 = v1_2.getString(v3_11);
                } else {
                    v3_12 = 0;
                }
                com.yunke.module_db.bean.CallRecordDbBean v3_20;
                v0_17.setPath(v3_12);
                v0_17.setUploadStatus(v1_2.getInt(v21));
                v0_17.setCallStartTime(v1_2.getLong(v22));
                v0_17.setCallSeconds(v1_2.getLong(v23));
                com.yunke.module_db.bean.CallRecordDbBean v3_19 = v24;
                if (!v1_2.isNull(v3_19)) {
                    v3_20 = v1_2.getString(v3_19);
                } else {
                    v3_20 = 0;
                }
                com.yunke.module_db.bean.CallRecordDbBean v3_39;
                v0_17.setActionId(v3_20);
                v0_17.setUsageInputText(v1_2.getLong(v25));
                v0_17.setUsageInputAudio(v1_2.getLong(v26));
                v0_17.setUsageCachedText(v1_2.getLong(v27));
                v0_17.setUsageCachedAudio(v1_2.getLong(v28));
                v0_17.setUsageOutputText(v1_2.getLong(v29));
                v0_17.setUsageOutputAudio(v1_2.getLong(v30));
                v0_17.setSubmitStatus(v1_2.getInt(v31));
                v0_17.setOrdinaryTelephone(v1_2.getInt(v32));
                com.yunke.module_db.bean.CallRecordDbBean v3_38 = v33;
                if (!v1_2.isNull(v3_38)) {
                    v3_39 = v1_2.getString(v3_38);
                } else {
                    v3_39 = 0;
                }
                com.yunke.module_db.bean.CallRecordDbBean v3_41;
                v0_17.setNormalTag(v3_39);
                com.yunke.module_db.bean.CallRecordDbBean v3_40 = v34;
                if (!v1_2.isNull(v3_40)) {
                    v3_41 = v1_2.getString(v3_40);
                } else {
                    v3_41 = 0;
                }
                v0_17.setTaskSubId(v3_41);
                v0_17.setReceivedStatus(v1_2.getInt(v2_19));
                v3_1 = v0_17;
            }
            v1_2.close();
            v16.release();
            return v3_1;
        } catch (com.yunke.module_db.bean.CallRecordDbBean v0_18) {
            v16 = v2_22;
        }
    }

    public int updateIntention(long p3, String p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateIntention.acquire();
        if (p5 != 0) {
            v0_2.bindString(1, p5);
        } else {
            v0_2.bindNull(1);
        }
        v0_2.bindLong(2, p3);
        this.__db.beginTransaction();
        try {
            Throwable v3_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfUpdateIntention;
            v2_1.release(v0_2);
            return v3_2;
        } catch (Throwable v3_3) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfUpdateIntention.release(v0_2);
            throw v3_3;
        }
    }

    public int updateIntention(long p3, String p5, String p6)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateIntention_1.acquire();
        if (p5 != 0) {
            v0_2.bindString(1, p5);
        } else {
            v0_2.bindNull(1);
        }
        if (p6 != null) {
            v0_2.bindString(2, p6);
        } else {
            v0_2.bindNull(2);
        }
        v0_2.bindLong(3, p3);
        this.__db.beginTransaction();
        try {
            Throwable v3_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfUpdateIntention_1;
            v2_1.release(v0_2);
            return v3_2;
        } catch (Throwable v3_3) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfUpdateIntention_1.release(v0_2);
            throw v3_3;
        }
    }

    public int updatePath(long p3, String p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdatePath.acquire();
        if (p5 != 0) {
            v0_2.bindString(1, p5);
        } else {
            v0_2.bindNull(1);
        }
        v0_2.bindLong(2, p3);
        this.__db.beginTransaction();
        try {
            Throwable v3_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v2_1 = this.__preparedStmtOfUpdatePath;
            v2_1.release(v0_2);
            return v3_2;
        } catch (Throwable v3_3) {
            v2_1.__db.endTransaction();
            v2_1.__preparedStmtOfUpdatePath.release(v0_2);
            throw v3_3;
        }
    }

    public int updateReceivedStatus(long p5, int p7)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateReceivedStatus.acquire();
        v0_2.bindLong(1, ((long) p7));
        v0_2.bindLong(2, p5);
        this.__db.beginTransaction();
        try {
            Throwable v5_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v4_1 = this.__preparedStmtOfUpdateReceivedStatus;
            v4_1.release(v0_2);
            return v5_2;
        } catch (Throwable v5_3) {
            v4_1.__db.endTransaction();
            v4_1.__preparedStmtOfUpdateReceivedStatus.release(v0_2);
            throw v5_3;
        }
    }

    public int updateSubmitStatus(long p5, int p7)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateSubmitStatus.acquire();
        v0_2.bindLong(1, ((long) p7));
        v0_2.bindLong(2, p5);
        this.__db.beginTransaction();
        try {
            Throwable v5_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v4_1 = this.__preparedStmtOfUpdateSubmitStatus;
            v4_1.release(v0_2);
            return v5_2;
        } catch (Throwable v5_3) {
            v4_1.__db.endTransaction();
            v4_1.__preparedStmtOfUpdateSubmitStatus.release(v0_2);
            throw v5_3;
        }
    }

    public int updateUploadStatus(long p5, int p7)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateUploadStatus.acquire();
        v0_2.bindLong(1, ((long) p7));
        v0_2.bindLong(2, p5);
        this.__db.beginTransaction();
        try {
            Throwable v5_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            androidx.room.SharedSQLiteStatement v4_1 = this.__preparedStmtOfUpdateUploadStatus;
            v4_1.release(v0_2);
            return v5_2;
        } catch (Throwable v5_3) {
            v4_1.__db.endTransaction();
            v4_1.__preparedStmtOfUpdateUploadStatus.release(v0_2);
            throw v5_3;
        }
    }

    public long upsert(com.yunke.module_db.bean.CallRecordDbBean p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long v0_3 = this.__insertionAdapterOfCallRecordDbBean.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v2_2 = this.__db;
            v2_2.endTransaction();
            return v0_3;
        } catch (Throwable v3_1) {
            v2_2.__db.endTransaction();
            throw v3_1;
        }
    }
}
