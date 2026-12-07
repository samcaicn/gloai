package com.yunke.repository.db.dao;
public final class WechatFriendLabelDao_Impl implements com.yunke.repository.db.dao.WechatFriendLabelDao {
    private final com.yunke.repository.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfWechatFriendLabelModel;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfWechatFriendLabelModel_1;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfWechatFriendLabelDelete;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfWechatFriendLabelDeleteFriendLabel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfWechatFriendLabelDeleteFriends;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfWechatFriendLabelUpdateStart;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfWechatFriendLabelUpdateStartColor;

    public WechatFriendLabelDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__dataConverters = new com.yunke.repository.db.DataConverters();
        this.__db = p2;
        this.__insertionAdapterOfWechatFriendLabelModel = new com.yunke.repository.db.dao.WechatFriendLabelDao_Impl$1(this, p2);
        this.__insertionAdapterOfWechatFriendLabelModel_1 = new com.yunke.repository.db.dao.WechatFriendLabelDao_Impl$2(this, p2);
        this.__preparedStmtOfWechatFriendLabelDeleteFriends = new com.yunke.repository.db.dao.WechatFriendLabelDao_Impl$3(this, p2);
        this.__preparedStmtOfWechatFriendLabelDeleteFriendLabel = new com.yunke.repository.db.dao.WechatFriendLabelDao_Impl$4(this, p2);
        this.__preparedStmtOfWechatFriendLabelUpdateStart = new com.yunke.repository.db.dao.WechatFriendLabelDao_Impl$5(this, p2);
        this.__preparedStmtOfWechatFriendLabelUpdateStartColor = new com.yunke.repository.db.dao.WechatFriendLabelDao_Impl$6(this, p2);
        this.__preparedStmtOfWechatFriendLabelDelete = new com.yunke.repository.db.dao.WechatFriendLabelDao_Impl$7(this, p2);
        return;
    }

    static bridge synthetic com.yunke.repository.db.DataConverters a(com.yunke.repository.db.dao.WechatFriendLabelDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    static bridge synthetic androidx.room.RoomDatabase b(com.yunke.repository.db.dao.WechatFriendLabelDao_Impl p0)
    {
        return p0.__db;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void wechatFriendLabelDelete()
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfWechatFriendLabelDelete.acquire();
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendLabelDelete.release(v0_2);
            return;
        } catch (Throwable v1_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendLabelDelete.release(v0_2);
            throw v1_2;
        }
    }

    public void wechatFriendLabelDeleteFriendLabel(String p3, String p4, String p5, String p6)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfWechatFriendLabelDeleteFriendLabel.acquire();
        if (p3 != null) {
            v0_2.bindString(1, p3);
        } else {
            v0_2.bindNull(1);
        }
        if (p4 != null) {
            v0_2.bindString(2, p4);
        } else {
            v0_2.bindNull(2);
        }
        if (p5 != null) {
            v0_2.bindString(3, p5);
        } else {
            v0_2.bindNull(3);
        }
        if (p6 != null) {
            v0_2.bindString(4, p6);
        } else {
            v0_2.bindNull(4);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendLabelDeleteFriendLabel.release(v0_2);
            return;
        } catch (Throwable v3_7) {
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendLabelDeleteFriendLabel.release(v0_2);
            throw v3_7;
        }
    }

    public void wechatFriendLabelDeleteFriends(String p3, String p4, String p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfWechatFriendLabelDeleteFriends.acquire();
        if (p3 != null) {
            v0_2.bindString(1, p3);
        } else {
            v0_2.bindNull(1);
        }
        if (p4 != null) {
            v0_2.bindString(2, p4);
        } else {
            v0_2.bindNull(2);
        }
        if (p5 != null) {
            v0_2.bindString(3, p5);
        } else {
            v0_2.bindNull(3);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendLabelDeleteFriends.release(v0_2);
            return;
        } catch (Throwable v3_6) {
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendLabelDeleteFriends.release(v0_2);
            throw v3_6;
        }
    }

    public long wechatFriendLabelInsert(com.yunke.repository.db.table.WechatFriendLabelModel p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            androidx.room.RoomDatabase v0_4 = this.__insertionAdapterOfWechatFriendLabelModel.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v0_4;
        } catch (Throwable v3_1) {
            this.__db.endTransaction();
            throw v3_1;
        }
    }

    public varargs void wechatFriendLabelInsert(com.yunke.repository.db.table.WechatFriendLabelModel[] p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfWechatFriendLabelModel_1.insert(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public java.util.List wechatFriendLabelQueryFriends(String p19, String p20, String p21)
    {
        androidx.room.RoomSQLiteQuery v4_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * From wechat_friend_label_table where userId=? AND userWxId=? AND friendWxId=?", 3);
        if (p19 != null) {
            v4_1.bindString(1, p19);
        } else {
            v4_1.bindNull(1);
        }
        if (p20 != null) {
            v4_1.bindString(2, p20);
        } else {
            v4_1.bindNull(2);
        }
        if (p21 != null) {
            v4_1.bindString(3, p21);
        } else {
            v4_1.bindNull(3);
        }
        this.__db.assertNotSuspendingTransaction();
        int v3_1 = 0;
        android.database.Cursor v5_0 = androidx.room.util.DBUtil.query(this.__db, v4_1, 0, 0);
        try {
            Throwable v0_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "userId");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "userWxId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendWxId");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "labelName");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "createTime");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "updateTime");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "startLabel");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "backgroundColor");
            java.util.ArrayList v14_1 = new java.util.ArrayList(v5_0.getCount());
        } catch (Throwable v0_2) {
            v5_0.close();
            v4_1.release();
            throw v0_2;
        }
        while (v5_0.moveToNext()) {
            int v2_15;
            com.yunke.repository.db.table.WechatFriendLabelModel v15_3 = new com.yunke.repository.db.table.WechatFriendLabelModel();
            if (!v5_0.isNull(v0_6)) {
                v2_15 = v5_0.getString(v0_6);
            } else {
                v2_15 = v3_1;
            }
            int v2_17;
            v15_3.setUserId(v2_15);
            if (!v5_0.isNull(v7_1)) {
                v2_17 = v5_0.getString(v7_1);
            } else {
                v2_17 = v3_1;
            }
            int v2_19;
            v15_3.setUserWxId(v2_17);
            if (!v5_0.isNull(v8_1)) {
                v2_19 = v5_0.getString(v8_1);
            } else {
                v2_19 = v3_1;
            }
            int v2_21;
            v15_3.setFriendWxId(v2_19);
            if (!v5_0.isNull(v9_1)) {
                v2_21 = v5_0.getString(v9_1);
            } else {
                v2_21 = v3_1;
            }
            int v2_23;
            v15_3.setLabelName(v2_21);
            if (!v5_0.isNull(v10_1)) {
                v2_23 = Long.valueOf(v5_0.getLong(v10_1));
            } else {
                v2_23 = v3_1;
            }
            int v2_3;
            v15_3.setCreateTime(this.__dataConverters.fromTimestamp(v2_23));
            if (!v5_0.isNull(v11_1)) {
                v2_3 = Long.valueOf(v5_0.getLong(v11_1));
            } else {
                v2_3 = 0;
            }
            int v2_7;
            v15_3.setUpdateTime(this.__dataConverters.fromTimestamp(v2_3));
            if (!v5_0.isNull(v12_1)) {
                v2_7 = Integer.valueOf(v5_0.getInt(v12_1));
            } else {
                v2_7 = 0;
            }
            int v2_10;
            if (v2_7 != 0) {
                int v2_9;
                if (v2_7.intValue() == 0) {
                    v2_9 = 0;
                } else {
                    v2_9 = 1;
                }
                v2_10 = Boolean.valueOf(v2_9);
            } else {
                v2_10 = 0;
            }
            int v2_12;
            v15_3.setStartLabel(v2_10);
            if (!v5_0.isNull(v13_1)) {
                v2_12 = v5_0.getString(v13_1);
            } else {
                v2_12 = 0;
            }
            v15_3.setBackgroundColor(v2_12);
            v14_1.add(v15_3);
            v3_1 = 0;
        }
        v5_0.close();
        v4_1.release();
        return v14_1;
    }

    public java.util.List wechatFriendLabelQueryFriends2(String p39, String p40, int p41, int p42)
    {
        java.util.ArrayList v3_22 = androidx.room.RoomSQLiteQuery.acquire("select it.* from wechat_friend_label_table t left join wechat_friend_information_table it on t.userWxId = it.userWxId and t.friendWxId  = it.friendWxId and t.userId = it.userId where t.labelName =? AND t.userId=?   limit ? offset ?  ", 4);
        if (p40 != null) {
            v3_22.bindString(1, p40);
        } else {
            v3_22.bindNull(1);
        }
        if (p39 != null) {
            v3_22.bindString(2, p39);
        } else {
            v3_22.bindNull(2);
        }
        v3_22.bindLong(3, ((long) p42));
        v3_22.bindLong(4, ((long) p41));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6_2 = androidx.room.util.DBUtil.query(this.__db, v3_22, 0, 0);
        try {
            int v0_40 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "id");
            int v7_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "userWxId");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendWxId");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendPhone");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendHeaderUrl");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "avatarLocalPath");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "avatarUpdateTime");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "avatarSyncTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendNickName");
            int v2_15 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendRemark");
            int v4_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendPhoneRemark");
            androidx.room.RoomSQLiteQuery v16 = v3_22;
            try {
                int v41_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendArea");
                int v42_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendDesc");
                int v17_25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "source");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "channel");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "remark");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "labelNames");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "createTime");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "updateTime");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "syncTime");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "localCommunicationTime");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "companyWechat");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "communicationStatus");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "salesProgressStr");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "contactResultsStr");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "personalWechat");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "top");
                int v31 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "star");
                int v32_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendSex");
                java.util.ArrayList v3_20 = new java.util.ArrayList(v6_2.getCount());
            } catch (int v0_68) {
                v6_2.close();
                v16.release();
                throw v0_68;
            }
            while (v6_2.moveToNext()) {
                int v0_2;
                int v34;
                com.yunke.repository.db.table.WechatFriendInformationModel v5_3 = new com.yunke.repository.db.table.WechatFriendInformationModel();
                if (!v6_2.isNull(v0_40)) {
                    v34 = v0_40;
                    v0_2 = v6_2.getString(v0_40);
                } else {
                    v34 = v0_40;
                    v0_2 = 0;
                }
                int v0_4;
                v5_3.setId(v0_2);
                if (!v6_2.isNull(v7_7)) {
                    v0_4 = v6_2.getString(v7_7);
                } else {
                    v0_4 = 0;
                }
                int v0_6;
                v5_3.setUserId(v0_4);
                if (!v6_2.isNull(v8_1)) {
                    v0_6 = v6_2.getString(v8_1);
                } else {
                    v0_6 = 0;
                }
                int v0_8;
                v5_3.setUserWxId(v0_6);
                if (!v6_2.isNull(v9_1)) {
                    v0_8 = v6_2.getString(v9_1);
                } else {
                    v0_8 = 0;
                }
                int v0_10;
                v5_3.setFriendWxId(v0_8);
                if (!v6_2.isNull(v10_1)) {
                    v0_10 = v6_2.getString(v10_1);
                } else {
                    v0_10 = 0;
                }
                int v0_13;
                v5_3.setFriendPhone(v0_10);
                if (!v6_2.isNull(v11_1)) {
                    v0_13 = v6_2.getString(v11_1);
                } else {
                    v0_13 = 0;
                }
                int v0_15;
                v5_3.setFriendHeaderUrl(v0_13);
                if (!v6_2.isNull(v12_1)) {
                    v0_15 = v6_2.getString(v12_1);
                } else {
                    v0_15 = 0;
                }
                int v0_17;
                v5_3.setAvatarLocalPath(v0_15);
                if (!v6_2.isNull(v13_1)) {
                    v0_17 = Long.valueOf(v6_2.getLong(v13_1));
                } else {
                    v0_17 = 0;
                }
                int v33_2 = v7_7;
                int v0_21;
                v5_3.setAvatarUpdateTime(this.__dataConverters.fromTimestamp(v0_17));
                if (!v6_2.isNull(v14_1)) {
                    v0_21 = Long.valueOf(v6_2.getLong(v14_1));
                } else {
                    v0_21 = 0;
                }
                int v0_24;
                v5_3.setAvatarSyncTime(this.__dataConverters.fromTimestamp(v0_21));
                if (!v6_2.isNull(v15_1)) {
                    v0_24 = v6_2.getString(v15_1);
                } else {
                    v0_24 = 0;
                }
                int v0_27;
                v5_3.setFriendNickName(v0_24);
                if (!v6_2.isNull(v2_15)) {
                    v0_27 = v6_2.getString(v2_15);
                } else {
                    v0_27 = 0;
                }
                int v0_29;
                v5_3.setFriendRemark(v0_27);
                if (!v6_2.isNull(v4_3)) {
                    v0_29 = v6_2.getString(v4_3);
                } else {
                    v0_29 = 0;
                }
                int v7_4;
                v5_3.setFriendPhoneRemark(v0_29);
                int v0_30 = v32_0;
                if (!v6_2.isNull(v0_30)) {
                    v7_4 = Integer.valueOf(v6_2.getInt(v0_30));
                } else {
                    v7_4 = 0;
                }
                int v35_2;
                int v0_31;
                v5_3.setFriendSex(v7_4);
                int v7_5 = v41_2;
                if (!v6_2.isNull(v7_5)) {
                    v35_2 = v0_30;
                    v0_31 = v6_2.getString(v7_5);
                } else {
                    v35_2 = v0_30;
                    v0_31 = 0;
                }
                int v0_33;
                v5_3.setFriendArea(v0_31);
                int v0_32 = v42_1;
                if (!v6_2.isNull(v0_32)) {
                    v42_1 = v0_32;
                    v0_33 = v6_2.getString(v0_32);
                } else {
                    v42_1 = v0_32;
                    v0_33 = 0;
                }
                int v32_5;
                int v0_36;
                v5_3.setFriendDesc(v0_33);
                int v0_34 = v17_25;
                if (!v6_2.isNull(v0_34)) {
                    v32_5 = v0_34;
                    v0_36 = Integer.valueOf(v6_2.getInt(v0_34));
                } else {
                    v32_5 = v0_34;
                    v0_36 = 0;
                }
                int v0_38;
                v5_3.setSource(v0_36);
                int v0_37 = v18;
                if (!v6_2.isNull(v0_37)) {
                    v18 = v0_37;
                    v0_38 = Integer.valueOf(v6_2.getInt(v0_37));
                } else {
                    v18 = v0_37;
                    v0_38 = 0;
                }
                int v0_41;
                v5_3.setChannel(v0_38);
                int v0_39 = v19;
                if (!v6_2.isNull(v0_39)) {
                    v19 = v0_39;
                    v0_41 = v6_2.getString(v0_39);
                } else {
                    v19 = v0_39;
                    v0_41 = 0;
                }
                int v0_43;
                v5_3.setRemark(v0_41);
                int v0_42 = v20;
                if (!v6_2.isNull(v0_42)) {
                    v20 = v0_42;
                    v0_43 = v6_2.getString(v0_42);
                } else {
                    v20 = v0_42;
                    v0_43 = 0;
                }
                int v0_45;
                v5_3.setLabelNames(v0_43);
                int v0_44 = v21;
                if (!v6_2.isNull(v0_44)) {
                    v21 = v0_44;
                    v0_45 = Long.valueOf(v6_2.getLong(v0_44));
                } else {
                    v21 = v0_44;
                    v0_45 = 0;
                }
                int v41_1 = v2_15;
                int v2_6;
                v5_3.setCreateTime(this.__dataConverters.fromTimestamp(v0_45));
                int v0_47 = v22;
                if (!v6_2.isNull(v0_47)) {
                    v2_6 = Long.valueOf(v6_2.getLong(v0_47));
                } else {
                    v2_6 = 0;
                }
                v22 = v0_47;
                int v2_8;
                v5_3.setUpdateTime(this.__dataConverters.fromTimestamp(v2_6));
                int v0_50 = v23;
                if (!v6_2.isNull(v0_50)) {
                    v2_8 = Long.valueOf(v6_2.getLong(v0_50));
                } else {
                    v2_8 = 0;
                }
                v23 = v0_50;
                int v2_10;
                v5_3.setSyncTime(this.__dataConverters.fromTimestamp(v2_8));
                int v0_53 = v24;
                if (!v6_2.isNull(v0_53)) {
                    v2_10 = Long.valueOf(v6_2.getLong(v0_53));
                } else {
                    v2_10 = 0;
                }
                v24 = v0_53;
                int v2_13;
                v5_3.setLocalCommunicationTime(this.__dataConverters.fromTimestamp(v2_10));
                int v0_56 = v25;
                if (!v6_2.isNull(v0_56)) {
                    v2_13 = Integer.valueOf(v6_2.getInt(v0_56));
                } else {
                    v2_13 = 0;
                }
                int v0_57;
                v5_3.setCompanyWechat(v2_13);
                int v2_14 = v26;
                if (!v6_2.isNull(v2_14)) {
                    v25 = v0_56;
                    v0_57 = Integer.valueOf(v6_2.getInt(v2_14));
                } else {
                    v25 = v0_56;
                    v0_57 = 0;
                }
                int v0_59;
                v5_3.setCommunicationStatus(v0_57);
                int v0_58 = v27;
                if (!v6_2.isNull(v0_58)) {
                    v27 = v0_58;
                    v0_59 = v6_2.getString(v0_58);
                } else {
                    v27 = v0_58;
                    v0_59 = 0;
                }
                int v0_61;
                v5_3.setSalesProgressStr(v0_59);
                int v0_60 = v28;
                if (!v6_2.isNull(v0_60)) {
                    v28 = v0_60;
                    v0_61 = v6_2.getString(v0_60);
                } else {
                    v28 = v0_60;
                    v0_61 = 0;
                }
                int v0_63;
                v5_3.setContactResultsStr(v0_61);
                int v0_62 = v29;
                if (!v6_2.isNull(v0_62)) {
                    v29 = v0_62;
                    v0_63 = v6_2.getString(v0_62);
                } else {
                    v29 = v0_62;
                    v0_63 = 0;
                }
                int v0_65;
                v5_3.setPersonalWechat(v0_63);
                int v0_64 = v30;
                v30 = v0_64;
                if (v6_2.getInt(v0_64) == 0) {
                    v0_65 = 0;
                } else {
                    v0_65 = 1;
                }
                int v0_67;
                v5_3.setTop(v0_65);
                int v0_66 = v31;
                if (!v6_2.isNull(v0_66)) {
                    v31 = v0_66;
                    v0_67 = Integer.valueOf(v6_2.getInt(v0_66));
                } else {
                    v31 = v0_66;
                    v0_67 = 0;
                }
                v5_3.setStar(v0_67);
                v3_20.add(v5_3);
                v26 = v2_14;
                v17_25 = v32_5;
                v0_40 = v34;
                v32_0 = v35_2;
                v2_15 = v41_1;
                v41_2 = v7_5;
                v7_7 = v33_2;
            }
            v6_2.close();
            v16.release();
            return v3_20;
        } catch (int v0_68) {
            v16 = v3_22;
        }
    }

    public java.util.List wechatFriendLabelQueryFriendsLabels(String p4, String p5, String p6)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT labelName From wechat_friend_label_table where userId=? AND userWxId=? AND friendWxId=?", 3);
        if (p4 != null) {
            v0_1.bindString(1, p4);
        } else {
            v0_1.bindNull(1);
        }
        if (p5 != null) {
            v0_1.bindString(2, p5);
        } else {
            v0_1.bindNull(2);
        }
        if (p6 != 0) {
            v0_1.bindString(3, p6);
        } else {
            v0_1.bindNull(3);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v4_3 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            java.util.ArrayList v1_2 = new java.util.ArrayList(v4_3.getCount());
        } catch (Throwable v5_2) {
            v4_3.close();
            v0_1.release();
            throw v5_2;
        }
        while (v4_3.moveToNext()) {
            String v2_3;
            if (!v4_3.isNull(0)) {
                v2_3 = v4_3.getString(0);
            } else {
                v2_3 = 0;
            }
            v1_2.add(v2_3);
        }
        v4_3.close();
        v0_1.release();
        return v1_2;
    }

    public androidx.lifecycle.LiveData wechatFriendLabelQueryLabelCount(String p4)
    {
        int v0_2 = androidx.room.RoomSQLiteQuery.acquire("select labelName, backgroundColor , startLabel,count(*) as labelCount from wechat_friend_label_table where  userId=? group by labelName ", 1);
        if (p4 != null) {
            v0_2.bindString(1, p4);
        } else {
            v0_2.bindNull(1);
        }
        return this.__db.getInvalidationTracker().createLiveData(new String[] {"wechat_friend_label_table"}), 0, new com.yunke.repository.db.dao.WechatFriendLabelDao_Impl$8(this, v0_2));
    }

    public java.util.List wechatFriendLabelQueryLabelFriends(String p5, String p6)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT friendWxId From wechat_friend_label_table where userId=? AND labelName=?", 2);
        if (p5 != null) {
            v0_1.bindString(1, p5);
        } else {
            v0_1.bindNull(1);
        }
        if (p6 != null) {
            v0_1.bindString(2, p6);
        } else {
            v0_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5_3 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            java.util.ArrayList v2_1 = new java.util.ArrayList(v5_3.getCount());
        } catch (Throwable v6_2) {
            v5_3.close();
            v0_1.release();
            throw v6_2;
        }
        while (v5_3.moveToNext()) {
            String v3_3;
            if (!v5_3.isNull(0)) {
                v3_3 = v5_3.getString(0);
            } else {
                v3_3 = 0;
            }
            v2_1.add(v3_3);
        }
        v5_3.close();
        v0_1.release();
        return v2_1;
    }

    public java.util.List wechatFriendLabelQueryLabelFromStar(String p11, boolean p12)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select labelName, backgroundColor, startLabel ,count(*) as labelCount from wechat_friend_label_table where  userId=? and startLabel=? group by labelName order by updateTime desc", 2);
        if (p11 != null) {
            v0_1.bindString(1, p11);
        } else {
            v0_1.bindNull(1);
        }
        v0_1.bindLong(2, ((long) p12));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v11_3 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            java.util.ArrayList v4_1 = new java.util.ArrayList(v11_3.getCount());
        } catch (Throwable v12_2) {
            v11_3.close();
            v0_1.release();
            throw v12_2;
        }
        while (v11_3.moveToNext()) {
            String v5_3;
            if (!v11_3.isNull(0)) {
                v5_3 = v11_3.getString(0);
            } else {
                v5_3 = 0;
            }
            String v6_1;
            if (!v11_3.isNull(1)) {
                v6_1 = v11_3.getString(1);
            } else {
                v6_1 = 0;
            }
            Throwable v7_1;
            if (v11_3.getInt(2) == 0) {
                v7_1 = 0;
            } else {
                v7_1 = 1;
            }
            v4_1.add(new com.yunke.repository.db.table.WechatFriendLabelCountModel(v5_3, v11_3.getInt(3), v6_1, v7_1));
        }
        v11_3.close();
        v0_1.release();
        return v4_1;
    }

    public java.util.List wechatFriendLabelQueryLabels(String p6)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT labelName From wechat_friend_label_table where userId=? group by labelName ", 1);
        if (p6 != null) {
            v0_1.bindString(1, p6);
        } else {
            v0_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            java.util.ArrayList v3_1 = new java.util.ArrayList(v6_1.getCount());
        } catch (Throwable v1_2) {
            v6_1.close();
            v0_1.release();
            throw v1_2;
        }
        while (v6_1.moveToNext()) {
            String v4_3;
            if (!v6_1.isNull(0)) {
                v4_3 = v6_1.getString(0);
            } else {
                v4_3 = 0;
            }
            v3_1.add(v4_3);
        }
        v6_1.close();
        v0_1.release();
        return v3_1;
    }

    public boolean wechatFriendLabelQueryStartLabel(String p4, String p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT startLabel from wechat_friend_label_table where userId=? and labelName=?", 2);
        int v2 = 1;
        if (p4 != null) {
            v0_1.bindString(1, p4);
        } else {
            v0_1.bindNull(1);
        }
        if (p5 != 0) {
            v0_1.bindString(2, p5);
        } else {
            v0_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        int v1_1 = 0;
        android.database.Cursor v4_3 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v4_3.moveToFirst()) {
                if (v4_3.getInt(0) == 0) {
                    v2 = 0;
                }
                v1_1 = v2;
            }
        } catch (int v5_3) {
            v4_3.close();
            v0_1.release();
            throw v5_3;
        }
        v4_3.close();
        v0_1.release();
        return v1_1;
    }

    public java.util.List wechatFriendLabelQueryStartLabelCount(String p11)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select labelName, backgroundColor, startLabel ,count(*) as labelCount from wechat_friend_label_table where  userId=? and startLabel==1 group by labelName order by updateTime desc", 1);
        if (p11 != null) {
            v0_1.bindString(1, p11);
        } else {
            v0_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v11_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            java.util.ArrayList v4_1 = new java.util.ArrayList(v11_1.getCount());
        } catch (Throwable v1_1) {
            v11_1.close();
            v0_1.release();
            throw v1_1;
        }
        while (v11_1.moveToNext()) {
            String v5_3;
            if (!v11_1.isNull(0)) {
                v5_3 = v11_1.getString(0);
            } else {
                v5_3 = 0;
            }
            String v6_1;
            if (!v11_1.isNull(1)) {
                v6_1 = v11_1.getString(1);
            } else {
                v6_1 = 0;
            }
            int v7_2;
            if (v11_1.getInt(2) == 0) {
                v7_2 = 0;
            } else {
                v7_2 = 1;
            }
            v4_1.add(new com.yunke.repository.db.table.WechatFriendLabelCountModel(v5_3, v11_1.getInt(3), v6_1, v7_2));
        }
        v11_1.close();
        v0_1.release();
        return v4_1;
    }

    public java.util.List wechatFriendLabelQueryWechatId(String p6)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select userWxId from wechat_friend_label_table where userId=? group by userWxId", 1);
        if (p6 != null) {
            v0_1.bindString(1, p6);
        } else {
            v0_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            java.util.ArrayList v3_1 = new java.util.ArrayList(v6_1.getCount());
        } catch (Throwable v1_2) {
            v6_1.close();
            v0_1.release();
            throw v1_2;
        }
        while (v6_1.moveToNext()) {
            String v4_3;
            if (!v6_1.isNull(0)) {
                v4_3 = v6_1.getString(0);
            } else {
                v4_3 = 0;
            }
            v3_1.add(v4_3);
        }
        v6_1.close();
        v0_1.release();
        return v3_1;
    }

    public java.util.List wechatFriendLabelQueryWechatIdLabel(String p5, String p6)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select labelName from wechat_friend_label_table where userId=? and userWxId=? group by labelName ", 2);
        if (p5 != null) {
            v0_1.bindString(1, p5);
        } else {
            v0_1.bindNull(1);
        }
        if (p6 != null) {
            v0_1.bindString(2, p6);
        } else {
            v0_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5_3 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            java.util.ArrayList v2_1 = new java.util.ArrayList(v5_3.getCount());
        } catch (Throwable v6_2) {
            v5_3.close();
            v0_1.release();
            throw v6_2;
        }
        while (v5_3.moveToNext()) {
            String v3_3;
            if (!v5_3.isNull(0)) {
                v3_3 = v5_3.getString(0);
            } else {
                v3_3 = 0;
            }
            v2_1.add(v3_3);
        }
        v5_3.close();
        v0_1.release();
        return v2_1;
    }

    public int wechatFriendLabelUpdateCancelStartLabel(String p4, java.util.Date p5, String p6, java.util.List p7)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_3 = androidx.room.util.StringUtil.newStringBuilder();
        v0_3.append("UPDATE wechat_friend_label_table set startLabel=0,backgroundColor=");
        v0_3.append("?");
        v0_3.append(",updateTime=");
        v0_3.append("?");
        v0_3.append(" where  userId in (");
        v0_3.append("?");
        v0_3.append(") and labelName in (");
        androidx.room.util.StringUtil.appendPlaceholders(v0_3, p7.size());
        v0_3.append(")");
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__db.compileStatement(v0_3.toString());
        if (p6 != null) {
            v0_2.bindString(1, p6);
        } else {
            v0_2.bindNull(1);
        }
        androidx.room.RoomDatabase v5_1 = this.__dataConverters.dateToTimestamp(p5);
        if (v5_1 != null) {
            v0_2.bindLong(2, v5_1.longValue());
        } else {
            v0_2.bindNull(2);
        }
        if (p4 != null) {
            v0_2.bindString(3, p4);
        } else {
            v0_2.bindNull(3);
        }
        Throwable v4_1 = p7.iterator();
        androidx.room.RoomDatabase v5_3 = 4;
        while (v4_1.hasNext()) {
            String v6_5 = ((String) v4_1.next());
            if (v6_5 != null) {
                v0_2.bindString(v5_3, v6_5);
            } else {
                v0_2.bindNull(v5_3);
            }
            v5_3++;
        }
        this.__db.beginTransaction();
        try {
            Throwable v4_3 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v4_3;
        } catch (Throwable v4_4) {
            this.__db.endTransaction();
            throw v4_4;
        }
    }

    public void wechatFriendLabelUpdateStart(boolean p4, java.util.Date p5, String p6, String p7)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfWechatFriendLabelUpdateStart.acquire();
        v0_2.bindLong(1, ((long) p4));
        Throwable v4_1 = this.__dataConverters.dateToTimestamp(p5);
        if (v4_1 != null) {
            v0_2.bindLong(2, v4_1.longValue());
        } else {
            v0_2.bindNull(2);
        }
        if (p6 != null) {
            v0_2.bindString(3, p6);
        } else {
            v0_2.bindNull(3);
        }
        if (p7 != null) {
            v0_2.bindString(4, p7);
        } else {
            v0_2.bindNull(4);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendLabelUpdateStart.release(v0_2);
            return;
        } catch (Throwable v4_8) {
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendLabelUpdateStart.release(v0_2);
            throw v4_8;
        }
    }

    public void wechatFriendLabelUpdateStartColor(String p4, java.util.Date p5, String p6, String p7)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfWechatFriendLabelUpdateStartColor.acquire();
        if (p4 != null) {
            v0_2.bindString(1, p4);
        } else {
            v0_2.bindNull(1);
        }
        Throwable v4_1 = this.__dataConverters.dateToTimestamp(p5);
        if (v4_1 != null) {
            v0_2.bindLong(2, v4_1.longValue());
        } else {
            v0_2.bindNull(2);
        }
        if (p6 != null) {
            v0_2.bindString(3, p6);
        } else {
            v0_2.bindNull(3);
        }
        if (p7 != null) {
            v0_2.bindString(4, p7);
        } else {
            v0_2.bindNull(4);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendLabelUpdateStartColor.release(v0_2);
            return;
        } catch (Throwable v4_8) {
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendLabelUpdateStartColor.release(v0_2);
            throw v4_8;
        }
    }

    public int wechatFriendLabelUpdateStartLabel(String p4, java.util.Date p5, String p6, java.util.List p7)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_3 = androidx.room.util.StringUtil.newStringBuilder();
        v0_3.append("UPDATE wechat_friend_label_table set startLabel=1,backgroundColor=");
        v0_3.append("?");
        v0_3.append(",updateTime=");
        v0_3.append("?");
        v0_3.append(" where  userId in (");
        v0_3.append("?");
        v0_3.append(") and labelName in (");
        androidx.room.util.StringUtil.appendPlaceholders(v0_3, p7.size());
        v0_3.append(")");
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__db.compileStatement(v0_3.toString());
        if (p6 != null) {
            v0_2.bindString(1, p6);
        } else {
            v0_2.bindNull(1);
        }
        androidx.room.RoomDatabase v5_1 = this.__dataConverters.dateToTimestamp(p5);
        if (v5_1 != null) {
            v0_2.bindLong(2, v5_1.longValue());
        } else {
            v0_2.bindNull(2);
        }
        if (p4 != null) {
            v0_2.bindString(3, p4);
        } else {
            v0_2.bindNull(3);
        }
        Throwable v4_1 = p7.iterator();
        androidx.room.RoomDatabase v5_3 = 4;
        while (v4_1.hasNext()) {
            String v6_5 = ((String) v4_1.next());
            if (v6_5 != null) {
                v0_2.bindString(v5_3, v6_5);
            } else {
                v0_2.bindNull(v5_3);
            }
            v5_3++;
        }
        this.__db.beginTransaction();
        try {
            Throwable v4_3 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v4_3;
        } catch (Throwable v4_4) {
            this.__db.endTransaction();
            throw v4_4;
        }
    }
}
