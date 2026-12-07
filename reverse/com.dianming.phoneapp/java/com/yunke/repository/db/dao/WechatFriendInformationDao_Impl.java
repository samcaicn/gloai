package com.yunke.repository.db.dao;
public final class WechatFriendInformationDao_Impl implements com.yunke.repository.db.dao.WechatFriendInformationDao {
    private final com.yunke.repository.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfWechatFriendInformationModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfWechatFriendInfoDelete;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfWechatFriendInfoUpdateLabel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfWechatFriendInfoUpdateStart;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfWechatFriendInfoUpdateStart_1;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfWechatFriendInformationUpdateAvatarLocalPath;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfWechatFriendInformationUpdateAvatarUrl;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfWechatFriendInformationUpdateCommunicationTime;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfWechatFriendInformationUpdateContactResults;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfWechatFriendInformationUpdateInfo;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfWechatFriendInformationUpdateRemark;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfWechatFriendInformationUpdateSalesProgress;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfWechatFriendInformationUpdateSyncInfo;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfWechatFriendInformationUpdateWeWorkState;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfWechatFriendSysInformationUpdateInfo;

    public WechatFriendInformationDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__dataConverters = new com.yunke.repository.db.DataConverters();
        this.__db = p2;
        this.__insertionAdapterOfWechatFriendInformationModel = new com.yunke.repository.db.dao.WechatFriendInformationDao_Impl$1(this, p2);
        this.__preparedStmtOfWechatFriendInformationUpdateInfo = new com.yunke.repository.db.dao.WechatFriendInformationDao_Impl$2(this, p2);
        this.__preparedStmtOfWechatFriendSysInformationUpdateInfo = new com.yunke.repository.db.dao.WechatFriendInformationDao_Impl$3(this, p2);
        this.__preparedStmtOfWechatFriendInformationUpdateAvatarLocalPath = new com.yunke.repository.db.dao.WechatFriendInformationDao_Impl$4(this, p2);
        this.__preparedStmtOfWechatFriendInformationUpdateSyncInfo = new com.yunke.repository.db.dao.WechatFriendInformationDao_Impl$5(this, p2);
        this.__preparedStmtOfWechatFriendInformationUpdateAvatarUrl = new com.yunke.repository.db.dao.WechatFriendInformationDao_Impl$6(this, p2);
        this.__preparedStmtOfWechatFriendInformationUpdateCommunicationTime = new com.yunke.repository.db.dao.WechatFriendInformationDao_Impl$7(this, p2);
        this.__preparedStmtOfWechatFriendInformationUpdateWeWorkState = new com.yunke.repository.db.dao.WechatFriendInformationDao_Impl$8(this, p2);
        this.__preparedStmtOfWechatFriendInformationUpdateSalesProgress = new com.yunke.repository.db.dao.WechatFriendInformationDao_Impl$9(this, p2);
        this.__preparedStmtOfWechatFriendInformationUpdateContactResults = new com.yunke.repository.db.dao.WechatFriendInformationDao_Impl$10(this, p2);
        this.__preparedStmtOfWechatFriendInformationUpdateRemark = new com.yunke.repository.db.dao.WechatFriendInformationDao_Impl$11(this, p2);
        this.__preparedStmtOfWechatFriendInfoUpdateLabel = new com.yunke.repository.db.dao.WechatFriendInformationDao_Impl$12(this, p2);
        this.__preparedStmtOfWechatFriendInfoUpdateStart = new com.yunke.repository.db.dao.WechatFriendInformationDao_Impl$13(this, p2);
        this.__preparedStmtOfWechatFriendInfoUpdateStart_1 = new com.yunke.repository.db.dao.WechatFriendInformationDao_Impl$14(this, p2);
        this.__preparedStmtOfWechatFriendInfoDelete = new com.yunke.repository.db.dao.WechatFriendInformationDao_Impl$15(this, p2);
        return;
    }

    static bridge synthetic com.yunke.repository.db.DataConverters a(com.yunke.repository.db.dao.WechatFriendInformationDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    static bridge synthetic androidx.room.RoomDatabase b(com.yunke.repository.db.dao.WechatFriendInformationDao_Impl p0)
    {
        return p0.__db;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void wechatFriendInfoDelete()
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfWechatFriendInfoDelete.acquire();
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendInfoDelete.release(v0_2);
            return;
        } catch (Throwable v1_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendInfoDelete.release(v0_2);
            throw v1_2;
        }
    }

    public com.yunke.repository.db.table.WechatFriendInformationModel wechatFriendInfoQueryByFriendWxId(String p35, String p36, String p37)
    {
        com.yunke.repository.db.table.WechatFriendInformationModel v4_22 = androidx.room.RoomSQLiteQuery.acquire("select *  from wechat_friend_information_table where userId=? and userWxId=? and friendWxId=?", 3);
        if (p35 != null) {
            v4_22.bindString(1, p35);
        } else {
            v4_22.bindNull(1);
        }
        if (p36 != null) {
            v4_22.bindString(2, p36);
        } else {
            v4_22.bindNull(2);
        }
        if (p37 != 0) {
            v4_22.bindString(3, p37);
        } else {
            v4_22.bindNull(3);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5_0 = androidx.room.util.DBUtil.query(this.__db, v4_22, 0, 0);
        try {
            int v0_43 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "id");
            com.yunke.repository.db.DataConverters v7_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "userWxId");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendWxId");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendPhone");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendHeaderUrl");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "avatarLocalPath");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "avatarUpdateTime");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "avatarSyncTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendNickName");
            boolean v2_27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendRemark");
            com.yunke.repository.db.table.WechatFriendInformationModel v3_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendPhoneRemark");
            int v6_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendSex");
            androidx.room.RoomSQLiteQuery v16 = v4_22;
            try {
                com.yunke.repository.db.table.WechatFriendInformationModel v3_0;
                int v37_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendArea");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendDesc");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "source");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "channel");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "remark");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "labelNames");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "createTime");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "updateTime");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "syncTime");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "localCommunicationTime");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "companyWechat");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "communicationStatus");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "salesProgressStr");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "contactResultsStr");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "personalWechat");
                int v31 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "top");
                com.yunke.repository.db.table.WechatFriendInformationModel v4_17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "star");
            } catch (int v0_76) {
                v5_0.close();
                v16.release();
                throw v0_76;
            }
            if (!v5_0.moveToFirst()) {
                v3_0 = 0;
            } else {
                int v0_2;
                int v32_1 = v4_17;
                com.yunke.repository.db.table.WechatFriendInformationModel v4_19 = new com.yunke.repository.db.table.WechatFriendInformationModel();
                if (!v5_0.isNull(v0_43)) {
                    v0_2 = v5_0.getString(v0_43);
                } else {
                    v0_2 = 0;
                }
                int v0_4;
                v4_19.setId(v0_2);
                if (!v5_0.isNull(v7_5)) {
                    v0_4 = v5_0.getString(v7_5);
                } else {
                    v0_4 = 0;
                }
                int v0_6;
                v4_19.setUserId(v0_4);
                if (!v5_0.isNull(v8_1)) {
                    v0_6 = v5_0.getString(v8_1);
                } else {
                    v0_6 = 0;
                }
                int v0_8;
                v4_19.setUserWxId(v0_6);
                if (!v5_0.isNull(v9_1)) {
                    v0_8 = v5_0.getString(v9_1);
                } else {
                    v0_8 = 0;
                }
                int v0_10;
                v4_19.setFriendWxId(v0_8);
                if (!v5_0.isNull(v10_1)) {
                    v0_10 = v5_0.getString(v10_1);
                } else {
                    v0_10 = 0;
                }
                int v0_12;
                v4_19.setFriendPhone(v0_10);
                if (!v5_0.isNull(v11_1)) {
                    v0_12 = v5_0.getString(v11_1);
                } else {
                    v0_12 = 0;
                }
                int v0_14;
                v4_19.setFriendHeaderUrl(v0_12);
                if (!v5_0.isNull(v12_1)) {
                    v0_14 = v5_0.getString(v12_1);
                } else {
                    v0_14 = 0;
                }
                int v0_17;
                v4_19.setAvatarLocalPath(v0_14);
                if (!v5_0.isNull(v13_1)) {
                    v0_17 = Long.valueOf(v5_0.getLong(v13_1));
                } else {
                    v0_17 = 0;
                }
                int v0_20;
                v4_19.setAvatarUpdateTime(this.__dataConverters.fromTimestamp(v0_17));
                if (!v5_0.isNull(v14_1)) {
                    v0_20 = Long.valueOf(v5_0.getLong(v14_1));
                } else {
                    v0_20 = 0;
                }
                int v0_24;
                v4_19.setAvatarSyncTime(this.__dataConverters.fromTimestamp(v0_20));
                if (!v5_0.isNull(v15_1)) {
                    v0_24 = v5_0.getString(v15_1);
                } else {
                    v0_24 = 0;
                }
                int v0_26;
                v4_19.setFriendNickName(v0_24);
                if (!v5_0.isNull(v2_27)) {
                    v0_26 = v5_0.getString(v2_27);
                } else {
                    v0_26 = 0;
                }
                int v0_28;
                v4_19.setFriendRemark(v0_26);
                if (!v5_0.isNull(v3_5)) {
                    v0_28 = v5_0.getString(v3_5);
                } else {
                    v0_28 = 0;
                }
                int v0_31;
                v4_19.setFriendPhoneRemark(v0_28);
                if (!v5_0.isNull(v6_2)) {
                    v0_31 = Integer.valueOf(v5_0.getInt(v6_2));
                } else {
                    v0_31 = 0;
                }
                int v0_33;
                v4_19.setFriendSex(v0_31);
                int v0_32 = v37_1;
                if (!v5_0.isNull(v0_32)) {
                    v0_33 = v5_0.getString(v0_32);
                } else {
                    v0_33 = 0;
                }
                int v0_35;
                v4_19.setFriendArea(v0_33);
                int v0_34 = v17;
                if (!v5_0.isNull(v0_34)) {
                    v0_35 = v5_0.getString(v0_34);
                } else {
                    v0_35 = 0;
                }
                int v0_39;
                v4_19.setFriendDesc(v0_35);
                int v0_37 = v18;
                if (!v5_0.isNull(v0_37)) {
                    v0_39 = Integer.valueOf(v5_0.getInt(v0_37));
                } else {
                    v0_39 = 0;
                }
                int v0_42;
                v4_19.setSource(v0_39);
                int v0_40 = v19;
                if (!v5_0.isNull(v0_40)) {
                    v0_42 = Integer.valueOf(v5_0.getInt(v0_40));
                } else {
                    v0_42 = 0;
                }
                int v0_45;
                v4_19.setChannel(v0_42);
                int v0_44 = v20;
                if (!v5_0.isNull(v0_44)) {
                    v0_45 = v5_0.getString(v0_44);
                } else {
                    v0_45 = 0;
                }
                int v0_47;
                v4_19.setRemark(v0_45);
                int v0_46 = v21;
                if (!v5_0.isNull(v0_46)) {
                    v0_47 = v5_0.getString(v0_46);
                } else {
                    v0_47 = 0;
                }
                int v0_49;
                v4_19.setLabelNames(v0_47);
                int v0_48 = v22;
                if (!v5_0.isNull(v0_48)) {
                    v0_49 = Long.valueOf(v5_0.getLong(v0_48));
                } else {
                    v0_49 = 0;
                }
                int v0_52;
                v4_19.setCreateTime(this.__dataConverters.fromTimestamp(v0_49));
                int v0_51 = v23;
                if (!v5_0.isNull(v0_51)) {
                    v0_52 = Long.valueOf(v5_0.getLong(v0_51));
                } else {
                    v0_52 = 0;
                }
                int v0_55;
                v4_19.setUpdateTime(this.__dataConverters.fromTimestamp(v0_52));
                int v0_54 = v24;
                if (!v5_0.isNull(v0_54)) {
                    v0_55 = Long.valueOf(v5_0.getLong(v0_54));
                } else {
                    v0_55 = 0;
                }
                int v0_58;
                v4_19.setSyncTime(this.__dataConverters.fromTimestamp(v0_55));
                int v0_57 = v25;
                if (!v5_0.isNull(v0_57)) {
                    v0_58 = Long.valueOf(v5_0.getLong(v0_57));
                } else {
                    v0_58 = 0;
                }
                int v0_62;
                v4_19.setLocalCommunicationTime(this.__dataConverters.fromTimestamp(v0_58));
                int v0_60 = v26;
                if (!v5_0.isNull(v0_60)) {
                    v0_62 = Integer.valueOf(v5_0.getInt(v0_60));
                } else {
                    v0_62 = 0;
                }
                int v0_65;
                v4_19.setCompanyWechat(v0_62);
                int v0_63 = v27;
                if (!v5_0.isNull(v0_63)) {
                    v0_65 = Integer.valueOf(v5_0.getInt(v0_63));
                } else {
                    v0_65 = 0;
                }
                int v0_67;
                v4_19.setCommunicationStatus(v0_65);
                int v0_66 = v28;
                if (!v5_0.isNull(v0_66)) {
                    v0_67 = v5_0.getString(v0_66);
                } else {
                    v0_67 = 0;
                }
                int v0_69;
                v4_19.setSalesProgressStr(v0_67);
                int v0_68 = v29;
                if (!v5_0.isNull(v0_68)) {
                    v0_69 = v5_0.getString(v0_68);
                } else {
                    v0_69 = 0;
                }
                int v0_71;
                v4_19.setContactResultsStr(v0_69);
                int v0_70 = v30;
                if (!v5_0.isNull(v0_70)) {
                    v0_71 = v5_0.getString(v0_70);
                } else {
                    v0_71 = 0;
                }
                int v6_0;
                v4_19.setPersonalWechat(v0_71);
                if (v5_0.getInt(v31) == 0) {
                    v6_0 = 0;
                } else {
                    v6_0 = 1;
                }
                com.yunke.repository.db.table.WechatFriendInformationModel v3_3;
                v4_19.setTop(v6_0);
                int v0_74 = v32_1;
                if (!v5_0.isNull(v0_74)) {
                    v3_3 = Integer.valueOf(v5_0.getInt(v0_74));
                } else {
                    v3_3 = 0;
                }
                v4_19.setStar(v3_3);
                v3_0 = v4_19;
            }
            v5_0.close();
            v16.release();
            return v3_0;
        } catch (int v0_76) {
            v16 = v4_22;
        }
    }

    public com.yunke.repository.db.table.WechatFriendInformationModel wechatFriendInfoQueryExists(String p31, String p32, String p33, String p34, String p35, String p36, String p37)
    {
        com.yunke.repository.db.table.WechatFriendInformationModel v8_5 = androidx.room.RoomSQLiteQuery.acquire("select * from wechat_friend_information_table Where userId=? and userWxId=? and friendWxId=? and friendPhone=? and labelNames=? and friendNickName=? and friendRemark=?", 7);
        if (p31 != null) {
            v8_5.bindString(1, p31);
        } else {
            v8_5.bindNull(1);
        }
        if (p32 != null) {
            v8_5.bindString(2, p32);
        } else {
            v8_5.bindNull(2);
        }
        if (p33 != 0) {
            v8_5.bindString(3, p33);
        } else {
            v8_5.bindNull(3);
        }
        if (p34 != 0) {
            v8_5.bindString(4, p34);
        } else {
            v8_5.bindNull(4);
        }
        if (p35 != 0) {
            v8_5.bindString(5, p35);
        } else {
            v8_5.bindNull(5);
        }
        if (p36 != 0) {
            v8_5.bindString(6, p36);
        } else {
            v8_5.bindNull(6);
        }
        if (p37 != 0) {
            v8_5.bindString(7, p37);
        } else {
            v8_5.bindNull(7);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v4_1 = androidx.room.util.DBUtil.query(this.__db, v8_5, 0, 0);
        try {
            int v0_80 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "id");
            com.yunke.repository.db.DataConverters v5_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "userId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "userWxId");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "friendWxId");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "friendPhone");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "friendHeaderUrl");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "avatarLocalPath");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "avatarUpdateTime");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "avatarSyncTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "friendNickName");
            boolean v2_27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "friendRemark");
            com.yunke.repository.db.table.WechatFriendInformationModel v3_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "friendPhoneRemark");
            int v10_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "friendSex");
            androidx.room.RoomSQLiteQuery v16 = v8_5;
            try {
                com.yunke.repository.db.table.WechatFriendInformationModel v3_0;
                int v33_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "friendArea");
                int v34_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "friendDesc");
                int v35_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "source");
                int v36_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "channel");
                int v37_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "remark");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "labelNames");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "createTime");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "updateTime");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "syncTime");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "localCommunicationTime");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "companyWechat");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "communicationStatus");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "salesProgressStr");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "contactResultsStr");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "personalWechat");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "top");
                com.yunke.repository.db.table.WechatFriendInformationModel v8_28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_1, "star");
            } catch (int v0_78) {
                v4_1.close();
                v16.release();
                throw v0_78;
            }
            if (!v4_1.moveToFirst()) {
                v3_0 = 0;
            } else {
                int v0_2;
                int v28_1 = v8_28;
                com.yunke.repository.db.table.WechatFriendInformationModel v8_30 = new com.yunke.repository.db.table.WechatFriendInformationModel();
                if (!v4_1.isNull(v0_80)) {
                    v0_2 = v4_1.getString(v0_80);
                } else {
                    v0_2 = 0;
                }
                int v0_4;
                v8_30.setId(v0_2);
                if (!v4_1.isNull(v5_6)) {
                    v0_4 = v4_1.getString(v5_6);
                } else {
                    v0_4 = 0;
                }
                int v0_6;
                v8_30.setUserId(v0_4);
                if (!v4_1.isNull(v6_1)) {
                    v0_6 = v4_1.getString(v6_1);
                } else {
                    v0_6 = 0;
                }
                int v0_8;
                v8_30.setUserWxId(v0_6);
                if (!v4_1.isNull(v7_1)) {
                    v0_8 = v4_1.getString(v7_1);
                } else {
                    v0_8 = 0;
                }
                int v0_10;
                v8_30.setFriendWxId(v0_8);
                if (!v4_1.isNull(v9_1)) {
                    v0_10 = v4_1.getString(v9_1);
                } else {
                    v0_10 = 0;
                }
                int v0_13;
                v8_30.setFriendPhone(v0_10);
                if (!v4_1.isNull(v11_1)) {
                    v0_13 = v4_1.getString(v11_1);
                } else {
                    v0_13 = 0;
                }
                int v0_15;
                v8_30.setFriendHeaderUrl(v0_13);
                if (!v4_1.isNull(v12_1)) {
                    v0_15 = v4_1.getString(v12_1);
                } else {
                    v0_15 = 0;
                }
                int v0_17;
                v8_30.setAvatarLocalPath(v0_15);
                if (!v4_1.isNull(v13_1)) {
                    v0_17 = Long.valueOf(v4_1.getLong(v13_1));
                } else {
                    v0_17 = 0;
                }
                int v0_20;
                v8_30.setAvatarUpdateTime(this.__dataConverters.fromTimestamp(v0_17));
                if (!v4_1.isNull(v14_1)) {
                    v0_20 = Long.valueOf(v4_1.getLong(v14_1));
                } else {
                    v0_20 = 0;
                }
                int v0_23;
                v8_30.setAvatarSyncTime(this.__dataConverters.fromTimestamp(v0_20));
                if (!v4_1.isNull(v15_1)) {
                    v0_23 = v4_1.getString(v15_1);
                } else {
                    v0_23 = 0;
                }
                int v0_26;
                v8_30.setFriendNickName(v0_23);
                if (!v4_1.isNull(v2_27)) {
                    v0_26 = v4_1.getString(v2_27);
                } else {
                    v0_26 = 0;
                }
                int v0_28;
                v8_30.setFriendRemark(v0_26);
                if (!v4_1.isNull(v3_5)) {
                    v0_28 = v4_1.getString(v3_5);
                } else {
                    v0_28 = 0;
                }
                int v0_31;
                v8_30.setFriendPhoneRemark(v0_28);
                if (!v4_1.isNull(v10_3)) {
                    v0_31 = Integer.valueOf(v4_1.getInt(v10_3));
                } else {
                    v0_31 = 0;
                }
                int v0_33;
                v8_30.setFriendSex(v0_31);
                int v0_32 = v33_1;
                if (!v4_1.isNull(v0_32)) {
                    v0_33 = v4_1.getString(v0_32);
                } else {
                    v0_33 = 0;
                }
                int v0_35;
                v8_30.setFriendArea(v0_33);
                int v0_34 = v34_1;
                if (!v4_1.isNull(v0_34)) {
                    v0_35 = v4_1.getString(v0_34);
                } else {
                    v0_35 = 0;
                }
                int v0_39;
                v8_30.setFriendDesc(v0_35);
                int v0_37 = v35_1;
                if (!v4_1.isNull(v0_37)) {
                    v0_39 = Integer.valueOf(v4_1.getInt(v0_37));
                } else {
                    v0_39 = 0;
                }
                int v0_42;
                v8_30.setSource(v0_39);
                int v0_40 = v36_1;
                if (!v4_1.isNull(v0_40)) {
                    v0_42 = Integer.valueOf(v4_1.getInt(v0_40));
                } else {
                    v0_42 = 0;
                }
                int v0_44;
                v8_30.setChannel(v0_42);
                int v0_43 = v37_1;
                if (!v4_1.isNull(v0_43)) {
                    v0_44 = v4_1.getString(v0_43);
                } else {
                    v0_44 = 0;
                }
                int v0_46;
                v8_30.setRemark(v0_44);
                int v0_45 = v17;
                if (!v4_1.isNull(v0_45)) {
                    v0_46 = v4_1.getString(v0_45);
                } else {
                    v0_46 = 0;
                }
                int v0_49;
                v8_30.setLabelNames(v0_46);
                int v0_47 = v18;
                if (!v4_1.isNull(v0_47)) {
                    v0_49 = Long.valueOf(v4_1.getLong(v0_47));
                } else {
                    v0_49 = 0;
                }
                int v0_52;
                v8_30.setCreateTime(this.__dataConverters.fromTimestamp(v0_49));
                int v0_51 = v19;
                if (!v4_1.isNull(v0_51)) {
                    v0_52 = Long.valueOf(v4_1.getLong(v0_51));
                } else {
                    v0_52 = 0;
                }
                int v0_55;
                v8_30.setUpdateTime(this.__dataConverters.fromTimestamp(v0_52));
                int v0_54 = v20;
                if (!v4_1.isNull(v0_54)) {
                    v0_55 = Long.valueOf(v4_1.getLong(v0_54));
                } else {
                    v0_55 = 0;
                }
                int v0_58;
                v8_30.setSyncTime(this.__dataConverters.fromTimestamp(v0_55));
                int v0_57 = v21;
                if (!v4_1.isNull(v0_57)) {
                    v0_58 = Long.valueOf(v4_1.getLong(v0_57));
                } else {
                    v0_58 = 0;
                }
                int v0_62;
                v8_30.setLocalCommunicationTime(this.__dataConverters.fromTimestamp(v0_58));
                int v0_60 = v22;
                if (!v4_1.isNull(v0_60)) {
                    v0_62 = Integer.valueOf(v4_1.getInt(v0_60));
                } else {
                    v0_62 = 0;
                }
                int v0_65;
                v8_30.setCompanyWechat(v0_62);
                int v0_63 = v23;
                if (!v4_1.isNull(v0_63)) {
                    v0_65 = Integer.valueOf(v4_1.getInt(v0_63));
                } else {
                    v0_65 = 0;
                }
                int v0_68;
                v8_30.setCommunicationStatus(v0_65);
                int v0_66 = v24;
                if (!v4_1.isNull(v0_66)) {
                    v0_68 = v4_1.getString(v0_66);
                } else {
                    v0_68 = 0;
                }
                int v0_70;
                v8_30.setSalesProgressStr(v0_68);
                int v0_69 = v25;
                if (!v4_1.isNull(v0_69)) {
                    v0_70 = v4_1.getString(v0_69);
                } else {
                    v0_70 = 0;
                }
                int v0_73;
                v8_30.setContactResultsStr(v0_70);
                int v0_71 = v26;
                if (!v4_1.isNull(v0_71)) {
                    v0_73 = v4_1.getString(v0_71);
                } else {
                    v0_73 = 0;
                }
                int v10_1;
                v8_30.setPersonalWechat(v0_73);
                if (v4_1.getInt(v27) == 0) {
                    v10_1 = 0;
                } else {
                    v10_1 = 1;
                }
                com.yunke.repository.db.table.WechatFriendInformationModel v3_2;
                v8_30.setTop(v10_1);
                int v0_76 = v28_1;
                if (!v4_1.isNull(v0_76)) {
                    v3_2 = Integer.valueOf(v4_1.getInt(v0_76));
                } else {
                    v3_2 = 0;
                }
                v8_30.setStar(v3_2);
                v3_0 = v8_30;
            }
            v4_1.close();
            v16.release();
            return v3_0;
        } catch (int v0_78) {
            v16 = v8_5;
        }
    }

    public void wechatFriendInfoUpdateLabel(String p4, java.util.Date p5, String p6, String p7, String p8)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfWechatFriendInfoUpdateLabel.acquire();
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
        if (p8 != null) {
            v0_2.bindString(5, p8);
        } else {
            v0_2.bindNull(5);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendInfoUpdateLabel.release(v0_2);
            return;
        } catch (Throwable v4_9) {
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendInfoUpdateLabel.release(v0_2);
            throw v4_9;
        }
    }

    public void wechatFriendInfoUpdateStart(int p5, String p6, String p7, String p8)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfWechatFriendInfoUpdateStart_1.acquire();
        v0_2.bindLong(1, ((long) p5));
        if (p6 != null) {
            v0_2.bindString(2, p6);
        } else {
            v0_2.bindNull(2);
        }
        if (p7 != null) {
            v0_2.bindString(3, p7);
        } else {
            v0_2.bindNull(3);
        }
        if (p8 != null) {
            v0_2.bindString(4, p8);
        } else {
            v0_2.bindNull(4);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendInfoUpdateStart_1.release(v0_2);
            return;
        } catch (Throwable v5_7) {
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendInfoUpdateStart_1.release(v0_2);
            throw v5_7;
        }
    }

    public void wechatFriendInfoUpdateStart(int p5, java.util.Date p6, String p7, String p8, String p9)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfWechatFriendInfoUpdateStart.acquire();
        v0_2.bindLong(1, ((long) p5));
        Throwable v5_1 = this.__dataConverters.dateToTimestamp(p6);
        if (v5_1 != null) {
            v0_2.bindLong(2, v5_1.longValue());
        } else {
            v0_2.bindNull(2);
        }
        if (p7 != null) {
            v0_2.bindString(3, p7);
        } else {
            v0_2.bindNull(3);
        }
        if (p8 != null) {
            v0_2.bindString(4, p8);
        } else {
            v0_2.bindNull(4);
        }
        if (p9 != null) {
            v0_2.bindString(5, p9);
        } else {
            v0_2.bindNull(5);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendInfoUpdateStart.release(v0_2);
            return;
        } catch (Throwable v5_9) {
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendInfoUpdateStart.release(v0_2);
            throw v5_9;
        }
    }

    public String wechatFriendInformationCheck(String p4, String p5, String p6)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select friendWxId  from wechat_friend_information_table where userId=? and userWxId=? and userId=? and friendWxId=?", 4);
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
        if (p4 != null) {
            v0_1.bindString(3, p4);
        } else {
            v0_1.bindNull(3);
        }
        if (p6 != null) {
            v0_1.bindString(4, p6);
        } else {
            v0_1.bindNull(4);
        }
        this.__db.assertNotSuspendingTransaction();
        String v6_1 = 0;
        android.database.Cursor v4_3 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v4_3.moveToFirst()) {
                if (!v4_3.isNull(0)) {
                    v6_1 = v4_3.getString(0);
                } else {
                }
            }
        } catch (Throwable v5_3) {
            v4_3.close();
            v0_1.release();
            throw v5_3;
        }
        v4_3.close();
        v0_1.release();
        return v6_1;
    }

    public long wechatFriendInformationInsert(com.yunke.repository.db.table.WechatFriendInformationModel p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            androidx.room.RoomDatabase v0_4 = this.__insertionAdapterOfWechatFriendInformationModel.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v0_4;
        } catch (Throwable v3_1) {
            this.__db.endTransaction();
            throw v3_1;
        }
    }

    public int wechatFriendInformationQueryAddFriends(String p4, String p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select count(*) from wechat_friend_information_table Where userId=? AND  friendWxId=? or friendRemark=? or friendNickName=?", 4);
        if (p5 != null) {
            v0_1.bindString(1, p5);
        } else {
            v0_1.bindNull(1);
        }
        if (p4 != null) {
            v0_1.bindString(2, p4);
        } else {
            v0_1.bindNull(2);
        }
        if (p4 != null) {
            v0_1.bindString(3, p4);
        } else {
            v0_1.bindNull(3);
        }
        if (p4 != null) {
            v0_1.bindString(4, p4);
        } else {
            v0_1.bindNull(4);
        }
        this.__db.assertNotSuspendingTransaction();
        int v1_1 = 0;
        android.database.Cursor v4_3 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v4_3.moveToFirst()) {
                v1_1 = v4_3.getInt(0);
            }
        } catch (Throwable v5_4) {
            v4_3.close();
            v0_1.release();
            throw v5_4;
        }
        v4_3.close();
        v0_1.release();
        return v1_1;
    }

    public com.yunke.repository.db.table.WechatFriendInformationModel wechatFriendInformationQueryAddressBookFriendFromModel(int p33, String p34, String p35, String p36, String p37)
    {
        com.yunke.repository.db.table.WechatFriendInformationModel v5_27 = androidx.room.RoomSQLiteQuery.acquire("SELECT * From wechat_friend_information_table Where userId=? and userWxId=? and channel=? and friendPhoneRemark=? and friendNickName=?", 5);
        if (p35 != 0) {
            v5_27.bindString(1, p35);
        } else {
            v5_27.bindNull(1);
        }
        if (p36 != 0) {
            v5_27.bindString(2, p36);
        } else {
            v5_27.bindNull(2);
        }
        v5_27.bindLong(3, ((long) p33));
        if (p34 != null) {
            v5_27.bindString(4, p34);
        } else {
            v5_27.bindNull(4);
        }
        if (p37 != 0) {
            v5_27.bindString(5, p37);
        } else {
            v5_27.bindNull(5);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v4_0 = androidx.room.util.DBUtil.query(this.__db, v5_27, 0, 0);
        try {
            int v0_62 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "id");
            com.yunke.repository.db.DataConverters v6_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "userId");
            long v8_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "userWxId");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "friendWxId");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "friendPhone");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "friendHeaderUrl");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "avatarLocalPath");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "avatarUpdateTime");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "avatarSyncTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "friendNickName");
            boolean v2_30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "friendRemark");
            com.yunke.repository.db.table.WechatFriendInformationModel v3_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "friendPhoneRemark");
            int v7_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "friendSex");
            androidx.room.RoomSQLiteQuery v16 = v5_27;
            try {
                com.yunke.repository.db.table.WechatFriendInformationModel v3_0;
                int v35_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "friendArea");
                int v36_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "friendDesc");
                int v37_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "source");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "channel");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "remark");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "labelNames");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "createTime");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "updateTime");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "syncTime");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "localCommunicationTime");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "companyWechat");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "communicationStatus");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "salesProgressStr");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "contactResultsStr");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "personalWechat");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "top");
                com.yunke.repository.db.table.WechatFriendInformationModel v5_21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v4_0, "star");
            } catch (int v0_75) {
                v4_0.close();
                v16.release();
                throw v0_75;
            }
            if (!v4_0.moveToFirst()) {
                v3_0 = 0;
            } else {
                int v0_1;
                int v30_1 = v5_21;
                com.yunke.repository.db.table.WechatFriendInformationModel v5_23 = new com.yunke.repository.db.table.WechatFriendInformationModel();
                if (!v4_0.isNull(v0_62)) {
                    v0_1 = v4_0.getString(v0_62);
                } else {
                    v0_1 = 0;
                }
                int v0_3;
                v5_23.setId(v0_1);
                if (!v4_0.isNull(v6_3)) {
                    v0_3 = v4_0.getString(v6_3);
                } else {
                    v0_3 = 0;
                }
                int v0_5;
                v5_23.setUserId(v0_3);
                if (!v4_0.isNull(v8_4)) {
                    v0_5 = v4_0.getString(v8_4);
                } else {
                    v0_5 = 0;
                }
                int v0_7;
                v5_23.setUserWxId(v0_5);
                if (!v4_0.isNull(v9_1)) {
                    v0_7 = v4_0.getString(v9_1);
                } else {
                    v0_7 = 0;
                }
                int v0_9;
                v5_23.setFriendWxId(v0_7);
                if (!v4_0.isNull(v10_1)) {
                    v0_9 = v4_0.getString(v10_1);
                } else {
                    v0_9 = 0;
                }
                int v0_11;
                v5_23.setFriendPhone(v0_9);
                if (!v4_0.isNull(v11_1)) {
                    v0_11 = v4_0.getString(v11_1);
                } else {
                    v0_11 = 0;
                }
                int v0_13;
                v5_23.setFriendHeaderUrl(v0_11);
                if (!v4_0.isNull(v12_1)) {
                    v0_13 = v4_0.getString(v12_1);
                } else {
                    v0_13 = 0;
                }
                int v0_15;
                v5_23.setAvatarLocalPath(v0_13);
                if (!v4_0.isNull(v13_1)) {
                    v0_15 = Long.valueOf(v4_0.getLong(v13_1));
                } else {
                    v0_15 = 0;
                }
                int v0_18;
                v5_23.setAvatarUpdateTime(this.__dataConverters.fromTimestamp(v0_15));
                if (!v4_0.isNull(v14_1)) {
                    v0_18 = Long.valueOf(v4_0.getLong(v14_1));
                } else {
                    v0_18 = 0;
                }
                int v0_21;
                v5_23.setAvatarSyncTime(this.__dataConverters.fromTimestamp(v0_18));
                if (!v4_0.isNull(v15_1)) {
                    v0_21 = v4_0.getString(v15_1);
                } else {
                    v0_21 = 0;
                }
                int v0_23;
                v5_23.setFriendNickName(v0_21);
                if (!v4_0.isNull(v2_30)) {
                    v0_23 = v4_0.getString(v2_30);
                } else {
                    v0_23 = 0;
                }
                int v0_25;
                v5_23.setFriendRemark(v0_23);
                if (!v4_0.isNull(v3_6)) {
                    v0_25 = v4_0.getString(v3_6);
                } else {
                    v0_25 = 0;
                }
                int v0_28;
                v5_23.setFriendPhoneRemark(v0_25);
                if (!v4_0.isNull(v7_2)) {
                    v0_28 = Integer.valueOf(v4_0.getInt(v7_2));
                } else {
                    v0_28 = 0;
                }
                int v0_30;
                v5_23.setFriendSex(v0_28);
                int v0_29 = v35_1;
                if (!v4_0.isNull(v0_29)) {
                    v0_30 = v4_0.getString(v0_29);
                } else {
                    v0_30 = 0;
                }
                int v0_32;
                v5_23.setFriendArea(v0_30);
                int v0_31 = v36_1;
                if (!v4_0.isNull(v0_31)) {
                    v0_32 = v4_0.getString(v0_31);
                } else {
                    v0_32 = 0;
                }
                int v0_35;
                v5_23.setFriendDesc(v0_32);
                int v0_33 = v37_1;
                if (!v4_0.isNull(v0_33)) {
                    v0_35 = Integer.valueOf(v4_0.getInt(v0_33));
                } else {
                    v0_35 = 0;
                }
                int v0_39;
                v5_23.setSource(v0_35);
                int v0_37 = v17;
                if (!v4_0.isNull(v0_37)) {
                    v0_39 = Integer.valueOf(v4_0.getInt(v0_37));
                } else {
                    v0_39 = 0;
                }
                int v0_41;
                v5_23.setChannel(v0_39);
                int v0_40 = v18;
                if (!v4_0.isNull(v0_40)) {
                    v0_41 = v4_0.getString(v0_40);
                } else {
                    v0_41 = 0;
                }
                int v0_44;
                v5_23.setRemark(v0_41);
                int v0_42 = v19;
                if (!v4_0.isNull(v0_42)) {
                    v0_44 = v4_0.getString(v0_42);
                } else {
                    v0_44 = 0;
                }
                int v0_46;
                v5_23.setLabelNames(v0_44);
                int v0_45 = v20;
                if (!v4_0.isNull(v0_45)) {
                    v0_46 = Long.valueOf(v4_0.getLong(v0_45));
                } else {
                    v0_46 = 0;
                }
                int v0_49;
                v5_23.setCreateTime(this.__dataConverters.fromTimestamp(v0_46));
                int v0_48 = v21;
                if (!v4_0.isNull(v0_48)) {
                    v0_49 = Long.valueOf(v4_0.getLong(v0_48));
                } else {
                    v0_49 = 0;
                }
                int v0_52;
                v5_23.setUpdateTime(this.__dataConverters.fromTimestamp(v0_49));
                int v0_51 = v22;
                if (!v4_0.isNull(v0_51)) {
                    v0_52 = Long.valueOf(v4_0.getLong(v0_51));
                } else {
                    v0_52 = 0;
                }
                int v0_56;
                v5_23.setSyncTime(this.__dataConverters.fromTimestamp(v0_52));
                int v0_54 = v23;
                if (!v4_0.isNull(v0_54)) {
                    v0_56 = Long.valueOf(v4_0.getLong(v0_54));
                } else {
                    v0_56 = 0;
                }
                int v0_60;
                v5_23.setLocalCommunicationTime(this.__dataConverters.fromTimestamp(v0_56));
                int v0_58 = v24;
                if (!v4_0.isNull(v0_58)) {
                    v0_60 = Integer.valueOf(v4_0.getInt(v0_58));
                } else {
                    v0_60 = 0;
                }
                int v0_64;
                v5_23.setCompanyWechat(v0_60);
                int v0_61 = v25;
                if (!v4_0.isNull(v0_61)) {
                    v0_64 = Integer.valueOf(v4_0.getInt(v0_61));
                } else {
                    v0_64 = 0;
                }
                int v0_66;
                v5_23.setCommunicationStatus(v0_64);
                int v0_65 = v26;
                if (!v4_0.isNull(v0_65)) {
                    v0_66 = v4_0.getString(v0_65);
                } else {
                    v0_66 = 0;
                }
                int v0_68;
                v5_23.setSalesProgressStr(v0_66);
                int v0_67 = v27;
                if (!v4_0.isNull(v0_67)) {
                    v0_68 = v4_0.getString(v0_67);
                } else {
                    v0_68 = 0;
                }
                int v0_70;
                v5_23.setContactResultsStr(v0_68);
                int v0_69 = v28;
                if (!v4_0.isNull(v0_69)) {
                    v0_70 = v4_0.getString(v0_69);
                } else {
                    v0_70 = 0;
                }
                int v7_0;
                v5_23.setPersonalWechat(v0_70);
                if (v4_0.getInt(v29) == 0) {
                    v7_0 = 0;
                } else {
                    v7_0 = 1;
                }
                com.yunke.repository.db.table.WechatFriendInformationModel v3_4;
                v5_23.setTop(v7_0);
                int v0_73 = v30_1;
                if (!v4_0.isNull(v0_73)) {
                    v3_4 = Integer.valueOf(v4_0.getInt(v0_73));
                } else {
                    v3_4 = 0;
                }
                v5_23.setStar(v3_4);
                v3_0 = v5_23;
            }
            v4_0.close();
            v16.release();
            return v3_0;
        } catch (int v0_75) {
            v16 = v5_27;
        }
    }

    public java.util.List wechatFriendInformationQueryAll(String p40, int p41, int p42)
    {
        java.util.ArrayList v2_20 = androidx.room.RoomSQLiteQuery.acquire("select *  from wechat_friend_information_table where userId=? order by top desc, updateTime desc   limit ? offset ? ", 3);
        if (p40 != null) {
            v2_20.bindString(1, p40);
        } else {
            v2_20.bindNull(1);
        }
        v2_20.bindLong(2, ((long) p42));
        v2_20.bindLong(3, ((long) p41));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_20, 0, 0);
        try {
            int v0_32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v7_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userWxId");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendWxId");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendPhone");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendHeaderUrl");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "avatarLocalPath");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "avatarUpdateTime");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "avatarSyncTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendNickName");
            int v3_13 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendRemark");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendPhoneRemark");
            androidx.room.RoomSQLiteQuery v16 = v2_20;
            try {
                int v42_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendArea");
                int v17_27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendDesc");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "source");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "channel");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "remark");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "labelNames");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "createTime");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "syncTime");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "localCommunicationTime");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "companyWechat");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "communicationStatus");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "salesProgressStr");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "contactResultsStr");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "personalWechat");
                int v31 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "top");
                int v32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "star");
                int v33_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendSex");
                java.util.ArrayList v2_18 = new java.util.ArrayList(v6.getCount());
            } catch (int v0_68) {
                v6.close();
                v16.release();
                throw v0_68;
            }
            while (v6.moveToNext()) {
                int v35;
                int v0_3;
                com.yunke.repository.db.table.WechatFriendInformationModel v5_5 = new com.yunke.repository.db.table.WechatFriendInformationModel();
                if (!v6.isNull(v0_32)) {
                    v35 = v0_32;
                    v0_3 = v6.getString(v0_32);
                } else {
                    v35 = v0_32;
                    v0_3 = 0;
                }
                int v0_5;
                v5_5.setId(v0_3);
                if (!v6.isNull(v7_7)) {
                    v0_5 = v6.getString(v7_7);
                } else {
                    v0_5 = 0;
                }
                int v0_7;
                v5_5.setUserId(v0_5);
                if (!v6.isNull(v8_1)) {
                    v0_7 = v6.getString(v8_1);
                } else {
                    v0_7 = 0;
                }
                int v0_10;
                v5_5.setUserWxId(v0_7);
                if (!v6.isNull(v9_1)) {
                    v0_10 = v6.getString(v9_1);
                } else {
                    v0_10 = 0;
                }
                int v0_12;
                v5_5.setFriendWxId(v0_10);
                if (!v6.isNull(v10_1)) {
                    v0_12 = v6.getString(v10_1);
                } else {
                    v0_12 = 0;
                }
                int v0_14;
                v5_5.setFriendPhone(v0_12);
                if (!v6.isNull(v11_1)) {
                    v0_14 = v6.getString(v11_1);
                } else {
                    v0_14 = 0;
                }
                int v0_17;
                v5_5.setFriendHeaderUrl(v0_14);
                if (!v6.isNull(v12_1)) {
                    v0_17 = v6.getString(v12_1);
                } else {
                    v0_17 = 0;
                }
                int v0_19;
                v5_5.setAvatarLocalPath(v0_17);
                if (!v6.isNull(v13_1)) {
                    v0_19 = Long.valueOf(v6.getLong(v13_1));
                } else {
                    v0_19 = 0;
                }
                int v34_2 = v7_7;
                int v0_22;
                v5_5.setAvatarUpdateTime(this.__dataConverters.fromTimestamp(v0_19));
                if (!v6.isNull(v14_1)) {
                    v0_22 = Long.valueOf(v6.getLong(v14_1));
                } else {
                    v0_22 = 0;
                }
                int v0_25;
                v5_5.setAvatarSyncTime(this.__dataConverters.fromTimestamp(v0_22));
                if (!v6.isNull(v15_1)) {
                    v0_25 = v6.getString(v15_1);
                } else {
                    v0_25 = 0;
                }
                int v0_27;
                v5_5.setFriendNickName(v0_25);
                if (!v6.isNull(v3_13)) {
                    v0_27 = v6.getString(v3_13);
                } else {
                    v0_27 = 0;
                }
                int v0_30;
                v5_5.setFriendRemark(v0_27);
                if (!v6.isNull(v4_1)) {
                    v0_30 = v6.getString(v4_1);
                } else {
                    v0_30 = 0;
                }
                int v7_4;
                v5_5.setFriendPhoneRemark(v0_30);
                int v0_31 = v33_0;
                if (!v6.isNull(v0_31)) {
                    v7_4 = Integer.valueOf(v6.getInt(v0_31));
                } else {
                    v7_4 = 0;
                }
                int v0_33;
                int v36_2;
                v5_5.setFriendSex(v7_4);
                int v7_5 = v42_2;
                if (!v6.isNull(v7_5)) {
                    v36_2 = v0_31;
                    v0_33 = v6.getString(v7_5);
                } else {
                    v36_2 = v0_31;
                    v0_33 = 0;
                }
                int v33_3;
                int v0_35;
                v5_5.setFriendArea(v0_33);
                int v0_34 = v17_27;
                if (!v6.isNull(v0_34)) {
                    v33_3 = v0_34;
                    v0_35 = v6.getString(v0_34);
                } else {
                    v33_3 = v0_34;
                    v0_35 = 0;
                }
                int v0_37;
                v5_5.setFriendDesc(v0_35);
                int v0_36 = v18;
                if (!v6.isNull(v0_36)) {
                    v18 = v0_36;
                    v0_37 = Integer.valueOf(v6.getInt(v0_36));
                } else {
                    v18 = v0_36;
                    v0_37 = 0;
                }
                int v0_39;
                v5_5.setSource(v0_37);
                int v0_38 = v19;
                if (!v6.isNull(v0_38)) {
                    v19 = v0_38;
                    v0_39 = Integer.valueOf(v6.getInt(v0_38));
                } else {
                    v19 = v0_38;
                    v0_39 = 0;
                }
                int v0_41;
                v5_5.setChannel(v0_39);
                int v0_40 = v20;
                if (!v6.isNull(v0_40)) {
                    v20 = v0_40;
                    v0_41 = v6.getString(v0_40);
                } else {
                    v20 = v0_40;
                    v0_41 = 0;
                }
                int v0_43;
                v5_5.setRemark(v0_41);
                int v0_42 = v21;
                if (!v6.isNull(v0_42)) {
                    v21 = v0_42;
                    v0_43 = v6.getString(v0_42);
                } else {
                    v21 = v0_42;
                    v0_43 = 0;
                }
                int v0_45;
                v5_5.setLabelNames(v0_43);
                int v0_44 = v22;
                if (!v6.isNull(v0_44)) {
                    v22 = v0_44;
                    v0_45 = Long.valueOf(v6.getLong(v0_44));
                } else {
                    v22 = v0_44;
                    v0_45 = 0;
                }
                int v42_1 = v3_13;
                int v3_4;
                v5_5.setCreateTime(this.__dataConverters.fromTimestamp(v0_45));
                int v0_47 = v23;
                if (!v6.isNull(v0_47)) {
                    v3_4 = Long.valueOf(v6.getLong(v0_47));
                } else {
                    v3_4 = 0;
                }
                v23 = v0_47;
                int v3_6;
                v5_5.setUpdateTime(this.__dataConverters.fromTimestamp(v3_4));
                int v0_50 = v24;
                if (!v6.isNull(v0_50)) {
                    v3_6 = Long.valueOf(v6.getLong(v0_50));
                } else {
                    v3_6 = 0;
                }
                v24 = v0_50;
                int v3_8;
                v5_5.setSyncTime(this.__dataConverters.fromTimestamp(v3_6));
                int v0_53 = v25;
                if (!v6.isNull(v0_53)) {
                    v3_8 = Long.valueOf(v6.getLong(v0_53));
                } else {
                    v3_8 = 0;
                }
                v25 = v0_53;
                int v3_11;
                v5_5.setLocalCommunicationTime(this.__dataConverters.fromTimestamp(v3_8));
                int v0_56 = v26;
                if (!v6.isNull(v0_56)) {
                    v3_11 = Integer.valueOf(v6.getInt(v0_56));
                } else {
                    v3_11 = 0;
                }
                int v0_57;
                v5_5.setCompanyWechat(v3_11);
                int v3_12 = v27;
                if (!v6.isNull(v3_12)) {
                    v26 = v0_56;
                    v0_57 = Integer.valueOf(v6.getInt(v3_12));
                } else {
                    v26 = v0_56;
                    v0_57 = 0;
                }
                int v0_59;
                v5_5.setCommunicationStatus(v0_57);
                int v0_58 = v28;
                if (!v6.isNull(v0_58)) {
                    v28 = v0_58;
                    v0_59 = v6.getString(v0_58);
                } else {
                    v28 = v0_58;
                    v0_59 = 0;
                }
                int v0_61;
                v5_5.setSalesProgressStr(v0_59);
                int v0_60 = v29;
                if (!v6.isNull(v0_60)) {
                    v29 = v0_60;
                    v0_61 = v6.getString(v0_60);
                } else {
                    v29 = v0_60;
                    v0_61 = 0;
                }
                int v0_63;
                v5_5.setContactResultsStr(v0_61);
                int v0_62 = v30;
                if (!v6.isNull(v0_62)) {
                    v30 = v0_62;
                    v0_63 = v6.getString(v0_62);
                } else {
                    v30 = v0_62;
                    v0_63 = 0;
                }
                int v0_65;
                v5_5.setPersonalWechat(v0_63);
                int v0_64 = v31;
                v31 = v0_64;
                if (v6.getInt(v0_64) == 0) {
                    v0_65 = 0;
                } else {
                    v0_65 = 1;
                }
                int v0_67;
                v5_5.setTop(v0_65);
                int v0_66 = v32;
                if (!v6.isNull(v0_66)) {
                    v32 = v0_66;
                    v0_67 = Integer.valueOf(v6.getInt(v0_66));
                } else {
                    v32 = v0_66;
                    v0_67 = 0;
                }
                v5_5.setStar(v0_67);
                v2_18.add(v5_5);
                v27 = v3_12;
                v17_27 = v33_3;
                v0_32 = v35;
                v33_0 = v36_2;
                v3_13 = v42_1;
                v42_2 = v7_5;
                v7_7 = v34_2;
            }
            v6.close();
            v16.release();
            return v2_18;
        } catch (int v0_68) {
            v16 = v2_20;
        }
    }

    public com.yunke.repository.db.table.WechatFriendInformationModel wechatFriendInformationQueryByFriendWxId(String p35, String p36, String p37)
    {
        com.yunke.repository.db.table.WechatFriendInformationModel v4_22 = androidx.room.RoomSQLiteQuery.acquire("select *  from wechat_friend_information_table where userId=? and userWxId=? and friendWxId=?", 3);
        if (p35 != null) {
            v4_22.bindString(1, p35);
        } else {
            v4_22.bindNull(1);
        }
        if (p36 != null) {
            v4_22.bindString(2, p36);
        } else {
            v4_22.bindNull(2);
        }
        if (p37 != 0) {
            v4_22.bindString(3, p37);
        } else {
            v4_22.bindNull(3);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5_0 = androidx.room.util.DBUtil.query(this.__db, v4_22, 0, 0);
        try {
            int v0_43 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "id");
            com.yunke.repository.db.DataConverters v7_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "userWxId");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendWxId");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendPhone");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendHeaderUrl");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "avatarLocalPath");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "avatarUpdateTime");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "avatarSyncTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendNickName");
            boolean v2_27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendRemark");
            com.yunke.repository.db.table.WechatFriendInformationModel v3_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendPhoneRemark");
            int v6_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendSex");
            androidx.room.RoomSQLiteQuery v16 = v4_22;
            try {
                com.yunke.repository.db.table.WechatFriendInformationModel v3_0;
                int v37_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendArea");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendDesc");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "source");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "channel");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "remark");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "labelNames");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "createTime");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "updateTime");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "syncTime");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "localCommunicationTime");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "companyWechat");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "communicationStatus");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "salesProgressStr");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "contactResultsStr");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "personalWechat");
                int v31 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "top");
                com.yunke.repository.db.table.WechatFriendInformationModel v4_17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "star");
            } catch (int v0_76) {
                v5_0.close();
                v16.release();
                throw v0_76;
            }
            if (!v5_0.moveToFirst()) {
                v3_0 = 0;
            } else {
                int v0_2;
                int v32_1 = v4_17;
                com.yunke.repository.db.table.WechatFriendInformationModel v4_19 = new com.yunke.repository.db.table.WechatFriendInformationModel();
                if (!v5_0.isNull(v0_43)) {
                    v0_2 = v5_0.getString(v0_43);
                } else {
                    v0_2 = 0;
                }
                int v0_4;
                v4_19.setId(v0_2);
                if (!v5_0.isNull(v7_5)) {
                    v0_4 = v5_0.getString(v7_5);
                } else {
                    v0_4 = 0;
                }
                int v0_6;
                v4_19.setUserId(v0_4);
                if (!v5_0.isNull(v8_1)) {
                    v0_6 = v5_0.getString(v8_1);
                } else {
                    v0_6 = 0;
                }
                int v0_8;
                v4_19.setUserWxId(v0_6);
                if (!v5_0.isNull(v9_1)) {
                    v0_8 = v5_0.getString(v9_1);
                } else {
                    v0_8 = 0;
                }
                int v0_10;
                v4_19.setFriendWxId(v0_8);
                if (!v5_0.isNull(v10_1)) {
                    v0_10 = v5_0.getString(v10_1);
                } else {
                    v0_10 = 0;
                }
                int v0_12;
                v4_19.setFriendPhone(v0_10);
                if (!v5_0.isNull(v11_1)) {
                    v0_12 = v5_0.getString(v11_1);
                } else {
                    v0_12 = 0;
                }
                int v0_14;
                v4_19.setFriendHeaderUrl(v0_12);
                if (!v5_0.isNull(v12_1)) {
                    v0_14 = v5_0.getString(v12_1);
                } else {
                    v0_14 = 0;
                }
                int v0_17;
                v4_19.setAvatarLocalPath(v0_14);
                if (!v5_0.isNull(v13_1)) {
                    v0_17 = Long.valueOf(v5_0.getLong(v13_1));
                } else {
                    v0_17 = 0;
                }
                int v0_20;
                v4_19.setAvatarUpdateTime(this.__dataConverters.fromTimestamp(v0_17));
                if (!v5_0.isNull(v14_1)) {
                    v0_20 = Long.valueOf(v5_0.getLong(v14_1));
                } else {
                    v0_20 = 0;
                }
                int v0_24;
                v4_19.setAvatarSyncTime(this.__dataConverters.fromTimestamp(v0_20));
                if (!v5_0.isNull(v15_1)) {
                    v0_24 = v5_0.getString(v15_1);
                } else {
                    v0_24 = 0;
                }
                int v0_26;
                v4_19.setFriendNickName(v0_24);
                if (!v5_0.isNull(v2_27)) {
                    v0_26 = v5_0.getString(v2_27);
                } else {
                    v0_26 = 0;
                }
                int v0_28;
                v4_19.setFriendRemark(v0_26);
                if (!v5_0.isNull(v3_5)) {
                    v0_28 = v5_0.getString(v3_5);
                } else {
                    v0_28 = 0;
                }
                int v0_31;
                v4_19.setFriendPhoneRemark(v0_28);
                if (!v5_0.isNull(v6_2)) {
                    v0_31 = Integer.valueOf(v5_0.getInt(v6_2));
                } else {
                    v0_31 = 0;
                }
                int v0_33;
                v4_19.setFriendSex(v0_31);
                int v0_32 = v37_1;
                if (!v5_0.isNull(v0_32)) {
                    v0_33 = v5_0.getString(v0_32);
                } else {
                    v0_33 = 0;
                }
                int v0_35;
                v4_19.setFriendArea(v0_33);
                int v0_34 = v17;
                if (!v5_0.isNull(v0_34)) {
                    v0_35 = v5_0.getString(v0_34);
                } else {
                    v0_35 = 0;
                }
                int v0_39;
                v4_19.setFriendDesc(v0_35);
                int v0_37 = v18;
                if (!v5_0.isNull(v0_37)) {
                    v0_39 = Integer.valueOf(v5_0.getInt(v0_37));
                } else {
                    v0_39 = 0;
                }
                int v0_42;
                v4_19.setSource(v0_39);
                int v0_40 = v19;
                if (!v5_0.isNull(v0_40)) {
                    v0_42 = Integer.valueOf(v5_0.getInt(v0_40));
                } else {
                    v0_42 = 0;
                }
                int v0_45;
                v4_19.setChannel(v0_42);
                int v0_44 = v20;
                if (!v5_0.isNull(v0_44)) {
                    v0_45 = v5_0.getString(v0_44);
                } else {
                    v0_45 = 0;
                }
                int v0_47;
                v4_19.setRemark(v0_45);
                int v0_46 = v21;
                if (!v5_0.isNull(v0_46)) {
                    v0_47 = v5_0.getString(v0_46);
                } else {
                    v0_47 = 0;
                }
                int v0_49;
                v4_19.setLabelNames(v0_47);
                int v0_48 = v22;
                if (!v5_0.isNull(v0_48)) {
                    v0_49 = Long.valueOf(v5_0.getLong(v0_48));
                } else {
                    v0_49 = 0;
                }
                int v0_52;
                v4_19.setCreateTime(this.__dataConverters.fromTimestamp(v0_49));
                int v0_51 = v23;
                if (!v5_0.isNull(v0_51)) {
                    v0_52 = Long.valueOf(v5_0.getLong(v0_51));
                } else {
                    v0_52 = 0;
                }
                int v0_55;
                v4_19.setUpdateTime(this.__dataConverters.fromTimestamp(v0_52));
                int v0_54 = v24;
                if (!v5_0.isNull(v0_54)) {
                    v0_55 = Long.valueOf(v5_0.getLong(v0_54));
                } else {
                    v0_55 = 0;
                }
                int v0_58;
                v4_19.setSyncTime(this.__dataConverters.fromTimestamp(v0_55));
                int v0_57 = v25;
                if (!v5_0.isNull(v0_57)) {
                    v0_58 = Long.valueOf(v5_0.getLong(v0_57));
                } else {
                    v0_58 = 0;
                }
                int v0_62;
                v4_19.setLocalCommunicationTime(this.__dataConverters.fromTimestamp(v0_58));
                int v0_60 = v26;
                if (!v5_0.isNull(v0_60)) {
                    v0_62 = Integer.valueOf(v5_0.getInt(v0_60));
                } else {
                    v0_62 = 0;
                }
                int v0_65;
                v4_19.setCompanyWechat(v0_62);
                int v0_63 = v27;
                if (!v5_0.isNull(v0_63)) {
                    v0_65 = Integer.valueOf(v5_0.getInt(v0_63));
                } else {
                    v0_65 = 0;
                }
                int v0_67;
                v4_19.setCommunicationStatus(v0_65);
                int v0_66 = v28;
                if (!v5_0.isNull(v0_66)) {
                    v0_67 = v5_0.getString(v0_66);
                } else {
                    v0_67 = 0;
                }
                int v0_69;
                v4_19.setSalesProgressStr(v0_67);
                int v0_68 = v29;
                if (!v5_0.isNull(v0_68)) {
                    v0_69 = v5_0.getString(v0_68);
                } else {
                    v0_69 = 0;
                }
                int v0_71;
                v4_19.setContactResultsStr(v0_69);
                int v0_70 = v30;
                if (!v5_0.isNull(v0_70)) {
                    v0_71 = v5_0.getString(v0_70);
                } else {
                    v0_71 = 0;
                }
                int v6_0;
                v4_19.setPersonalWechat(v0_71);
                if (v5_0.getInt(v31) == 0) {
                    v6_0 = 0;
                } else {
                    v6_0 = 1;
                }
                com.yunke.repository.db.table.WechatFriendInformationModel v3_3;
                v4_19.setTop(v6_0);
                int v0_74 = v32_1;
                if (!v5_0.isNull(v0_74)) {
                    v3_3 = Integer.valueOf(v5_0.getInt(v0_74));
                } else {
                    v3_3 = 0;
                }
                v4_19.setStar(v3_3);
                v3_0 = v4_19;
            }
            v5_0.close();
            v16.release();
            return v3_0;
        } catch (int v0_76) {
            v16 = v4_22;
        }
    }

    public java.util.List wechatFriendInformationQueryByFrinedWx(String p39, java.util.List p40, int p41, int p42)
    {
        java.util.ArrayList v2_34 = androidx.room.util.StringUtil.newStringBuilder();
        v2_34.append("select * from wechat_friend_information_table  where userId=");
        v2_34.append("?");
        v2_34.append(" and friendWxId in(");
        int v4_0 = p40.size();
        androidx.room.util.StringUtil.appendPlaceholders(v2_34, v4_0);
        v2_34.append(") order by top desc, updateTime desc  limit ");
        v2_34.append("?");
        v2_34.append(" offset ");
        v2_34.append("?");
        v2_34.append(" ");
        int v3_1 = (v4_0 + 3);
        java.util.ArrayList v2_33 = androidx.room.RoomSQLiteQuery.acquire(v2_34.toString(), v3_1);
        if (p39 != null) {
            v2_33.bindString(1, p39);
        } else {
            v2_33.bindNull(1);
        }
        int v0_31 = p40.iterator();
        int v7_6 = 2;
        while (v0_31.hasNext()) {
            int v8_2 = ((String) v0_31.next());
            if (v8_2 != 0) {
                v2_33.bindString(v7_6, v8_2);
            } else {
                v2_33.bindNull(v7_6);
            }
            v7_6++;
        }
        v2_33.bindLong((v4_0 + 2), ((long) p41));
        v2_33.bindLong(v3_1, ((long) p42));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6_3 = androidx.room.util.DBUtil.query(this.__db, v2_33, 0, 0);
        try {
            int v0_68 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "id");
            int v7_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "userId");
            int v8_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "userWxId");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendWxId");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendPhone");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendHeaderUrl");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "avatarLocalPath");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "avatarUpdateTime");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "avatarSyncTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendNickName");
            int v3_15 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendRemark");
            int v4_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendPhoneRemark");
            androidx.room.RoomSQLiteQuery v16 = v2_33;
            try {
                int v41_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendArea");
                int v42_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendDesc");
                int v17_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "source");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "channel");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "remark");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "labelNames");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "createTime");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "updateTime");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "syncTime");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "localCommunicationTime");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "companyWechat");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "communicationStatus");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "salesProgressStr");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "contactResultsStr");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "personalWechat");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "top");
                int v31 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "star");
                int v32_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendSex");
                java.util.ArrayList v2_31 = new java.util.ArrayList(v6_3.getCount());
            } catch (int v0_67) {
                v6_3.close();
                v16.release();
                throw v0_67;
            }
            while (v6_3.moveToNext()) {
                int v0_1;
                int v34;
                com.yunke.repository.db.table.WechatFriendInformationModel v5_5 = new com.yunke.repository.db.table.WechatFriendInformationModel();
                if (!v6_3.isNull(v0_68)) {
                    v34 = v0_68;
                    v0_1 = v6_3.getString(v0_68);
                } else {
                    v34 = v0_68;
                    v0_1 = 0;
                }
                int v0_3;
                v5_5.setId(v0_1);
                if (!v6_3.isNull(v7_7)) {
                    v0_3 = v6_3.getString(v7_7);
                } else {
                    v0_3 = 0;
                }
                int v0_5;
                v5_5.setUserId(v0_3);
                if (!v6_3.isNull(v8_4)) {
                    v0_5 = v6_3.getString(v8_4);
                } else {
                    v0_5 = 0;
                }
                int v0_7;
                v5_5.setUserWxId(v0_5);
                if (!v6_3.isNull(v9_1)) {
                    v0_7 = v6_3.getString(v9_1);
                } else {
                    v0_7 = 0;
                }
                int v0_9;
                v5_5.setFriendWxId(v0_7);
                if (!v6_3.isNull(v10_1)) {
                    v0_9 = v6_3.getString(v10_1);
                } else {
                    v0_9 = 0;
                }
                int v0_11;
                v5_5.setFriendPhone(v0_9);
                if (!v6_3.isNull(v11_1)) {
                    v0_11 = v6_3.getString(v11_1);
                } else {
                    v0_11 = 0;
                }
                int v0_13;
                v5_5.setFriendHeaderUrl(v0_11);
                if (!v6_3.isNull(v12_1)) {
                    v0_13 = v6_3.getString(v12_1);
                } else {
                    v0_13 = 0;
                }
                int v0_15;
                v5_5.setAvatarLocalPath(v0_13);
                if (!v6_3.isNull(v13_1)) {
                    v0_15 = Long.valueOf(v6_3.getLong(v13_1));
                } else {
                    v0_15 = 0;
                }
                int v33_2 = v7_7;
                int v0_18;
                v5_5.setAvatarUpdateTime(this.__dataConverters.fromTimestamp(v0_15));
                if (!v6_3.isNull(v14_1)) {
                    v0_18 = Long.valueOf(v6_3.getLong(v14_1));
                } else {
                    v0_18 = 0;
                }
                int v0_21;
                v5_5.setAvatarSyncTime(this.__dataConverters.fromTimestamp(v0_18));
                if (!v6_3.isNull(v15_1)) {
                    v0_21 = v6_3.getString(v15_1);
                } else {
                    v0_21 = 0;
                }
                int v0_23;
                v5_5.setFriendNickName(v0_21);
                if (!v6_3.isNull(v3_15)) {
                    v0_23 = v6_3.getString(v3_15);
                } else {
                    v0_23 = 0;
                }
                int v0_25;
                v5_5.setFriendRemark(v0_23);
                if (!v6_3.isNull(v4_5)) {
                    v0_25 = v6_3.getString(v4_5);
                } else {
                    v0_25 = 0;
                }
                int v7_4;
                v5_5.setFriendPhoneRemark(v0_25);
                int v0_26 = v32_0;
                if (!v6_3.isNull(v0_26)) {
                    v7_4 = Integer.valueOf(v6_3.getInt(v0_26));
                } else {
                    v7_4 = 0;
                }
                int v35_2;
                int v0_27;
                v5_5.setFriendSex(v7_4);
                int v7_5 = v41_2;
                if (!v6_3.isNull(v7_5)) {
                    v35_2 = v0_26;
                    v0_27 = v6_3.getString(v7_5);
                } else {
                    v35_2 = v0_26;
                    v0_27 = 0;
                }
                int v0_29;
                v5_5.setFriendArea(v0_27);
                int v0_28 = v42_1;
                if (!v6_3.isNull(v0_28)) {
                    v42_1 = v0_28;
                    v0_29 = v6_3.getString(v0_28);
                } else {
                    v42_1 = v0_28;
                    v0_29 = 0;
                }
                int v0_32;
                int v32_5;
                v5_5.setFriendDesc(v0_29);
                int v0_30 = v17_0;
                if (!v6_3.isNull(v0_30)) {
                    v32_5 = v0_30;
                    v0_32 = Integer.valueOf(v6_3.getInt(v0_30));
                } else {
                    v32_5 = v0_30;
                    v0_32 = 0;
                }
                int v0_34;
                v5_5.setSource(v0_32);
                int v0_33 = v18;
                if (!v6_3.isNull(v0_33)) {
                    v18 = v0_33;
                    v0_34 = Integer.valueOf(v6_3.getInt(v0_33));
                } else {
                    v18 = v0_33;
                    v0_34 = 0;
                }
                int v0_36;
                v5_5.setChannel(v0_34);
                int v0_35 = v19;
                if (!v6_3.isNull(v0_35)) {
                    v19 = v0_35;
                    v0_36 = v6_3.getString(v0_35);
                } else {
                    v19 = v0_35;
                    v0_36 = 0;
                }
                int v0_38;
                v5_5.setRemark(v0_36);
                int v0_37 = v20;
                if (!v6_3.isNull(v0_37)) {
                    v20 = v0_37;
                    v0_38 = v6_3.getString(v0_37);
                } else {
                    v20 = v0_37;
                    v0_38 = 0;
                }
                int v0_40;
                v5_5.setLabelNames(v0_38);
                int v0_39 = v21;
                if (!v6_3.isNull(v0_39)) {
                    v21 = v0_39;
                    v0_40 = Long.valueOf(v6_3.getLong(v0_39));
                } else {
                    v21 = v0_39;
                    v0_40 = 0;
                }
                int v41_1 = v3_15;
                int v3_4;
                v5_5.setCreateTime(this.__dataConverters.fromTimestamp(v0_40));
                int v0_42 = v22;
                if (!v6_3.isNull(v0_42)) {
                    v3_4 = Long.valueOf(v6_3.getLong(v0_42));
                } else {
                    v3_4 = 0;
                }
                v22 = v0_42;
                int v3_6;
                v5_5.setUpdateTime(this.__dataConverters.fromTimestamp(v3_4));
                int v0_46 = v23;
                if (!v6_3.isNull(v0_46)) {
                    v3_6 = Long.valueOf(v6_3.getLong(v0_46));
                } else {
                    v3_6 = 0;
                }
                v23 = v0_46;
                int v3_9;
                v5_5.setSyncTime(this.__dataConverters.fromTimestamp(v3_6));
                int v0_49 = v24;
                if (!v6_3.isNull(v0_49)) {
                    v3_9 = Long.valueOf(v6_3.getLong(v0_49));
                } else {
                    v3_9 = 0;
                }
                v24 = v0_49;
                int v3_12;
                v5_5.setLocalCommunicationTime(this.__dataConverters.fromTimestamp(v3_9));
                int v0_53 = v25;
                if (!v6_3.isNull(v0_53)) {
                    v3_12 = Integer.valueOf(v6_3.getInt(v0_53));
                } else {
                    v3_12 = 0;
                }
                int v0_54;
                v5_5.setCompanyWechat(v3_12);
                int v3_13 = v26;
                if (!v6_3.isNull(v3_13)) {
                    v25 = v0_53;
                    v0_54 = Integer.valueOf(v6_3.getInt(v3_13));
                } else {
                    v25 = v0_53;
                    v0_54 = 0;
                }
                int v0_57;
                v5_5.setCommunicationStatus(v0_54);
                int v0_55 = v27;
                if (!v6_3.isNull(v0_55)) {
                    v27 = v0_55;
                    v0_57 = v6_3.getString(v0_55);
                } else {
                    v27 = v0_55;
                    v0_57 = 0;
                }
                int v0_59;
                v5_5.setSalesProgressStr(v0_57);
                int v0_58 = v28;
                if (!v6_3.isNull(v0_58)) {
                    v28 = v0_58;
                    v0_59 = v6_3.getString(v0_58);
                } else {
                    v28 = v0_58;
                    v0_59 = 0;
                }
                int v0_62;
                v5_5.setContactResultsStr(v0_59);
                int v0_60 = v29;
                if (!v6_3.isNull(v0_60)) {
                    v29 = v0_60;
                    v0_62 = v6_3.getString(v0_60);
                } else {
                    v29 = v0_60;
                    v0_62 = 0;
                }
                int v0_64;
                v5_5.setPersonalWechat(v0_62);
                int v0_63 = v30;
                v30 = v0_63;
                if (v6_3.getInt(v0_63) == 0) {
                    v0_64 = 0;
                } else {
                    v0_64 = 1;
                }
                int v0_66;
                v5_5.setTop(v0_64);
                int v0_65 = v31;
                if (!v6_3.isNull(v0_65)) {
                    v31 = v0_65;
                    v0_66 = Integer.valueOf(v6_3.getInt(v0_65));
                } else {
                    v31 = v0_65;
                    v0_66 = 0;
                }
                v5_5.setStar(v0_66);
                v2_31.add(v5_5);
                v26 = v3_13;
                v17_0 = v32_5;
                v0_68 = v34;
                v32_0 = v35_2;
                v3_15 = v41_1;
                v41_2 = v7_5;
                v7_7 = v33_2;
            }
            v6_3.close();
            v16.release();
            return v2_31;
        } catch (int v0_67) {
            v16 = v2_33;
        }
    }

    public java.util.List wechatFriendInformationQueryByFrinedWxIds(String p39, java.util.List p40, int p41, int p42)
    {
        java.util.ArrayList v2_34 = androidx.room.util.StringUtil.newStringBuilder();
        v2_34.append("select * from wechat_friend_information_table  where userId=");
        v2_34.append("?");
        v2_34.append(" and friendWxId in(");
        int v4_0 = p40.size();
        androidx.room.util.StringUtil.appendPlaceholders(v2_34, v4_0);
        v2_34.append(") order by top desc, updateTime desc  limit ");
        v2_34.append("?");
        v2_34.append(" offset ");
        v2_34.append("?");
        v2_34.append(" ");
        int v3_1 = (v4_0 + 3);
        java.util.ArrayList v2_33 = androidx.room.RoomSQLiteQuery.acquire(v2_34.toString(), v3_1);
        if (p39 != null) {
            v2_33.bindString(1, p39);
        } else {
            v2_33.bindNull(1);
        }
        int v0_31 = p40.iterator();
        int v7_6 = 2;
        while (v0_31.hasNext()) {
            int v8_2 = ((String) v0_31.next());
            if (v8_2 != 0) {
                v2_33.bindString(v7_6, v8_2);
            } else {
                v2_33.bindNull(v7_6);
            }
            v7_6++;
        }
        v2_33.bindLong((v4_0 + 2), ((long) p41));
        v2_33.bindLong(v3_1, ((long) p42));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6_3 = androidx.room.util.DBUtil.query(this.__db, v2_33, 0, 0);
        try {
            int v0_68 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "id");
            int v7_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "userId");
            int v8_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "userWxId");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendWxId");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendPhone");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendHeaderUrl");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "avatarLocalPath");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "avatarUpdateTime");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "avatarSyncTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendNickName");
            int v3_15 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendRemark");
            int v4_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendPhoneRemark");
            androidx.room.RoomSQLiteQuery v16 = v2_33;
            try {
                int v41_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendArea");
                int v42_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendDesc");
                int v17_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "source");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "channel");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "remark");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "labelNames");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "createTime");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "updateTime");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "syncTime");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "localCommunicationTime");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "companyWechat");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "communicationStatus");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "salesProgressStr");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "contactResultsStr");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "personalWechat");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "top");
                int v31 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "star");
                int v32_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendSex");
                java.util.ArrayList v2_31 = new java.util.ArrayList(v6_3.getCount());
            } catch (int v0_67) {
                v6_3.close();
                v16.release();
                throw v0_67;
            }
            while (v6_3.moveToNext()) {
                int v34;
                int v0_1;
                com.yunke.repository.db.table.WechatFriendInformationModel v5_5 = new com.yunke.repository.db.table.WechatFriendInformationModel();
                if (!v6_3.isNull(v0_68)) {
                    v34 = v0_68;
                    v0_1 = v6_3.getString(v0_68);
                } else {
                    v34 = v0_68;
                    v0_1 = 0;
                }
                int v0_3;
                v5_5.setId(v0_1);
                if (!v6_3.isNull(v7_7)) {
                    v0_3 = v6_3.getString(v7_7);
                } else {
                    v0_3 = 0;
                }
                int v0_5;
                v5_5.setUserId(v0_3);
                if (!v6_3.isNull(v8_4)) {
                    v0_5 = v6_3.getString(v8_4);
                } else {
                    v0_5 = 0;
                }
                int v0_7;
                v5_5.setUserWxId(v0_5);
                if (!v6_3.isNull(v9_1)) {
                    v0_7 = v6_3.getString(v9_1);
                } else {
                    v0_7 = 0;
                }
                int v0_9;
                v5_5.setFriendWxId(v0_7);
                if (!v6_3.isNull(v10_1)) {
                    v0_9 = v6_3.getString(v10_1);
                } else {
                    v0_9 = 0;
                }
                int v0_11;
                v5_5.setFriendPhone(v0_9);
                if (!v6_3.isNull(v11_1)) {
                    v0_11 = v6_3.getString(v11_1);
                } else {
                    v0_11 = 0;
                }
                int v0_13;
                v5_5.setFriendHeaderUrl(v0_11);
                if (!v6_3.isNull(v12_1)) {
                    v0_13 = v6_3.getString(v12_1);
                } else {
                    v0_13 = 0;
                }
                int v0_15;
                v5_5.setAvatarLocalPath(v0_13);
                if (!v6_3.isNull(v13_1)) {
                    v0_15 = Long.valueOf(v6_3.getLong(v13_1));
                } else {
                    v0_15 = 0;
                }
                int v33_2 = v7_7;
                int v0_18;
                v5_5.setAvatarUpdateTime(this.__dataConverters.fromTimestamp(v0_15));
                if (!v6_3.isNull(v14_1)) {
                    v0_18 = Long.valueOf(v6_3.getLong(v14_1));
                } else {
                    v0_18 = 0;
                }
                int v0_21;
                v5_5.setAvatarSyncTime(this.__dataConverters.fromTimestamp(v0_18));
                if (!v6_3.isNull(v15_1)) {
                    v0_21 = v6_3.getString(v15_1);
                } else {
                    v0_21 = 0;
                }
                int v0_23;
                v5_5.setFriendNickName(v0_21);
                if (!v6_3.isNull(v3_15)) {
                    v0_23 = v6_3.getString(v3_15);
                } else {
                    v0_23 = 0;
                }
                int v0_25;
                v5_5.setFriendRemark(v0_23);
                if (!v6_3.isNull(v4_5)) {
                    v0_25 = v6_3.getString(v4_5);
                } else {
                    v0_25 = 0;
                }
                int v7_4;
                v5_5.setFriendPhoneRemark(v0_25);
                int v0_26 = v32_0;
                if (!v6_3.isNull(v0_26)) {
                    v7_4 = Integer.valueOf(v6_3.getInt(v0_26));
                } else {
                    v7_4 = 0;
                }
                int v35_2;
                int v0_27;
                v5_5.setFriendSex(v7_4);
                int v7_5 = v41_2;
                if (!v6_3.isNull(v7_5)) {
                    v35_2 = v0_26;
                    v0_27 = v6_3.getString(v7_5);
                } else {
                    v35_2 = v0_26;
                    v0_27 = 0;
                }
                int v0_29;
                v5_5.setFriendArea(v0_27);
                int v0_28 = v42_1;
                if (!v6_3.isNull(v0_28)) {
                    v42_1 = v0_28;
                    v0_29 = v6_3.getString(v0_28);
                } else {
                    v42_1 = v0_28;
                    v0_29 = 0;
                }
                int v32_5;
                int v0_32;
                v5_5.setFriendDesc(v0_29);
                int v0_30 = v17_0;
                if (!v6_3.isNull(v0_30)) {
                    v32_5 = v0_30;
                    v0_32 = Integer.valueOf(v6_3.getInt(v0_30));
                } else {
                    v32_5 = v0_30;
                    v0_32 = 0;
                }
                int v0_34;
                v5_5.setSource(v0_32);
                int v0_33 = v18;
                if (!v6_3.isNull(v0_33)) {
                    v18 = v0_33;
                    v0_34 = Integer.valueOf(v6_3.getInt(v0_33));
                } else {
                    v18 = v0_33;
                    v0_34 = 0;
                }
                int v0_36;
                v5_5.setChannel(v0_34);
                int v0_35 = v19;
                if (!v6_3.isNull(v0_35)) {
                    v19 = v0_35;
                    v0_36 = v6_3.getString(v0_35);
                } else {
                    v19 = v0_35;
                    v0_36 = 0;
                }
                int v0_38;
                v5_5.setRemark(v0_36);
                int v0_37 = v20;
                if (!v6_3.isNull(v0_37)) {
                    v20 = v0_37;
                    v0_38 = v6_3.getString(v0_37);
                } else {
                    v20 = v0_37;
                    v0_38 = 0;
                }
                int v0_40;
                v5_5.setLabelNames(v0_38);
                int v0_39 = v21;
                if (!v6_3.isNull(v0_39)) {
                    v21 = v0_39;
                    v0_40 = Long.valueOf(v6_3.getLong(v0_39));
                } else {
                    v21 = v0_39;
                    v0_40 = 0;
                }
                int v41_1 = v3_15;
                int v3_4;
                v5_5.setCreateTime(this.__dataConverters.fromTimestamp(v0_40));
                int v0_42 = v22;
                if (!v6_3.isNull(v0_42)) {
                    v3_4 = Long.valueOf(v6_3.getLong(v0_42));
                } else {
                    v3_4 = 0;
                }
                v22 = v0_42;
                int v3_6;
                v5_5.setUpdateTime(this.__dataConverters.fromTimestamp(v3_4));
                int v0_46 = v23;
                if (!v6_3.isNull(v0_46)) {
                    v3_6 = Long.valueOf(v6_3.getLong(v0_46));
                } else {
                    v3_6 = 0;
                }
                v23 = v0_46;
                int v3_9;
                v5_5.setSyncTime(this.__dataConverters.fromTimestamp(v3_6));
                int v0_49 = v24;
                if (!v6_3.isNull(v0_49)) {
                    v3_9 = Long.valueOf(v6_3.getLong(v0_49));
                } else {
                    v3_9 = 0;
                }
                v24 = v0_49;
                int v3_12;
                v5_5.setLocalCommunicationTime(this.__dataConverters.fromTimestamp(v3_9));
                int v0_53 = v25;
                if (!v6_3.isNull(v0_53)) {
                    v3_12 = Integer.valueOf(v6_3.getInt(v0_53));
                } else {
                    v3_12 = 0;
                }
                int v0_54;
                v5_5.setCompanyWechat(v3_12);
                int v3_13 = v26;
                if (!v6_3.isNull(v3_13)) {
                    v25 = v0_53;
                    v0_54 = Integer.valueOf(v6_3.getInt(v3_13));
                } else {
                    v25 = v0_53;
                    v0_54 = 0;
                }
                int v0_57;
                v5_5.setCommunicationStatus(v0_54);
                int v0_55 = v27;
                if (!v6_3.isNull(v0_55)) {
                    v27 = v0_55;
                    v0_57 = v6_3.getString(v0_55);
                } else {
                    v27 = v0_55;
                    v0_57 = 0;
                }
                int v0_59;
                v5_5.setSalesProgressStr(v0_57);
                int v0_58 = v28;
                if (!v6_3.isNull(v0_58)) {
                    v28 = v0_58;
                    v0_59 = v6_3.getString(v0_58);
                } else {
                    v28 = v0_58;
                    v0_59 = 0;
                }
                int v0_62;
                v5_5.setContactResultsStr(v0_59);
                int v0_60 = v29;
                if (!v6_3.isNull(v0_60)) {
                    v29 = v0_60;
                    v0_62 = v6_3.getString(v0_60);
                } else {
                    v29 = v0_60;
                    v0_62 = 0;
                }
                int v0_64;
                v5_5.setPersonalWechat(v0_62);
                int v0_63 = v30;
                v30 = v0_63;
                if (v6_3.getInt(v0_63) == 0) {
                    v0_64 = 0;
                } else {
                    v0_64 = 1;
                }
                int v0_66;
                v5_5.setTop(v0_64);
                int v0_65 = v31;
                if (!v6_3.isNull(v0_65)) {
                    v31 = v0_65;
                    v0_66 = Integer.valueOf(v6_3.getInt(v0_65));
                } else {
                    v31 = v0_65;
                    v0_66 = 0;
                }
                v5_5.setStar(v0_66);
                v2_31.add(v5_5);
                v26 = v3_13;
                v17_0 = v32_5;
                v0_68 = v34;
                v32_0 = v35_2;
                v3_15 = v41_1;
                v41_2 = v7_5;
                v7_7 = v33_2;
            }
            v6_3.close();
            v16.release();
            return v2_31;
        } catch (int v0_67) {
            v16 = v2_33;
        }
    }

    public androidx.lifecycle.LiveData wechatFriendInformationQueryCount(String p4, String p5)
    {
        int v0_2 = androidx.room.RoomSQLiteQuery.acquire("select userWxId from wechat_friend_information_table where userId=? and friendWxId=?", 2);
        if (p4 != null) {
            v0_2.bindString(1, p4);
        } else {
            v0_2.bindNull(1);
        }
        if (p5 != null) {
            v0_2.bindString(2, p5);
        } else {
            v0_2.bindNull(2);
        }
        return this.__db.getInvalidationTracker().createLiveData(new String[] {"wechat_friend_information_table"}), 0, new com.yunke.repository.db.dao.WechatFriendInformationDao_Impl$17(this, v0_2));
    }

    public java.util.List wechatFriendInformationQueryFriendHeadImage(String p6)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select ii.friendHeaderUrl from wechat_friend_label_table it  left join wechat_friend_information_table ii on it.userid=ii.userid and it.userWxId=ii.userWxId and it.friendWxId=ii.friendWxId where labelName=? order by ii.updateTime desc limit 4", 1);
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

    public androidx.lifecycle.LiveData wechatFriendInformationQueryFriendsCount(String p4)
    {
        int v0_2 = androidx.room.RoomSQLiteQuery.acquire("select count(*) from wechat_friend_information_table where userId=?", 1);
        if (p4 != null) {
            v0_2.bindString(1, p4);
        } else {
            v0_2.bindNull(1);
        }
        return this.__db.getInvalidationTracker().createLiveData(new String[] {"wechat_friend_information_table"}), 0, new com.yunke.repository.db.dao.WechatFriendInformationDao_Impl$16(this, v0_2));
    }

    public int wechatFriendInformationQueryNewFriendCount()
    {
        int v1_0 = 0;
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select count(*) from wechat_friend_information_table Where channel=1", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v2_2.moveToFirst()) {
                v1_0 = v2_2.getInt(0);
            }
        } catch (int v1_1) {
            v2_2.close();
            v0_1.release();
            throw v1_1;
        }
        v2_2.close();
        v0_1.release();
        return v1_0;
    }

    public java.util.List wechatFriendInformationQueryNotLabel(String p40)
    {
        java.util.ArrayList v2_16 = androidx.room.RoomSQLiteQuery.acquire("select * from wechat_friend_information_table  where userId=? AND labelNames is null ", 1);
        if (p40 != null) {
            v2_16.bindString(1, p40);
        } else {
            v2_16.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_16, 0, 0);
        try {
            int v0_13 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v7_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userWxId");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendWxId");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendPhone");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendHeaderUrl");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "avatarLocalPath");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "avatarUpdateTime");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "avatarSyncTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendNickName");
            int v3_13 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendRemark");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendPhoneRemark");
            androidx.room.RoomSQLiteQuery v16 = v2_16;
            try {
                int v17_17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendArea");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendDesc");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "source");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "channel");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "remark");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "labelNames");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "createTime");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "syncTime");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "localCommunicationTime");
                int v27_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "companyWechat");
                int v28_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "communicationStatus");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "salesProgressStr");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "contactResultsStr");
                int v31 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "personalWechat");
                int v32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "top");
                int v33 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "star");
                int v34 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendSex");
                java.util.ArrayList v2_14 = new java.util.ArrayList(v6.getCount());
            } catch (int v0_65) {
                v6.close();
                v16.release();
                throw v0_65;
            }
            while (v6.moveToNext()) {
                int v36;
                int v0_2;
                com.yunke.repository.db.table.WechatFriendInformationModel v5_4 = new com.yunke.repository.db.table.WechatFriendInformationModel();
                if (!v6.isNull(v0_13)) {
                    v36 = v0_13;
                    v0_2 = v6.getString(v0_13);
                } else {
                    v36 = v0_13;
                    v0_2 = 0;
                }
                int v0_4;
                v5_4.setId(v0_2);
                if (!v6.isNull(v7_2)) {
                    v0_4 = v6.getString(v7_2);
                } else {
                    v0_4 = 0;
                }
                int v0_7;
                v5_4.setUserId(v0_4);
                if (!v6.isNull(v8_1)) {
                    v0_7 = v6.getString(v8_1);
                } else {
                    v0_7 = 0;
                }
                int v0_9;
                v5_4.setUserWxId(v0_7);
                if (!v6.isNull(v9_1)) {
                    v0_9 = v6.getString(v9_1);
                } else {
                    v0_9 = 0;
                }
                int v0_11;
                v5_4.setFriendWxId(v0_9);
                if (!v6.isNull(v10_1)) {
                    v0_11 = v6.getString(v10_1);
                } else {
                    v0_11 = 0;
                }
                int v0_14;
                v5_4.setFriendPhone(v0_11);
                if (!v6.isNull(v11_1)) {
                    v0_14 = v6.getString(v11_1);
                } else {
                    v0_14 = 0;
                }
                int v0_16;
                v5_4.setFriendHeaderUrl(v0_14);
                if (!v6.isNull(v12_1)) {
                    v0_16 = v6.getString(v12_1);
                } else {
                    v0_16 = 0;
                }
                int v0_18;
                v5_4.setAvatarLocalPath(v0_16);
                if (!v6.isNull(v13_1)) {
                    v0_18 = Long.valueOf(v6.getLong(v13_1));
                } else {
                    v0_18 = 0;
                }
                int v35_2 = v7_2;
                int v0_21;
                v5_4.setAvatarUpdateTime(this.__dataConverters.fromTimestamp(v0_18));
                if (!v6.isNull(v14_1)) {
                    v0_21 = Long.valueOf(v6.getLong(v14_1));
                } else {
                    v0_21 = 0;
                }
                int v0_24;
                v5_4.setAvatarSyncTime(this.__dataConverters.fromTimestamp(v0_21));
                if (!v6.isNull(v15_1)) {
                    v0_24 = v6.getString(v15_1);
                } else {
                    v0_24 = 0;
                }
                int v0_26;
                v5_4.setFriendNickName(v0_24);
                if (!v6.isNull(v3_13)) {
                    v0_26 = v6.getString(v3_13);
                } else {
                    v0_26 = 0;
                }
                int v0_28;
                v5_4.setFriendRemark(v0_26);
                if (!v6.isNull(v4_2)) {
                    v0_28 = v6.getString(v4_2);
                } else {
                    v0_28 = 0;
                }
                int v7_6;
                v5_4.setFriendPhoneRemark(v0_28);
                int v0_29 = v34;
                if (!v6.isNull(v0_29)) {
                    v7_6 = Integer.valueOf(v6.getInt(v0_29));
                } else {
                    v7_6 = 0;
                }
                int v0_30;
                v5_4.setFriendSex(v7_6);
                int v7_7 = v17_17;
                if (!v6.isNull(v7_7)) {
                    v34 = v0_29;
                    v0_30 = v6.getString(v7_7);
                } else {
                    v34 = v0_29;
                    v0_30 = 0;
                }
                int v0_32;
                v5_4.setFriendArea(v0_30);
                int v0_31 = v18;
                if (!v6.isNull(v0_31)) {
                    v18 = v0_31;
                    v0_32 = v6.getString(v0_31);
                } else {
                    v18 = v0_31;
                    v0_32 = 0;
                }
                int v0_34;
                v5_4.setFriendDesc(v0_32);
                int v0_33 = v19;
                if (!v6.isNull(v0_33)) {
                    v19 = v0_33;
                    v0_34 = Integer.valueOf(v6.getInt(v0_33));
                } else {
                    v19 = v0_33;
                    v0_34 = 0;
                }
                int v0_36;
                v5_4.setSource(v0_34);
                int v0_35 = v20;
                if (!v6.isNull(v0_35)) {
                    v20 = v0_35;
                    v0_36 = Integer.valueOf(v6.getInt(v0_35));
                } else {
                    v20 = v0_35;
                    v0_36 = 0;
                }
                int v0_38;
                v5_4.setChannel(v0_36);
                int v0_37 = v21;
                if (!v6.isNull(v0_37)) {
                    v21 = v0_37;
                    v0_38 = v6.getString(v0_37);
                } else {
                    v21 = v0_37;
                    v0_38 = 0;
                }
                int v0_40;
                v5_4.setRemark(v0_38);
                int v0_39 = v22;
                if (!v6.isNull(v0_39)) {
                    v22 = v0_39;
                    v0_40 = v6.getString(v0_39);
                } else {
                    v22 = v0_39;
                    v0_40 = 0;
                }
                int v0_42;
                v5_4.setLabelNames(v0_40);
                int v0_41 = v23;
                if (!v6.isNull(v0_41)) {
                    v23 = v0_41;
                    v0_42 = Long.valueOf(v6.getLong(v0_41));
                } else {
                    v23 = v0_41;
                    v0_42 = 0;
                }
                int v17_16 = v3_13;
                int v3_3;
                v5_4.setCreateTime(this.__dataConverters.fromTimestamp(v0_42));
                int v0_44 = v24;
                if (!v6.isNull(v0_44)) {
                    v3_3 = Long.valueOf(v6.getLong(v0_44));
                } else {
                    v3_3 = 0;
                }
                v24 = v0_44;
                int v3_5;
                v5_4.setUpdateTime(this.__dataConverters.fromTimestamp(v3_3));
                int v0_47 = v25;
                if (!v6.isNull(v0_47)) {
                    v3_5 = Long.valueOf(v6.getLong(v0_47));
                } else {
                    v3_5 = 0;
                }
                v25 = v0_47;
                int v3_7;
                v5_4.setSyncTime(this.__dataConverters.fromTimestamp(v3_5));
                int v0_50 = v26;
                if (!v6.isNull(v0_50)) {
                    v3_7 = Long.valueOf(v6.getLong(v0_50));
                } else {
                    v3_7 = 0;
                }
                v26 = v0_50;
                int v3_10;
                v5_4.setLocalCommunicationTime(this.__dataConverters.fromTimestamp(v3_7));
                int v0_53 = v27_0;
                if (!v6.isNull(v0_53)) {
                    v3_10 = Integer.valueOf(v6.getInt(v0_53));
                } else {
                    v3_10 = 0;
                }
                int v0_54;
                int v28_1;
                v5_4.setCompanyWechat(v3_10);
                int v3_11 = v28_0;
                if (!v6.isNull(v3_11)) {
                    v28_1 = v0_53;
                    v0_54 = Integer.valueOf(v6.getInt(v3_11));
                } else {
                    v28_1 = v0_53;
                    v0_54 = 0;
                }
                int v0_56;
                v5_4.setCommunicationStatus(v0_54);
                int v0_55 = v29;
                if (!v6.isNull(v0_55)) {
                    v29 = v0_55;
                    v0_56 = v6.getString(v0_55);
                } else {
                    v29 = v0_55;
                    v0_56 = 0;
                }
                int v0_58;
                v5_4.setSalesProgressStr(v0_56);
                int v0_57 = v30;
                if (!v6.isNull(v0_57)) {
                    v30 = v0_57;
                    v0_58 = v6.getString(v0_57);
                } else {
                    v30 = v0_57;
                    v0_58 = 0;
                }
                int v0_60;
                v5_4.setContactResultsStr(v0_58);
                int v0_59 = v31;
                if (!v6.isNull(v0_59)) {
                    v31 = v0_59;
                    v0_60 = v6.getString(v0_59);
                } else {
                    v31 = v0_59;
                    v0_60 = 0;
                }
                int v0_62;
                v5_4.setPersonalWechat(v0_60);
                int v0_61 = v32;
                v32 = v0_61;
                if (v6.getInt(v0_61) == 0) {
                    v0_62 = 0;
                } else {
                    v0_62 = 1;
                }
                int v0_64;
                v5_4.setTop(v0_62);
                int v0_63 = v33;
                if (!v6.isNull(v0_63)) {
                    v33 = v0_63;
                    v0_64 = Integer.valueOf(v6.getInt(v0_63));
                } else {
                    v33 = v0_63;
                    v0_64 = 0;
                }
                v5_4.setStar(v0_64);
                v2_14.add(v5_4);
                v27_0 = v28_1;
                v0_13 = v36;
                v28_0 = v3_11;
                v3_13 = v17_16;
                v17_17 = v7_7;
                v7_2 = v35_2;
            }
            v6.close();
            v16.release();
            return v2_14;
        } catch (int v0_65) {
            v16 = v2_16;
        }
    }

    public java.util.List wechatFriendInformationQueryNotSnyc(String p9)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select id,userWxId,friendWxId,friendPhone,friendNickName,friendRemark,friendSex,labelNames,friendDesc,friendArea,star from wechat_friend_information_table Where userId=? and syncTime is null or updateTime>syncTime   limit 20", 1);
        if (p9 != null) {
            v0_1.bindString(1, p9);
        } else {
            v0_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v9_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            java.util.ArrayList v4_1 = new java.util.ArrayList(v9_1.getCount());
        } catch (Throwable v1_1) {
            v9_1.close();
            v0_1.release();
            throw v1_1;
        }
        while (v9_1.moveToNext()) {
            Integer v6_5;
            com.yunke.repository.body.SyncWeChatFriendsBody v5_3 = new com.yunke.repository.body.SyncWeChatFriendsBody();
            if (!v9_1.isNull(0)) {
                v6_5 = v9_1.getString(0);
            } else {
                v6_5 = 0;
            }
            Integer v6_7;
            v5_3.setId(v6_5);
            if (!v9_1.isNull(1)) {
                v6_7 = v9_1.getString(1);
            } else {
                v6_7 = 0;
            }
            Integer v6_9;
            v5_3.setUserWxId(v6_7);
            if (!v9_1.isNull(2)) {
                v6_9 = v9_1.getString(2);
            } else {
                v6_9 = 0;
            }
            Integer v6_11;
            v5_3.setFriendWxId(v6_9);
            if (!v9_1.isNull(3)) {
                v6_11 = v9_1.getString(3);
            } else {
                v6_11 = 0;
            }
            Integer v6_13;
            v5_3.setFriendPhone(v6_11);
            if (!v9_1.isNull(4)) {
                v6_13 = v9_1.getString(4);
            } else {
                v6_13 = 0;
            }
            Integer v6_15;
            v5_3.setFriendNickName(v6_13);
            if (!v9_1.isNull(5)) {
                v6_15 = v9_1.getString(5);
            } else {
                v6_15 = 0;
            }
            Integer v6_18;
            v5_3.setFriendRemark(v6_15);
            if (!v9_1.isNull(6)) {
                v6_18 = Integer.valueOf(v9_1.getInt(6));
            } else {
                v6_18 = 0;
            }
            Integer v6_20;
            v5_3.setFriendSex(v6_18);
            if (!v9_1.isNull(7)) {
                v6_20 = v9_1.getString(7);
            } else {
                v6_20 = 0;
            }
            Integer v6_22;
            v5_3.setLabelNames(v6_20);
            if (!v9_1.isNull(8)) {
                v6_22 = v9_1.getString(8);
            } else {
                v6_22 = 0;
            }
            Integer v6_0;
            v5_3.setFriendDesc(v6_22);
            if (!v9_1.isNull(9)) {
                v6_0 = v9_1.getString(9);
            } else {
                v6_0 = 0;
            }
            Integer v6_3;
            v5_3.setFriendArea(v6_0);
            if (!v9_1.isNull(10)) {
                v6_3 = Integer.valueOf(v9_1.getInt(10));
            } else {
                v6_3 = 0;
            }
            v5_3.setStar(v6_3);
            v4_1.add(v5_3);
        }
        v9_1.close();
        v0_1.release();
        return v4_1;
    }

    public java.util.List wechatFriendInformationQueryNotSync(String p6)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select avatarLocalPath  from wechat_friend_information_table  where userId=? and  avatarLocalPath not null and avatarSyncTime is null or avatarUpdateTime >avatarSyncTime limit 10", 1);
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

    public java.util.List wechatFriendInformationQueryNote(String p40, String p41)
    {
        java.util.ArrayList v3_20 = androidx.room.RoomSQLiteQuery.acquire("select * from wechat_friend_information_table Where userId=? and friendRemark=? or friendNickName=? ", 3);
        if (p41 != null) {
            v3_20.bindString(1, p41);
        } else {
            v3_20.bindNull(1);
        }
        if (p40 != null) {
            v3_20.bindString(2, p40);
        } else {
            v3_20.bindNull(2);
        }
        if (p40 != null) {
            v3_20.bindString(3, p40);
        } else {
            v3_20.bindNull(3);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v3_20, 0, 0);
        try {
            int v0_32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v7_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userWxId");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendWxId");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendPhone");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendHeaderUrl");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "avatarLocalPath");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "avatarUpdateTime");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "avatarSyncTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendNickName");
            int v2_14 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendRemark");
            int v4_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendPhoneRemark");
            androidx.room.RoomSQLiteQuery v16 = v3_20;
            try {
                int v17_17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendArea");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendDesc");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "source");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "channel");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "remark");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "labelNames");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "createTime");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "syncTime");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "localCommunicationTime");
                int v27_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "companyWechat");
                int v28_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "communicationStatus");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "salesProgressStr");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "contactResultsStr");
                int v31 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "personalWechat");
                int v32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "top");
                int v33 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "star");
                int v34 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendSex");
                java.util.ArrayList v3_18 = new java.util.ArrayList(v6.getCount());
            } catch (int v0_66) {
                v6.close();
                v16.release();
                throw v0_66;
            }
            while (v6.moveToNext()) {
                int v0_1;
                int v36;
                com.yunke.repository.db.table.WechatFriendInformationModel v5_3 = new com.yunke.repository.db.table.WechatFriendInformationModel();
                if (!v6.isNull(v0_32)) {
                    v36 = v0_32;
                    v0_1 = v6.getString(v0_32);
                } else {
                    v36 = v0_32;
                    v0_1 = 0;
                }
                int v0_3;
                v5_3.setId(v0_1);
                if (!v6.isNull(v7_7)) {
                    v0_3 = v6.getString(v7_7);
                } else {
                    v0_3 = 0;
                }
                int v0_5;
                v5_3.setUserId(v0_3);
                if (!v6.isNull(v8_1)) {
                    v0_5 = v6.getString(v8_1);
                } else {
                    v0_5 = 0;
                }
                int v0_7;
                v5_3.setUserWxId(v0_5);
                if (!v6.isNull(v9_1)) {
                    v0_7 = v6.getString(v9_1);
                } else {
                    v0_7 = 0;
                }
                int v0_10;
                v5_3.setFriendWxId(v0_7);
                if (!v6.isNull(v10_1)) {
                    v0_10 = v6.getString(v10_1);
                } else {
                    v0_10 = 0;
                }
                int v0_12;
                v5_3.setFriendPhone(v0_10);
                if (!v6.isNull(v11_1)) {
                    v0_12 = v6.getString(v11_1);
                } else {
                    v0_12 = 0;
                }
                int v0_14;
                v5_3.setFriendHeaderUrl(v0_12);
                if (!v6.isNull(v12_1)) {
                    v0_14 = v6.getString(v12_1);
                } else {
                    v0_14 = 0;
                }
                int v0_17;
                v5_3.setAvatarLocalPath(v0_14);
                if (!v6.isNull(v13_1)) {
                    v0_17 = Long.valueOf(v6.getLong(v13_1));
                } else {
                    v0_17 = 0;
                }
                int v35_2 = v7_7;
                int v0_20;
                v5_3.setAvatarUpdateTime(this.__dataConverters.fromTimestamp(v0_17));
                if (!v6.isNull(v14_1)) {
                    v0_20 = Long.valueOf(v6.getLong(v14_1));
                } else {
                    v0_20 = 0;
                }
                int v0_23;
                v5_3.setAvatarSyncTime(this.__dataConverters.fromTimestamp(v0_20));
                if (!v6.isNull(v15_1)) {
                    v0_23 = v6.getString(v15_1);
                } else {
                    v0_23 = 0;
                }
                int v0_25;
                v5_3.setFriendNickName(v0_23);
                if (!v6.isNull(v2_14)) {
                    v0_25 = v6.getString(v2_14);
                } else {
                    v0_25 = 0;
                }
                int v0_27;
                v5_3.setFriendRemark(v0_25);
                if (!v6.isNull(v4_3)) {
                    v0_27 = v6.getString(v4_3);
                } else {
                    v0_27 = 0;
                }
                int v7_4;
                v5_3.setFriendPhoneRemark(v0_27);
                int v0_28 = v34;
                if (!v6.isNull(v0_28)) {
                    v7_4 = Integer.valueOf(v6.getInt(v0_28));
                } else {
                    v7_4 = 0;
                }
                int v0_30;
                v5_3.setFriendSex(v7_4);
                int v7_5 = v17_17;
                if (!v6.isNull(v7_5)) {
                    v34 = v0_28;
                    v0_30 = v6.getString(v7_5);
                } else {
                    v34 = v0_28;
                    v0_30 = 0;
                }
                int v0_33;
                v5_3.setFriendArea(v0_30);
                int v0_31 = v18;
                if (!v6.isNull(v0_31)) {
                    v18 = v0_31;
                    v0_33 = v6.getString(v0_31);
                } else {
                    v18 = v0_31;
                    v0_33 = 0;
                }
                int v0_35;
                v5_3.setFriendDesc(v0_33);
                int v0_34 = v19;
                if (!v6.isNull(v0_34)) {
                    v19 = v0_34;
                    v0_35 = Integer.valueOf(v6.getInt(v0_34));
                } else {
                    v19 = v0_34;
                    v0_35 = 0;
                }
                int v0_37;
                v5_3.setSource(v0_35);
                int v0_36 = v20;
                if (!v6.isNull(v0_36)) {
                    v20 = v0_36;
                    v0_37 = Integer.valueOf(v6.getInt(v0_36));
                } else {
                    v20 = v0_36;
                    v0_37 = 0;
                }
                int v0_39;
                v5_3.setChannel(v0_37);
                int v0_38 = v21;
                if (!v6.isNull(v0_38)) {
                    v21 = v0_38;
                    v0_39 = v6.getString(v0_38);
                } else {
                    v21 = v0_38;
                    v0_39 = 0;
                }
                int v0_41;
                v5_3.setRemark(v0_39);
                int v0_40 = v22;
                if (!v6.isNull(v0_40)) {
                    v22 = v0_40;
                    v0_41 = v6.getString(v0_40);
                } else {
                    v22 = v0_40;
                    v0_41 = 0;
                }
                int v0_43;
                v5_3.setLabelNames(v0_41);
                int v0_42 = v23;
                if (!v6.isNull(v0_42)) {
                    v23 = v0_42;
                    v0_43 = Long.valueOf(v6.getLong(v0_42));
                } else {
                    v23 = v0_42;
                    v0_43 = 0;
                }
                int v17_16 = v2_14;
                int v2_5;
                v5_3.setCreateTime(this.__dataConverters.fromTimestamp(v0_43));
                int v0_45 = v24;
                if (!v6.isNull(v0_45)) {
                    v2_5 = Long.valueOf(v6.getLong(v0_45));
                } else {
                    v2_5 = 0;
                }
                v24 = v0_45;
                int v2_7;
                v5_3.setUpdateTime(this.__dataConverters.fromTimestamp(v2_5));
                int v0_48 = v25;
                if (!v6.isNull(v0_48)) {
                    v2_7 = Long.valueOf(v6.getLong(v0_48));
                } else {
                    v2_7 = 0;
                }
                v25 = v0_48;
                int v2_9;
                v5_3.setSyncTime(this.__dataConverters.fromTimestamp(v2_7));
                int v0_51 = v26;
                if (!v6.isNull(v0_51)) {
                    v2_9 = Long.valueOf(v6.getLong(v0_51));
                } else {
                    v2_9 = 0;
                }
                v26 = v0_51;
                int v2_12;
                v5_3.setLocalCommunicationTime(this.__dataConverters.fromTimestamp(v2_9));
                int v0_54 = v27_0;
                if (!v6.isNull(v0_54)) {
                    v2_12 = Integer.valueOf(v6.getInt(v0_54));
                } else {
                    v2_12 = 0;
                }
                int v0_55;
                int v28_1;
                v5_3.setCompanyWechat(v2_12);
                int v2_13 = v28_0;
                if (!v6.isNull(v2_13)) {
                    v28_1 = v0_54;
                    v0_55 = Integer.valueOf(v6.getInt(v2_13));
                } else {
                    v28_1 = v0_54;
                    v0_55 = 0;
                }
                int v0_57;
                v5_3.setCommunicationStatus(v0_55);
                int v0_56 = v29;
                if (!v6.isNull(v0_56)) {
                    v29 = v0_56;
                    v0_57 = v6.getString(v0_56);
                } else {
                    v29 = v0_56;
                    v0_57 = 0;
                }
                int v0_59;
                v5_3.setSalesProgressStr(v0_57);
                int v0_58 = v30;
                if (!v6.isNull(v0_58)) {
                    v30 = v0_58;
                    v0_59 = v6.getString(v0_58);
                } else {
                    v30 = v0_58;
                    v0_59 = 0;
                }
                int v0_61;
                v5_3.setContactResultsStr(v0_59);
                int v0_60 = v31;
                if (!v6.isNull(v0_60)) {
                    v31 = v0_60;
                    v0_61 = v6.getString(v0_60);
                } else {
                    v31 = v0_60;
                    v0_61 = 0;
                }
                int v0_63;
                v5_3.setPersonalWechat(v0_61);
                int v0_62 = v32;
                v32 = v0_62;
                if (v6.getInt(v0_62) == 0) {
                    v0_63 = 0;
                } else {
                    v0_63 = 1;
                }
                int v0_65;
                v5_3.setTop(v0_63);
                int v0_64 = v33;
                if (!v6.isNull(v0_64)) {
                    v33 = v0_64;
                    v0_65 = Integer.valueOf(v6.getInt(v0_64));
                } else {
                    v33 = v0_64;
                    v0_65 = 0;
                }
                v5_3.setStar(v0_65);
                v3_18.add(v5_3);
                v27_0 = v28_1;
                v0_32 = v36;
                v28_0 = v2_13;
                v2_14 = v17_16;
                v17_17 = v7_5;
                v7_7 = v35_2;
            }
            v6.close();
            v16.release();
            return v3_18;
        } catch (int v0_66) {
            v16 = v3_20;
        }
    }

    public com.yunke.repository.db.table.WechatFriendInformationModel wechatFriendInformationQueryQuickFriendFromModel(int p35, String p36, String p37)
    {
        com.yunke.repository.db.table.WechatFriendInformationModel v3_20 = androidx.room.RoomSQLiteQuery.acquire("SELECT * From wechat_friend_information_table Where userId=? and channel=? and friendPhoneRemark=?", 3);
        if (p37 != 0) {
            v3_20.bindString(1, p37);
        } else {
            v3_20.bindNull(1);
        }
        v3_20.bindLong(2, ((long) p35));
        if (p36 != null) {
            v3_20.bindString(3, p36);
        } else {
            v3_20.bindNull(3);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6_2 = androidx.room.util.DBUtil.query(this.__db, v3_20, 0, 0);
        try {
            int v0_39 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "id");
            com.yunke.repository.db.DataConverters v7_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "userWxId");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendWxId");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendPhone");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendHeaderUrl");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "avatarLocalPath");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "avatarUpdateTime");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "avatarSyncTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendNickName");
            boolean v2_24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendRemark");
            com.yunke.repository.db.table.WechatFriendInformationModel v4_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendPhoneRemark");
            int v5_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendSex");
            androidx.room.RoomSQLiteQuery v16 = v3_20;
            try {
                com.yunke.repository.db.table.WechatFriendInformationModel v4_0;
                int v37_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendArea");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendDesc");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "source");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "channel");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "remark");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "labelNames");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "createTime");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "updateTime");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "syncTime");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "localCommunicationTime");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "companyWechat");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "communicationStatus");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "salesProgressStr");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "contactResultsStr");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "personalWechat");
                int v31 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "top");
                com.yunke.repository.db.table.WechatFriendInformationModel v3_16 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "star");
            } catch (int v0_75) {
                v6_2.close();
                v16.release();
                throw v0_75;
            }
            if (!v6_2.moveToFirst()) {
                v4_0 = 0;
            } else {
                int v0_1;
                int v32_1 = v3_16;
                com.yunke.repository.db.table.WechatFriendInformationModel v3_18 = new com.yunke.repository.db.table.WechatFriendInformationModel();
                if (!v6_2.isNull(v0_39)) {
                    v0_1 = v6_2.getString(v0_39);
                } else {
                    v0_1 = 0;
                }
                int v0_3;
                v3_18.setId(v0_1);
                if (!v6_2.isNull(v7_5)) {
                    v0_3 = v6_2.getString(v7_5);
                } else {
                    v0_3 = 0;
                }
                int v0_5;
                v3_18.setUserId(v0_3);
                if (!v6_2.isNull(v8_1)) {
                    v0_5 = v6_2.getString(v8_1);
                } else {
                    v0_5 = 0;
                }
                int v0_7;
                v3_18.setUserWxId(v0_5);
                if (!v6_2.isNull(v9_1)) {
                    v0_7 = v6_2.getString(v9_1);
                } else {
                    v0_7 = 0;
                }
                int v0_9;
                v3_18.setFriendWxId(v0_7);
                if (!v6_2.isNull(v10_1)) {
                    v0_9 = v6_2.getString(v10_1);
                } else {
                    v0_9 = 0;
                }
                int v0_12;
                v3_18.setFriendPhone(v0_9);
                if (!v6_2.isNull(v11_1)) {
                    v0_12 = v6_2.getString(v11_1);
                } else {
                    v0_12 = 0;
                }
                int v0_14;
                v3_18.setFriendHeaderUrl(v0_12);
                if (!v6_2.isNull(v12_1)) {
                    v0_14 = v6_2.getString(v12_1);
                } else {
                    v0_14 = 0;
                }
                int v0_16;
                v3_18.setAvatarLocalPath(v0_14);
                if (!v6_2.isNull(v13_1)) {
                    v0_16 = Long.valueOf(v6_2.getLong(v13_1));
                } else {
                    v0_16 = 0;
                }
                int v0_20;
                v3_18.setAvatarUpdateTime(this.__dataConverters.fromTimestamp(v0_16));
                if (!v6_2.isNull(v14_1)) {
                    v0_20 = Long.valueOf(v6_2.getLong(v14_1));
                } else {
                    v0_20 = 0;
                }
                int v0_23;
                v3_18.setAvatarSyncTime(this.__dataConverters.fromTimestamp(v0_20));
                if (!v6_2.isNull(v15_1)) {
                    v0_23 = v6_2.getString(v15_1);
                } else {
                    v0_23 = 0;
                }
                int v0_25;
                v3_18.setFriendNickName(v0_23);
                if (!v6_2.isNull(v2_24)) {
                    v0_25 = v6_2.getString(v2_24);
                } else {
                    v0_25 = 0;
                }
                int v0_27;
                v3_18.setFriendRemark(v0_25);
                if (!v6_2.isNull(v4_9)) {
                    v0_27 = v6_2.getString(v4_9);
                } else {
                    v0_27 = 0;
                }
                int v0_30;
                v3_18.setFriendPhoneRemark(v0_27);
                if (!v6_2.isNull(v5_2)) {
                    v0_30 = Integer.valueOf(v6_2.getInt(v5_2));
                } else {
                    v0_30 = 0;
                }
                int v0_32;
                v3_18.setFriendSex(v0_30);
                int v0_31 = v37_1;
                if (!v6_2.isNull(v0_31)) {
                    v0_32 = v6_2.getString(v0_31);
                } else {
                    v0_32 = 0;
                }
                int v0_35;
                v3_18.setFriendArea(v0_32);
                int v0_34 = v17;
                if (!v6_2.isNull(v0_34)) {
                    v0_35 = v6_2.getString(v0_34);
                } else {
                    v0_35 = 0;
                }
                int v0_38;
                v3_18.setFriendDesc(v0_35);
                int v0_36 = v18;
                if (!v6_2.isNull(v0_36)) {
                    v0_38 = Integer.valueOf(v6_2.getInt(v0_36));
                } else {
                    v0_38 = 0;
                }
                int v0_42;
                v3_18.setSource(v0_38);
                int v0_40 = v19;
                if (!v6_2.isNull(v0_40)) {
                    v0_42 = Integer.valueOf(v6_2.getInt(v0_40));
                } else {
                    v0_42 = 0;
                }
                int v0_44;
                v3_18.setChannel(v0_42);
                int v0_43 = v20;
                if (!v6_2.isNull(v0_43)) {
                    v0_44 = v6_2.getString(v0_43);
                } else {
                    v0_44 = 0;
                }
                int v0_46;
                v3_18.setRemark(v0_44);
                int v0_45 = v21;
                if (!v6_2.isNull(v0_45)) {
                    v0_46 = v6_2.getString(v0_45);
                } else {
                    v0_46 = 0;
                }
                int v0_48;
                v3_18.setLabelNames(v0_46);
                int v0_47 = v22;
                if (!v6_2.isNull(v0_47)) {
                    v0_48 = Long.valueOf(v6_2.getLong(v0_47));
                } else {
                    v0_48 = 0;
                }
                int v0_51;
                v3_18.setCreateTime(this.__dataConverters.fromTimestamp(v0_48));
                int v0_50 = v23;
                if (!v6_2.isNull(v0_50)) {
                    v0_51 = Long.valueOf(v6_2.getLong(v0_50));
                } else {
                    v0_51 = 0;
                }
                int v0_54;
                v3_18.setUpdateTime(this.__dataConverters.fromTimestamp(v0_51));
                int v0_53 = v24;
                if (!v6_2.isNull(v0_53)) {
                    v0_54 = Long.valueOf(v6_2.getLong(v0_53));
                } else {
                    v0_54 = 0;
                }
                int v0_57;
                v3_18.setSyncTime(this.__dataConverters.fromTimestamp(v0_54));
                int v0_56 = v25;
                if (!v6_2.isNull(v0_56)) {
                    v0_57 = Long.valueOf(v6_2.getLong(v0_56));
                } else {
                    v0_57 = 0;
                }
                int v0_61;
                v3_18.setLocalCommunicationTime(this.__dataConverters.fromTimestamp(v0_57));
                int v0_59 = v26;
                if (!v6_2.isNull(v0_59)) {
                    v0_61 = Integer.valueOf(v6_2.getInt(v0_59));
                } else {
                    v0_61 = 0;
                }
                int v0_64;
                v3_18.setCompanyWechat(v0_61);
                int v0_62 = v27;
                if (!v6_2.isNull(v0_62)) {
                    v0_64 = Integer.valueOf(v6_2.getInt(v0_62));
                } else {
                    v0_64 = 0;
                }
                int v0_66;
                v3_18.setCommunicationStatus(v0_64);
                int v0_65 = v28;
                if (!v6_2.isNull(v0_65)) {
                    v0_66 = v6_2.getString(v0_65);
                } else {
                    v0_66 = 0;
                }
                int v0_68;
                v3_18.setSalesProgressStr(v0_66);
                int v0_67 = v29;
                if (!v6_2.isNull(v0_67)) {
                    v0_68 = v6_2.getString(v0_67);
                } else {
                    v0_68 = 0;
                }
                int v0_70;
                v3_18.setContactResultsStr(v0_68);
                int v0_69 = v30;
                if (!v6_2.isNull(v0_69)) {
                    v0_70 = v6_2.getString(v0_69);
                } else {
                    v0_70 = 0;
                }
                int v5_0;
                v3_18.setPersonalWechat(v0_70);
                if (v6_2.getInt(v31) == 0) {
                    v5_0 = 0;
                } else {
                    v5_0 = 1;
                }
                com.yunke.repository.db.table.WechatFriendInformationModel v4_7;
                v3_18.setTop(v5_0);
                int v0_73 = v32_1;
                if (!v6_2.isNull(v0_73)) {
                    v4_7 = Integer.valueOf(v6_2.getInt(v0_73));
                } else {
                    v4_7 = 0;
                }
                v3_18.setStar(v4_7);
                v4_0 = v3_18;
            }
            v6_2.close();
            v16.release();
            return v4_0;
        } catch (int v0_75) {
            v16 = v3_20;
        }
    }

    public java.util.List wechatFriendInformationQuerySearch(String p39, int p40, int p41, String p42)
    {
        java.util.ArrayList v3_28 = androidx.room.RoomSQLiteQuery.acquire("select * from wechat_friend_information_table  Where userId=? and  friendNickName Like \'%\' || ? || \'%\'  or  friendWxId Like \'%\' || ? || \'%\'   or friendRemark Like  \'%\' || ? || \'%\'or friendPhone Like \'%\' || ? || \'%\' limit ? offset ? ", 7);
        if (p42 != 0) {
            v3_28.bindString(1, p42);
        } else {
            v3_28.bindNull(1);
        }
        if (p39 != null) {
            v3_28.bindString(2, p39);
        } else {
            v3_28.bindNull(2);
        }
        if (p39 != null) {
            v3_28.bindString(3, p39);
        } else {
            v3_28.bindNull(3);
        }
        if (p39 != null) {
            v3_28.bindString(4, p39);
        } else {
            v3_28.bindNull(4);
        }
        if (p39 != null) {
            v3_28.bindString(5, p39);
        } else {
            v3_28.bindNull(5);
        }
        v3_28.bindLong(6, ((long) p40));
        v3_28.bindLong(7, ((long) p41));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6_2 = androidx.room.util.DBUtil.query(this.__db, v3_28, 0, 0);
        try {
            int v0_58 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "id");
            int v7_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "userWxId");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendWxId");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendPhone");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendHeaderUrl");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "avatarLocalPath");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "avatarUpdateTime");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "avatarSyncTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendNickName");
            int v2_18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendRemark");
            int v4_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendPhoneRemark");
            androidx.room.RoomSQLiteQuery v16 = v3_28;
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
                java.util.ArrayList v3_26 = new java.util.ArrayList(v6_2.getCount());
            } catch (int v0_68) {
                v6_2.close();
                v16.release();
                throw v0_68;
            }
            while (v6_2.moveToNext()) {
                int v34;
                int v0_1;
                com.yunke.repository.db.table.WechatFriendInformationModel v5_3 = new com.yunke.repository.db.table.WechatFriendInformationModel();
                if (!v6_2.isNull(v0_58)) {
                    v34 = v0_58;
                    v0_1 = v6_2.getString(v0_58);
                } else {
                    v34 = v0_58;
                    v0_1 = 0;
                }
                int v0_3;
                v5_3.setId(v0_1);
                if (!v6_2.isNull(v7_7)) {
                    v0_3 = v6_2.getString(v7_7);
                } else {
                    v0_3 = 0;
                }
                int v0_5;
                v5_3.setUserId(v0_3);
                if (!v6_2.isNull(v8_1)) {
                    v0_5 = v6_2.getString(v8_1);
                } else {
                    v0_5 = 0;
                }
                int v0_7;
                v5_3.setUserWxId(v0_5);
                if (!v6_2.isNull(v9_1)) {
                    v0_7 = v6_2.getString(v9_1);
                } else {
                    v0_7 = 0;
                }
                int v0_9;
                v5_3.setFriendWxId(v0_7);
                if (!v6_2.isNull(v10_1)) {
                    v0_9 = v6_2.getString(v10_1);
                } else {
                    v0_9 = 0;
                }
                int v0_11;
                v5_3.setFriendPhone(v0_9);
                if (!v6_2.isNull(v11_1)) {
                    v0_11 = v6_2.getString(v11_1);
                } else {
                    v0_11 = 0;
                }
                int v0_13;
                v5_3.setFriendHeaderUrl(v0_11);
                if (!v6_2.isNull(v12_1)) {
                    v0_13 = v6_2.getString(v12_1);
                } else {
                    v0_13 = 0;
                }
                int v0_15;
                v5_3.setAvatarLocalPath(v0_13);
                if (!v6_2.isNull(v13_1)) {
                    v0_15 = Long.valueOf(v6_2.getLong(v13_1));
                } else {
                    v0_15 = 0;
                }
                int v33_2 = v7_7;
                int v0_18;
                v5_3.setAvatarUpdateTime(this.__dataConverters.fromTimestamp(v0_15));
                if (!v6_2.isNull(v14_1)) {
                    v0_18 = Long.valueOf(v6_2.getLong(v14_1));
                } else {
                    v0_18 = 0;
                }
                int v0_21;
                v5_3.setAvatarSyncTime(this.__dataConverters.fromTimestamp(v0_18));
                if (!v6_2.isNull(v15_1)) {
                    v0_21 = v6_2.getString(v15_1);
                } else {
                    v0_21 = 0;
                }
                int v0_23;
                v5_3.setFriendNickName(v0_21);
                if (!v6_2.isNull(v2_18)) {
                    v0_23 = v6_2.getString(v2_18);
                } else {
                    v0_23 = 0;
                }
                int v0_25;
                v5_3.setFriendRemark(v0_23);
                if (!v6_2.isNull(v4_3)) {
                    v0_25 = v6_2.getString(v4_3);
                } else {
                    v0_25 = 0;
                }
                int v7_4;
                v5_3.setFriendPhoneRemark(v0_25);
                int v0_26 = v32_0;
                if (!v6_2.isNull(v0_26)) {
                    v7_4 = Integer.valueOf(v6_2.getInt(v0_26));
                } else {
                    v7_4 = 0;
                }
                int v35_2;
                int v0_28;
                v5_3.setFriendSex(v7_4);
                int v7_5 = v41_2;
                if (!v6_2.isNull(v7_5)) {
                    v35_2 = v0_26;
                    v0_28 = v6_2.getString(v7_5);
                } else {
                    v35_2 = v0_26;
                    v0_28 = 0;
                }
                int v0_30;
                v5_3.setFriendArea(v0_28);
                int v0_29 = v42_1;
                if (!v6_2.isNull(v0_29)) {
                    v42_1 = v0_29;
                    v0_30 = v6_2.getString(v0_29);
                } else {
                    v42_1 = v0_29;
                    v0_30 = 0;
                }
                int v0_32;
                int v32_5;
                v5_3.setFriendDesc(v0_30);
                int v0_31 = v17_25;
                if (!v6_2.isNull(v0_31)) {
                    v32_5 = v0_31;
                    v0_32 = Integer.valueOf(v6_2.getInt(v0_31));
                } else {
                    v32_5 = v0_31;
                    v0_32 = 0;
                }
                int v0_35;
                v5_3.setSource(v0_32);
                int v0_33 = v18;
                if (!v6_2.isNull(v0_33)) {
                    v18 = v0_33;
                    v0_35 = Integer.valueOf(v6_2.getInt(v0_33));
                } else {
                    v18 = v0_33;
                    v0_35 = 0;
                }
                int v0_37;
                v5_3.setChannel(v0_35);
                int v0_36 = v19;
                if (!v6_2.isNull(v0_36)) {
                    v19 = v0_36;
                    v0_37 = v6_2.getString(v0_36);
                } else {
                    v19 = v0_36;
                    v0_37 = 0;
                }
                int v0_39;
                v5_3.setRemark(v0_37);
                int v0_38 = v20;
                if (!v6_2.isNull(v0_38)) {
                    v20 = v0_38;
                    v0_39 = v6_2.getString(v0_38);
                } else {
                    v20 = v0_38;
                    v0_39 = 0;
                }
                int v0_42;
                v5_3.setLabelNames(v0_39);
                int v0_41 = v21;
                if (!v6_2.isNull(v0_41)) {
                    v21 = v0_41;
                    v0_42 = Long.valueOf(v6_2.getLong(v0_41));
                } else {
                    v21 = v0_41;
                    v0_42 = 0;
                }
                int v41_1 = v2_18;
                int v2_8;
                v5_3.setCreateTime(this.__dataConverters.fromTimestamp(v0_42));
                int v0_44 = v22;
                if (!v6_2.isNull(v0_44)) {
                    v2_8 = Long.valueOf(v6_2.getLong(v0_44));
                } else {
                    v2_8 = 0;
                }
                v22 = v0_44;
                int v2_11;
                v5_3.setUpdateTime(this.__dataConverters.fromTimestamp(v2_8));
                int v0_48 = v23;
                if (!v6_2.isNull(v0_48)) {
                    v2_11 = Long.valueOf(v6_2.getLong(v0_48));
                } else {
                    v2_11 = 0;
                }
                v23 = v0_48;
                int v2_13;
                v5_3.setSyncTime(this.__dataConverters.fromTimestamp(v2_11));
                int v0_51 = v24;
                if (!v6_2.isNull(v0_51)) {
                    v2_13 = Long.valueOf(v6_2.getLong(v0_51));
                } else {
                    v2_13 = 0;
                }
                v24 = v0_51;
                int v2_16;
                v5_3.setLocalCommunicationTime(this.__dataConverters.fromTimestamp(v2_13));
                int v0_54 = v25;
                if (!v6_2.isNull(v0_54)) {
                    v2_16 = Integer.valueOf(v6_2.getInt(v0_54));
                } else {
                    v2_16 = 0;
                }
                int v0_56;
                v5_3.setCompanyWechat(v2_16);
                int v2_17 = v26;
                if (!v6_2.isNull(v2_17)) {
                    v25 = v0_54;
                    v0_56 = Integer.valueOf(v6_2.getInt(v2_17));
                } else {
                    v25 = v0_54;
                    v0_56 = 0;
                }
                int v0_59;
                v5_3.setCommunicationStatus(v0_56);
                int v0_57 = v27;
                if (!v6_2.isNull(v0_57)) {
                    v27 = v0_57;
                    v0_59 = v6_2.getString(v0_57);
                } else {
                    v27 = v0_57;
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
                v3_26.add(v5_3);
                v26 = v2_17;
                v17_25 = v32_5;
                v0_58 = v34;
                v32_0 = v35_2;
                v2_18 = v41_1;
                v41_2 = v7_5;
                v7_7 = v33_2;
            }
            v6_2.close();
            v16.release();
            return v3_26;
        } catch (int v0_68) {
            v16 = v3_28;
        }
    }

    public java.util.List wechatFriendInformationQuerySearchByLabel(String p38, String p39, int p40, int p41, String p42)
    {
        java.util.ArrayList v4_31 = androidx.room.RoomSQLiteQuery.acquire("select * from wechat_friend_information_table  Where   userId=? and labelNames like\'%\'||?||\'%\' AND (friendNickName Like \'%\' || ? || \'%\'  or  friendWxId Like \'%\' || ? || \'%\'   or friendRemark Like  \'%\' || ? || \'%\'or friendPhone Like \'%\' || ? || \'%\') limit ? offset ? ", 8);
        if (p42 != 0) {
            v4_31.bindString(1, p42);
        } else {
            v4_31.bindNull(1);
        }
        if (p39 != null) {
            v4_31.bindString(2, p39);
        } else {
            v4_31.bindNull(2);
        }
        if (p38 != null) {
            v4_31.bindString(3, p38);
        } else {
            v4_31.bindNull(3);
        }
        if (p38 != null) {
            v4_31.bindString(4, p38);
        } else {
            v4_31.bindNull(4);
        }
        if (p38 != null) {
            v4_31.bindString(5, p38);
        } else {
            v4_31.bindNull(5);
        }
        if (p38 != null) {
            v4_31.bindString(6, p38);
        } else {
            v4_31.bindNull(6);
        }
        v4_31.bindLong(7, ((long) p40));
        v4_31.bindLong(8, ((long) p41));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5_0 = androidx.room.util.DBUtil.query(this.__db, v4_31, 0, 0);
        try {
            int v0_67 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "id");
            int v7_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "userWxId");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendWxId");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendPhone");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendHeaderUrl");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "avatarLocalPath");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "avatarUpdateTime");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "avatarSyncTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendNickName");
            int v2_20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendRemark");
            int v3_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendPhoneRemark");
            androidx.room.RoomSQLiteQuery v16 = v4_31;
            try {
                int v40_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendArea");
                int v41_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendDesc");
                int v42_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "source");
                int v17_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "channel");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "remark");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "labelNames");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "createTime");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "updateTime");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "syncTime");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "localCommunicationTime");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "companyWechat");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "communicationStatus");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "salesProgressStr");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "contactResultsStr");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "personalWechat");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "top");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "star");
                int v31_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendSex");
                java.util.ArrayList v4_29 = new java.util.ArrayList(v5_0.getCount());
            } catch (int v0_68) {
                v5_0.close();
                v16.release();
                throw v0_68;
            }
            while (v5_0.moveToNext()) {
                int v33;
                int v0_1;
                com.yunke.repository.db.table.WechatFriendInformationModel v6_3 = new com.yunke.repository.db.table.WechatFriendInformationModel();
                if (!v5_0.isNull(v0_67)) {
                    v33 = v0_67;
                    v0_1 = v5_0.getString(v0_67);
                } else {
                    v33 = v0_67;
                    v0_1 = 0;
                }
                int v0_3;
                v6_3.setId(v0_1);
                if (!v5_0.isNull(v7_7)) {
                    v0_3 = v5_0.getString(v7_7);
                } else {
                    v0_3 = 0;
                }
                int v0_5;
                v6_3.setUserId(v0_3);
                if (!v5_0.isNull(v8_1)) {
                    v0_5 = v5_0.getString(v8_1);
                } else {
                    v0_5 = 0;
                }
                int v0_7;
                v6_3.setUserWxId(v0_5);
                if (!v5_0.isNull(v9_1)) {
                    v0_7 = v5_0.getString(v9_1);
                } else {
                    v0_7 = 0;
                }
                int v0_9;
                v6_3.setFriendWxId(v0_7);
                if (!v5_0.isNull(v10_1)) {
                    v0_9 = v5_0.getString(v10_1);
                } else {
                    v0_9 = 0;
                }
                int v0_11;
                v6_3.setFriendPhone(v0_9);
                if (!v5_0.isNull(v11_1)) {
                    v0_11 = v5_0.getString(v11_1);
                } else {
                    v0_11 = 0;
                }
                int v0_13;
                v6_3.setFriendHeaderUrl(v0_11);
                if (!v5_0.isNull(v12_1)) {
                    v0_13 = v5_0.getString(v12_1);
                } else {
                    v0_13 = 0;
                }
                int v0_15;
                v6_3.setAvatarLocalPath(v0_13);
                if (!v5_0.isNull(v13_1)) {
                    v0_15 = Long.valueOf(v5_0.getLong(v13_1));
                } else {
                    v0_15 = 0;
                }
                int v32_2 = v7_7;
                int v0_18;
                v6_3.setAvatarUpdateTime(this.__dataConverters.fromTimestamp(v0_15));
                if (!v5_0.isNull(v14_1)) {
                    v0_18 = Long.valueOf(v5_0.getLong(v14_1));
                } else {
                    v0_18 = 0;
                }
                int v0_21;
                v6_3.setAvatarSyncTime(this.__dataConverters.fromTimestamp(v0_18));
                if (!v5_0.isNull(v15_1)) {
                    v0_21 = v5_0.getString(v15_1);
                } else {
                    v0_21 = 0;
                }
                int v0_23;
                v6_3.setFriendNickName(v0_21);
                if (!v5_0.isNull(v2_20)) {
                    v0_23 = v5_0.getString(v2_20);
                } else {
                    v0_23 = 0;
                }
                int v0_25;
                v6_3.setFriendRemark(v0_23);
                if (!v5_0.isNull(v3_4)) {
                    v0_25 = v5_0.getString(v3_4);
                } else {
                    v0_25 = 0;
                }
                int v7_4;
                v6_3.setFriendPhoneRemark(v0_25);
                int v0_26 = v31_0;
                if (!v5_0.isNull(v0_26)) {
                    v7_4 = Integer.valueOf(v5_0.getInt(v0_26));
                } else {
                    v7_4 = 0;
                }
                int v34_2;
                int v0_27;
                v6_3.setFriendSex(v7_4);
                int v7_5 = v40_2;
                if (!v5_0.isNull(v7_5)) {
                    v34_2 = v0_26;
                    v0_27 = v5_0.getString(v7_5);
                } else {
                    v34_2 = v0_26;
                    v0_27 = 0;
                }
                int v0_29;
                v6_3.setFriendArea(v0_27);
                int v0_28 = v41_1;
                if (!v5_0.isNull(v0_28)) {
                    v41_1 = v0_28;
                    v0_29 = v5_0.getString(v0_28);
                } else {
                    v41_1 = v0_28;
                    v0_29 = 0;
                }
                int v0_31;
                v6_3.setFriendDesc(v0_29);
                int v0_30 = v42_1;
                if (!v5_0.isNull(v0_30)) {
                    v42_1 = v0_30;
                    v0_31 = Integer.valueOf(v5_0.getInt(v0_30));
                } else {
                    v42_1 = v0_30;
                    v0_31 = 0;
                }
                int v0_34;
                int v31_8;
                v6_3.setSource(v0_31);
                int v0_32 = v17_0;
                if (!v5_0.isNull(v0_32)) {
                    v31_8 = v0_32;
                    v0_34 = Integer.valueOf(v5_0.getInt(v0_32));
                } else {
                    v31_8 = v0_32;
                    v0_34 = 0;
                }
                int v0_36;
                v6_3.setChannel(v0_34);
                int v0_35 = v18;
                if (!v5_0.isNull(v0_35)) {
                    v18 = v0_35;
                    v0_36 = v5_0.getString(v0_35);
                } else {
                    v18 = v0_35;
                    v0_36 = 0;
                }
                int v0_38;
                v6_3.setRemark(v0_36);
                int v0_37 = v19;
                if (!v5_0.isNull(v0_37)) {
                    v19 = v0_37;
                    v0_38 = v5_0.getString(v0_37);
                } else {
                    v19 = v0_37;
                    v0_38 = 0;
                }
                int v0_40;
                v6_3.setLabelNames(v0_38);
                int v0_39 = v20;
                if (!v5_0.isNull(v0_39)) {
                    v20 = v0_39;
                    v0_40 = Long.valueOf(v5_0.getLong(v0_39));
                } else {
                    v20 = v0_39;
                    v0_40 = 0;
                }
                int v40_1 = v2_20;
                int v2_10;
                v6_3.setCreateTime(this.__dataConverters.fromTimestamp(v0_40));
                int v0_43 = v21;
                if (!v5_0.isNull(v0_43)) {
                    v2_10 = Long.valueOf(v5_0.getLong(v0_43));
                } else {
                    v2_10 = 0;
                }
                v21 = v0_43;
                int v2_12;
                v6_3.setUpdateTime(this.__dataConverters.fromTimestamp(v2_10));
                int v0_46 = v22;
                if (!v5_0.isNull(v0_46)) {
                    v2_12 = Long.valueOf(v5_0.getLong(v0_46));
                } else {
                    v2_12 = 0;
                }
                v22 = v0_46;
                int v2_14;
                v6_3.setSyncTime(this.__dataConverters.fromTimestamp(v2_12));
                int v0_50 = v23;
                if (!v5_0.isNull(v0_50)) {
                    v2_14 = Long.valueOf(v5_0.getLong(v0_50));
                } else {
                    v2_14 = 0;
                }
                v23 = v0_50;
                int v2_17;
                v6_3.setLocalCommunicationTime(this.__dataConverters.fromTimestamp(v2_14));
                int v0_53 = v24;
                if (!v5_0.isNull(v0_53)) {
                    v2_17 = Integer.valueOf(v5_0.getInt(v0_53));
                } else {
                    v2_17 = 0;
                }
                int v0_55;
                v6_3.setCompanyWechat(v2_17);
                int v2_18 = v25;
                if (!v5_0.isNull(v2_18)) {
                    v24 = v0_53;
                    v0_55 = Integer.valueOf(v5_0.getInt(v2_18));
                } else {
                    v24 = v0_53;
                    v0_55 = 0;
                }
                int v0_57;
                v6_3.setCommunicationStatus(v0_55);
                int v0_56 = v26;
                if (!v5_0.isNull(v0_56)) {
                    v26 = v0_56;
                    v0_57 = v5_0.getString(v0_56);
                } else {
                    v26 = v0_56;
                    v0_57 = 0;
                }
                int v0_59;
                v6_3.setSalesProgressStr(v0_57);
                int v0_58 = v27;
                if (!v5_0.isNull(v0_58)) {
                    v27 = v0_58;
                    v0_59 = v5_0.getString(v0_58);
                } else {
                    v27 = v0_58;
                    v0_59 = 0;
                }
                int v0_61;
                v6_3.setContactResultsStr(v0_59);
                int v0_60 = v28;
                if (!v5_0.isNull(v0_60)) {
                    v28 = v0_60;
                    v0_61 = v5_0.getString(v0_60);
                } else {
                    v28 = v0_60;
                    v0_61 = 0;
                }
                int v0_64;
                v6_3.setPersonalWechat(v0_61);
                int v0_63 = v29;
                v29 = v0_63;
                if (v5_0.getInt(v0_63) == 0) {
                    v0_64 = 0;
                } else {
                    v0_64 = 1;
                }
                int v0_66;
                v6_3.setTop(v0_64);
                int v0_65 = v30;
                if (!v5_0.isNull(v0_65)) {
                    v30 = v0_65;
                    v0_66 = Integer.valueOf(v5_0.getInt(v0_65));
                } else {
                    v30 = v0_65;
                    v0_66 = 0;
                }
                v6_3.setStar(v0_66);
                v4_29.add(v6_3);
                v25 = v2_18;
                v17_0 = v31_8;
                v0_67 = v33;
                v31_0 = v34_2;
                v2_20 = v40_1;
                v40_2 = v7_5;
                v7_7 = v32_2;
            }
            v5_0.close();
            v16.release();
            return v4_29;
        } catch (int v0_68) {
            v16 = v4_31;
        }
    }

    public java.util.List wechatFriendInformationQuerySearchNotCommunicated(String p39, int p40, int p41, String p42)
    {
        java.util.ArrayList v3_28 = androidx.room.RoomSQLiteQuery.acquire("select * from wechat_friend_information_table  Where  userId=? and localCommunicationTime is null AND (friendNickName Like \'%\' || ? || \'%\'  or  friendWxId Like \'%\' || ? || \'%\'   or friendRemark Like  \'%\' || ? || \'%\'or friendPhone Like \'%\' || ? || \'%\') limit ? offset ? ", 7);
        if (p42 != 0) {
            v3_28.bindString(1, p42);
        } else {
            v3_28.bindNull(1);
        }
        if (p39 != null) {
            v3_28.bindString(2, p39);
        } else {
            v3_28.bindNull(2);
        }
        if (p39 != null) {
            v3_28.bindString(3, p39);
        } else {
            v3_28.bindNull(3);
        }
        if (p39 != null) {
            v3_28.bindString(4, p39);
        } else {
            v3_28.bindNull(4);
        }
        if (p39 != null) {
            v3_28.bindString(5, p39);
        } else {
            v3_28.bindNull(5);
        }
        v3_28.bindLong(6, ((long) p40));
        v3_28.bindLong(7, ((long) p41));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6_2 = androidx.room.util.DBUtil.query(this.__db, v3_28, 0, 0);
        try {
            int v0_58 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "id");
            int v7_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "userWxId");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendWxId");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendPhone");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendHeaderUrl");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "avatarLocalPath");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "avatarUpdateTime");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "avatarSyncTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendNickName");
            int v2_18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendRemark");
            int v4_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_2, "friendPhoneRemark");
            androidx.room.RoomSQLiteQuery v16 = v3_28;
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
                java.util.ArrayList v3_26 = new java.util.ArrayList(v6_2.getCount());
            } catch (int v0_68) {
                v6_2.close();
                v16.release();
                throw v0_68;
            }
            while (v6_2.moveToNext()) {
                int v34;
                int v0_1;
                com.yunke.repository.db.table.WechatFriendInformationModel v5_3 = new com.yunke.repository.db.table.WechatFriendInformationModel();
                if (!v6_2.isNull(v0_58)) {
                    v34 = v0_58;
                    v0_1 = v6_2.getString(v0_58);
                } else {
                    v34 = v0_58;
                    v0_1 = 0;
                }
                int v0_3;
                v5_3.setId(v0_1);
                if (!v6_2.isNull(v7_7)) {
                    v0_3 = v6_2.getString(v7_7);
                } else {
                    v0_3 = 0;
                }
                int v0_5;
                v5_3.setUserId(v0_3);
                if (!v6_2.isNull(v8_1)) {
                    v0_5 = v6_2.getString(v8_1);
                } else {
                    v0_5 = 0;
                }
                int v0_7;
                v5_3.setUserWxId(v0_5);
                if (!v6_2.isNull(v9_1)) {
                    v0_7 = v6_2.getString(v9_1);
                } else {
                    v0_7 = 0;
                }
                int v0_9;
                v5_3.setFriendWxId(v0_7);
                if (!v6_2.isNull(v10_1)) {
                    v0_9 = v6_2.getString(v10_1);
                } else {
                    v0_9 = 0;
                }
                int v0_11;
                v5_3.setFriendPhone(v0_9);
                if (!v6_2.isNull(v11_1)) {
                    v0_11 = v6_2.getString(v11_1);
                } else {
                    v0_11 = 0;
                }
                int v0_13;
                v5_3.setFriendHeaderUrl(v0_11);
                if (!v6_2.isNull(v12_1)) {
                    v0_13 = v6_2.getString(v12_1);
                } else {
                    v0_13 = 0;
                }
                int v0_15;
                v5_3.setAvatarLocalPath(v0_13);
                if (!v6_2.isNull(v13_1)) {
                    v0_15 = Long.valueOf(v6_2.getLong(v13_1));
                } else {
                    v0_15 = 0;
                }
                int v33_2 = v7_7;
                int v0_18;
                v5_3.setAvatarUpdateTime(this.__dataConverters.fromTimestamp(v0_15));
                if (!v6_2.isNull(v14_1)) {
                    v0_18 = Long.valueOf(v6_2.getLong(v14_1));
                } else {
                    v0_18 = 0;
                }
                int v0_21;
                v5_3.setAvatarSyncTime(this.__dataConverters.fromTimestamp(v0_18));
                if (!v6_2.isNull(v15_1)) {
                    v0_21 = v6_2.getString(v15_1);
                } else {
                    v0_21 = 0;
                }
                int v0_23;
                v5_3.setFriendNickName(v0_21);
                if (!v6_2.isNull(v2_18)) {
                    v0_23 = v6_2.getString(v2_18);
                } else {
                    v0_23 = 0;
                }
                int v0_25;
                v5_3.setFriendRemark(v0_23);
                if (!v6_2.isNull(v4_3)) {
                    v0_25 = v6_2.getString(v4_3);
                } else {
                    v0_25 = 0;
                }
                int v7_4;
                v5_3.setFriendPhoneRemark(v0_25);
                int v0_26 = v32_0;
                if (!v6_2.isNull(v0_26)) {
                    v7_4 = Integer.valueOf(v6_2.getInt(v0_26));
                } else {
                    v7_4 = 0;
                }
                int v35_2;
                int v0_28;
                v5_3.setFriendSex(v7_4);
                int v7_5 = v41_2;
                if (!v6_2.isNull(v7_5)) {
                    v35_2 = v0_26;
                    v0_28 = v6_2.getString(v7_5);
                } else {
                    v35_2 = v0_26;
                    v0_28 = 0;
                }
                int v0_30;
                v5_3.setFriendArea(v0_28);
                int v0_29 = v42_1;
                if (!v6_2.isNull(v0_29)) {
                    v42_1 = v0_29;
                    v0_30 = v6_2.getString(v0_29);
                } else {
                    v42_1 = v0_29;
                    v0_30 = 0;
                }
                int v32_5;
                int v0_32;
                v5_3.setFriendDesc(v0_30);
                int v0_31 = v17_25;
                if (!v6_2.isNull(v0_31)) {
                    v32_5 = v0_31;
                    v0_32 = Integer.valueOf(v6_2.getInt(v0_31));
                } else {
                    v32_5 = v0_31;
                    v0_32 = 0;
                }
                int v0_35;
                v5_3.setSource(v0_32);
                int v0_33 = v18;
                if (!v6_2.isNull(v0_33)) {
                    v18 = v0_33;
                    v0_35 = Integer.valueOf(v6_2.getInt(v0_33));
                } else {
                    v18 = v0_33;
                    v0_35 = 0;
                }
                int v0_37;
                v5_3.setChannel(v0_35);
                int v0_36 = v19;
                if (!v6_2.isNull(v0_36)) {
                    v19 = v0_36;
                    v0_37 = v6_2.getString(v0_36);
                } else {
                    v19 = v0_36;
                    v0_37 = 0;
                }
                int v0_39;
                v5_3.setRemark(v0_37);
                int v0_38 = v20;
                if (!v6_2.isNull(v0_38)) {
                    v20 = v0_38;
                    v0_39 = v6_2.getString(v0_38);
                } else {
                    v20 = v0_38;
                    v0_39 = 0;
                }
                int v0_42;
                v5_3.setLabelNames(v0_39);
                int v0_41 = v21;
                if (!v6_2.isNull(v0_41)) {
                    v21 = v0_41;
                    v0_42 = Long.valueOf(v6_2.getLong(v0_41));
                } else {
                    v21 = v0_41;
                    v0_42 = 0;
                }
                int v41_1 = v2_18;
                int v2_8;
                v5_3.setCreateTime(this.__dataConverters.fromTimestamp(v0_42));
                int v0_44 = v22;
                if (!v6_2.isNull(v0_44)) {
                    v2_8 = Long.valueOf(v6_2.getLong(v0_44));
                } else {
                    v2_8 = 0;
                }
                v22 = v0_44;
                int v2_11;
                v5_3.setUpdateTime(this.__dataConverters.fromTimestamp(v2_8));
                int v0_48 = v23;
                if (!v6_2.isNull(v0_48)) {
                    v2_11 = Long.valueOf(v6_2.getLong(v0_48));
                } else {
                    v2_11 = 0;
                }
                v23 = v0_48;
                int v2_13;
                v5_3.setSyncTime(this.__dataConverters.fromTimestamp(v2_11));
                int v0_51 = v24;
                if (!v6_2.isNull(v0_51)) {
                    v2_13 = Long.valueOf(v6_2.getLong(v0_51));
                } else {
                    v2_13 = 0;
                }
                v24 = v0_51;
                int v2_16;
                v5_3.setLocalCommunicationTime(this.__dataConverters.fromTimestamp(v2_13));
                int v0_54 = v25;
                if (!v6_2.isNull(v0_54)) {
                    v2_16 = Integer.valueOf(v6_2.getInt(v0_54));
                } else {
                    v2_16 = 0;
                }
                int v0_56;
                v5_3.setCompanyWechat(v2_16);
                int v2_17 = v26;
                if (!v6_2.isNull(v2_17)) {
                    v25 = v0_54;
                    v0_56 = Integer.valueOf(v6_2.getInt(v2_17));
                } else {
                    v25 = v0_54;
                    v0_56 = 0;
                }
                int v0_59;
                v5_3.setCommunicationStatus(v0_56);
                int v0_57 = v27;
                if (!v6_2.isNull(v0_57)) {
                    v27 = v0_57;
                    v0_59 = v6_2.getString(v0_57);
                } else {
                    v27 = v0_57;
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
                v3_26.add(v5_3);
                v26 = v2_17;
                v17_25 = v32_5;
                v0_58 = v34;
                v32_0 = v35_2;
                v2_18 = v41_1;
                v41_2 = v7_5;
                v7_7 = v33_2;
            }
            v6_2.close();
            v16.release();
            return v3_26;
        } catch (int v0_68) {
            v16 = v3_28;
        }
    }

    public java.util.List wechatFriendInformationQuerySearchSevenDaysCommunicated(String p37, int p38, int p39, String p40, long p41)
    {
        java.util.ArrayList v3_30 = androidx.room.RoomSQLiteQuery.acquire("select * from wechat_friend_information_table  Where userId=? and (?-localCommunicationTime)<(7*24*60*60*1000) And (friendNickName Like \'%\' || ? || \'%\'  or  friendWxId Like \'%\' || ? || \'%\'   or friendRemark Like  \'%\' || ? || \'%\'or friendPhone Like \'%\' || ? || \'%\') limit ? offset ? ", 8);
        if (p40 != 0) {
            v3_30.bindString(1, p40);
        } else {
            v3_30.bindNull(1);
        }
        v3_30.bindLong(2, p41);
        if (p37 != null) {
            v3_30.bindString(3, p37);
        } else {
            v3_30.bindNull(3);
        }
        if (p37 != null) {
            v3_30.bindString(4, p37);
        } else {
            v3_30.bindNull(4);
        }
        if (p37 != null) {
            v3_30.bindString(5, p37);
        } else {
            v3_30.bindNull(5);
        }
        if (p37 != null) {
            v3_30.bindString(6, p37);
        } else {
            v3_30.bindNull(6);
        }
        v3_30.bindLong(7, ((long) p38));
        v3_30.bindLong(8, ((long) p39));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6_3 = androidx.room.util.DBUtil.query(this.__db, v3_30, 0, 0);
        try {
            int v0_63 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "id");
            int v7_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "userWxId");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendWxId");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendPhone");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendHeaderUrl");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "avatarLocalPath");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "avatarUpdateTime");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "avatarSyncTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendNickName");
            int v2_19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendRemark");
            int v4_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendPhoneRemark");
            androidx.room.RoomSQLiteQuery v16 = v3_30;
            try {
                int v39_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendArea");
                int v40_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendDesc");
                int v41_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "source");
                int v42 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "channel");
                int v17_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "remark");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "labelNames");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "createTime");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "updateTime");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "syncTime");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "localCommunicationTime");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "companyWechat");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "communicationStatus");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "salesProgressStr");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "contactResultsStr");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "personalWechat");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "top");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "star");
                int v30_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "friendSex");
                java.util.ArrayList v3_28 = new java.util.ArrayList(v6_3.getCount());
            } catch (int v0_68) {
                v6_3.close();
                v16.release();
                throw v0_68;
            }
            while (v6_3.moveToNext()) {
                int v0_1;
                int v32;
                com.yunke.repository.db.table.WechatFriendInformationModel v5_3 = new com.yunke.repository.db.table.WechatFriendInformationModel();
                if (!v6_3.isNull(v0_63)) {
                    v32 = v0_63;
                    v0_1 = v6_3.getString(v0_63);
                } else {
                    v32 = v0_63;
                    v0_1 = 0;
                }
                int v0_3;
                v5_3.setId(v0_1);
                if (!v6_3.isNull(v7_7)) {
                    v0_3 = v6_3.getString(v7_7);
                } else {
                    v0_3 = 0;
                }
                int v0_5;
                v5_3.setUserId(v0_3);
                if (!v6_3.isNull(v8_1)) {
                    v0_5 = v6_3.getString(v8_1);
                } else {
                    v0_5 = 0;
                }
                int v0_7;
                v5_3.setUserWxId(v0_5);
                if (!v6_3.isNull(v9_1)) {
                    v0_7 = v6_3.getString(v9_1);
                } else {
                    v0_7 = 0;
                }
                int v0_9;
                v5_3.setFriendWxId(v0_7);
                if (!v6_3.isNull(v10_1)) {
                    v0_9 = v6_3.getString(v10_1);
                } else {
                    v0_9 = 0;
                }
                int v0_11;
                v5_3.setFriendPhone(v0_9);
                if (!v6_3.isNull(v11_1)) {
                    v0_11 = v6_3.getString(v11_1);
                } else {
                    v0_11 = 0;
                }
                int v0_13;
                v5_3.setFriendHeaderUrl(v0_11);
                if (!v6_3.isNull(v12_1)) {
                    v0_13 = v6_3.getString(v12_1);
                } else {
                    v0_13 = 0;
                }
                int v0_15;
                v5_3.setAvatarLocalPath(v0_13);
                if (!v6_3.isNull(v13_1)) {
                    v0_15 = Long.valueOf(v6_3.getLong(v13_1));
                } else {
                    v0_15 = 0;
                }
                int v31_2 = v7_7;
                int v0_18;
                v5_3.setAvatarUpdateTime(this.__dataConverters.fromTimestamp(v0_15));
                if (!v6_3.isNull(v14_1)) {
                    v0_18 = Long.valueOf(v6_3.getLong(v14_1));
                } else {
                    v0_18 = 0;
                }
                int v0_21;
                v5_3.setAvatarSyncTime(this.__dataConverters.fromTimestamp(v0_18));
                if (!v6_3.isNull(v15_1)) {
                    v0_21 = v6_3.getString(v15_1);
                } else {
                    v0_21 = 0;
                }
                int v0_23;
                v5_3.setFriendNickName(v0_21);
                if (!v6_3.isNull(v2_19)) {
                    v0_23 = v6_3.getString(v2_19);
                } else {
                    v0_23 = 0;
                }
                int v0_25;
                v5_3.setFriendRemark(v0_23);
                if (!v6_3.isNull(v4_3)) {
                    v0_25 = v6_3.getString(v4_3);
                } else {
                    v0_25 = 0;
                }
                int v7_4;
                v5_3.setFriendPhoneRemark(v0_25);
                int v0_26 = v30_0;
                if (!v6_3.isNull(v0_26)) {
                    v7_4 = Integer.valueOf(v6_3.getInt(v0_26));
                } else {
                    v7_4 = 0;
                }
                int v33_2;
                int v0_27;
                v5_3.setFriendSex(v7_4);
                int v7_5 = v39_2;
                if (!v6_3.isNull(v7_5)) {
                    v33_2 = v0_26;
                    v0_27 = v6_3.getString(v7_5);
                } else {
                    v33_2 = v0_26;
                    v0_27 = 0;
                }
                int v0_29;
                v5_3.setFriendArea(v0_27);
                int v0_28 = v40_1;
                if (!v6_3.isNull(v0_28)) {
                    v40_1 = v0_28;
                    v0_29 = v6_3.getString(v0_28);
                } else {
                    v40_1 = v0_28;
                    v0_29 = 0;
                }
                int v0_32;
                v5_3.setFriendDesc(v0_29);
                int v0_30 = v41_1;
                if (!v6_3.isNull(v0_30)) {
                    v41_1 = v0_30;
                    v0_32 = Integer.valueOf(v6_3.getInt(v0_30));
                } else {
                    v41_1 = v0_30;
                    v0_32 = 0;
                }
                int v0_34;
                v5_3.setSource(v0_32);
                int v0_33 = v42;
                if (!v6_3.isNull(v0_33)) {
                    v42 = v0_33;
                    v0_34 = Integer.valueOf(v6_3.getInt(v0_33));
                } else {
                    v42 = v0_33;
                    v0_34 = 0;
                }
                int v30_11;
                int v0_36;
                v5_3.setChannel(v0_34);
                int v0_35 = v17_0;
                if (!v6_3.isNull(v0_35)) {
                    v30_11 = v0_35;
                    v0_36 = v6_3.getString(v0_35);
                } else {
                    v30_11 = v0_35;
                    v0_36 = 0;
                }
                int v0_39;
                v5_3.setRemark(v0_36);
                int v0_37 = v18;
                if (!v6_3.isNull(v0_37)) {
                    v18 = v0_37;
                    v0_39 = v6_3.getString(v0_37);
                } else {
                    v18 = v0_37;
                    v0_39 = 0;
                }
                int v0_41;
                v5_3.setLabelNames(v0_39);
                int v0_40 = v19;
                if (!v6_3.isNull(v0_40)) {
                    v19 = v0_40;
                    v0_41 = Long.valueOf(v6_3.getLong(v0_40));
                } else {
                    v19 = v0_40;
                    v0_41 = 0;
                }
                int v39_1 = v2_19;
                int v2_9;
                v5_3.setCreateTime(this.__dataConverters.fromTimestamp(v0_41));
                int v0_43 = v20;
                if (!v6_3.isNull(v0_43)) {
                    v2_9 = Long.valueOf(v6_3.getLong(v0_43));
                } else {
                    v2_9 = 0;
                }
                v20 = v0_43;
                int v2_11;
                v5_3.setUpdateTime(this.__dataConverters.fromTimestamp(v2_9));
                int v0_47 = v21;
                if (!v6_3.isNull(v0_47)) {
                    v2_11 = Long.valueOf(v6_3.getLong(v0_47));
                } else {
                    v2_11 = 0;
                }
                v21 = v0_47;
                int v2_13;
                v5_3.setSyncTime(this.__dataConverters.fromTimestamp(v2_11));
                int v0_51 = v22;
                if (!v6_3.isNull(v0_51)) {
                    v2_13 = Long.valueOf(v6_3.getLong(v0_51));
                } else {
                    v2_13 = 0;
                }
                v22 = v0_51;
                int v2_17;
                v5_3.setLocalCommunicationTime(this.__dataConverters.fromTimestamp(v2_13));
                int v0_54 = v23;
                if (!v6_3.isNull(v0_54)) {
                    v2_17 = Integer.valueOf(v6_3.getInt(v0_54));
                } else {
                    v2_17 = 0;
                }
                int v0_55;
                v5_3.setCompanyWechat(v2_17);
                int v2_18 = v24;
                if (!v6_3.isNull(v2_18)) {
                    v23 = v0_54;
                    v0_55 = Integer.valueOf(v6_3.getInt(v2_18));
                } else {
                    v23 = v0_54;
                    v0_55 = 0;
                }
                int v0_57;
                v5_3.setCommunicationStatus(v0_55);
                int v0_56 = v25;
                if (!v6_3.isNull(v0_56)) {
                    v25 = v0_56;
                    v0_57 = v6_3.getString(v0_56);
                } else {
                    v25 = v0_56;
                    v0_57 = 0;
                }
                int v0_60;
                v5_3.setSalesProgressStr(v0_57);
                int v0_58 = v26;
                if (!v6_3.isNull(v0_58)) {
                    v26 = v0_58;
                    v0_60 = v6_3.getString(v0_58);
                } else {
                    v26 = v0_58;
                    v0_60 = 0;
                }
                int v0_62;
                v5_3.setContactResultsStr(v0_60);
                int v0_61 = v27;
                if (!v6_3.isNull(v0_61)) {
                    v27 = v0_61;
                    v0_62 = v6_3.getString(v0_61);
                } else {
                    v27 = v0_61;
                    v0_62 = 0;
                }
                int v0_65;
                v5_3.setPersonalWechat(v0_62);
                int v0_64 = v28;
                v28 = v0_64;
                if (v6_3.getInt(v0_64) == 0) {
                    v0_65 = 0;
                } else {
                    v0_65 = 1;
                }
                int v0_67;
                v5_3.setTop(v0_65);
                int v0_66 = v29;
                if (!v6_3.isNull(v0_66)) {
                    v29 = v0_66;
                    v0_67 = Integer.valueOf(v6_3.getInt(v0_66));
                } else {
                    v29 = v0_66;
                    v0_67 = 0;
                }
                v5_3.setStar(v0_67);
                v3_28.add(v5_3);
                v24 = v2_18;
                v17_0 = v30_11;
                v0_63 = v32;
                v30_0 = v33_2;
                v2_19 = v39_1;
                v39_2 = v7_5;
                v7_7 = v31_2;
            }
            v6_3.close();
            v16.release();
            return v3_28;
        } catch (int v0_68) {
            v16 = v3_30;
        }
    }

    public java.util.List wechatFriendInformationQuerySevenDaysCommunicated(String p40, long p41)
    {
        java.util.ArrayList v2_17 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM wechat_friend_information_table  where userId=? and (?-localCommunicationTime)<(7*24*60*60*1000) order by top desc, updateTime desc", 2);
        if (p40 != null) {
            v2_17.bindString(1, p40);
        } else {
            v2_17.bindNull(1);
        }
        v2_17.bindLong(2, p41);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_17, 0, 0);
        try {
            int v0_21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v7_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userWxId");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendWxId");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendPhone");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendHeaderUrl");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "avatarLocalPath");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "avatarUpdateTime");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "avatarSyncTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendNickName");
            int v3_13 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendRemark");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendPhoneRemark");
            androidx.room.RoomSQLiteQuery v16 = v2_17;
            try {
                int v42_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendArea");
                int v17_27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendDesc");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "source");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "channel");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "remark");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "labelNames");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "createTime");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "syncTime");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "localCommunicationTime");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "companyWechat");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "communicationStatus");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "salesProgressStr");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "contactResultsStr");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "personalWechat");
                int v31 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "top");
                int v32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "star");
                int v33_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendSex");
                java.util.ArrayList v2_15 = new java.util.ArrayList(v6.getCount());
            } catch (int v0_66) {
                v6.close();
                v16.release();
                throw v0_66;
            }
            while (v6.moveToNext()) {
                int v35;
                int v0_3;
                com.yunke.repository.db.table.WechatFriendInformationModel v5_4 = new com.yunke.repository.db.table.WechatFriendInformationModel();
                if (!v6.isNull(v0_21)) {
                    v35 = v0_21;
                    v0_3 = v6.getString(v0_21);
                } else {
                    v35 = v0_21;
                    v0_3 = 0;
                }
                int v0_5;
                v5_4.setId(v0_3);
                if (!v6.isNull(v7_3)) {
                    v0_5 = v6.getString(v7_3);
                } else {
                    v0_5 = 0;
                }
                int v0_7;
                v5_4.setUserId(v0_5);
                if (!v6.isNull(v8_1)) {
                    v0_7 = v6.getString(v8_1);
                } else {
                    v0_7 = 0;
                }
                int v0_9;
                v5_4.setUserWxId(v0_7);
                if (!v6.isNull(v9_1)) {
                    v0_9 = v6.getString(v9_1);
                } else {
                    v0_9 = 0;
                }
                int v0_11;
                v5_4.setFriendWxId(v0_9);
                if (!v6.isNull(v10_1)) {
                    v0_11 = v6.getString(v10_1);
                } else {
                    v0_11 = 0;
                }
                int v0_13;
                v5_4.setFriendPhone(v0_11);
                if (!v6.isNull(v11_1)) {
                    v0_13 = v6.getString(v11_1);
                } else {
                    v0_13 = 0;
                }
                int v0_16;
                v5_4.setFriendHeaderUrl(v0_13);
                if (!v6.isNull(v12_1)) {
                    v0_16 = v6.getString(v12_1);
                } else {
                    v0_16 = 0;
                }
                int v0_18;
                v5_4.setAvatarLocalPath(v0_16);
                if (!v6.isNull(v13_1)) {
                    v0_18 = Long.valueOf(v6.getLong(v13_1));
                } else {
                    v0_18 = 0;
                }
                int v34_2 = v7_3;
                int v0_22;
                v5_4.setAvatarUpdateTime(this.__dataConverters.fromTimestamp(v0_18));
                if (!v6.isNull(v14_1)) {
                    v0_22 = Long.valueOf(v6.getLong(v14_1));
                } else {
                    v0_22 = 0;
                }
                int v0_25;
                v5_4.setAvatarSyncTime(this.__dataConverters.fromTimestamp(v0_22));
                if (!v6.isNull(v15_1)) {
                    v0_25 = v6.getString(v15_1);
                } else {
                    v0_25 = 0;
                }
                int v0_27;
                v5_4.setFriendNickName(v0_25);
                if (!v6.isNull(v3_13)) {
                    v0_27 = v6.getString(v3_13);
                } else {
                    v0_27 = 0;
                }
                int v0_29;
                v5_4.setFriendRemark(v0_27);
                if (!v6.isNull(v4_1)) {
                    v0_29 = v6.getString(v4_1);
                } else {
                    v0_29 = 0;
                }
                int v7_6;
                v5_4.setFriendPhoneRemark(v0_29);
                int v0_30 = v33_0;
                if (!v6.isNull(v0_30)) {
                    v7_6 = Integer.valueOf(v6.getInt(v0_30));
                } else {
                    v7_6 = 0;
                }
                int v0_31;
                int v36_2;
                v5_4.setFriendSex(v7_6);
                int v7_7 = v42_1;
                if (!v6.isNull(v7_7)) {
                    v36_2 = v0_30;
                    v0_31 = v6.getString(v7_7);
                } else {
                    v36_2 = v0_30;
                    v0_31 = 0;
                }
                int v33_3;
                int v0_33;
                v5_4.setFriendArea(v0_31);
                int v0_32 = v17_27;
                if (!v6.isNull(v0_32)) {
                    v33_3 = v0_32;
                    v0_33 = v6.getString(v0_32);
                } else {
                    v33_3 = v0_32;
                    v0_33 = 0;
                }
                int v0_35;
                v5_4.setFriendDesc(v0_33);
                int v0_34 = v18;
                if (!v6.isNull(v0_34)) {
                    v18 = v0_34;
                    v0_35 = Integer.valueOf(v6.getInt(v0_34));
                } else {
                    v18 = v0_34;
                    v0_35 = 0;
                }
                int v0_37;
                v5_4.setSource(v0_35);
                int v0_36 = v19;
                if (!v6.isNull(v0_36)) {
                    v19 = v0_36;
                    v0_37 = Integer.valueOf(v6.getInt(v0_36));
                } else {
                    v19 = v0_36;
                    v0_37 = 0;
                }
                int v0_39;
                v5_4.setChannel(v0_37);
                int v0_38 = v20;
                if (!v6.isNull(v0_38)) {
                    v20 = v0_38;
                    v0_39 = v6.getString(v0_38);
                } else {
                    v20 = v0_38;
                    v0_39 = 0;
                }
                int v0_41;
                v5_4.setRemark(v0_39);
                int v0_40 = v21;
                if (!v6.isNull(v0_40)) {
                    v21 = v0_40;
                    v0_41 = v6.getString(v0_40);
                } else {
                    v21 = v0_40;
                    v0_41 = 0;
                }
                int v0_43;
                v5_4.setLabelNames(v0_41);
                int v0_42 = v22;
                if (!v6.isNull(v0_42)) {
                    v22 = v0_42;
                    v0_43 = Long.valueOf(v6.getLong(v0_42));
                } else {
                    v22 = v0_42;
                    v0_43 = 0;
                }
                int v42_0 = v3_13;
                int v3_4;
                v5_4.setCreateTime(this.__dataConverters.fromTimestamp(v0_43));
                int v0_45 = v23;
                if (!v6.isNull(v0_45)) {
                    v3_4 = Long.valueOf(v6.getLong(v0_45));
                } else {
                    v3_4 = 0;
                }
                v23 = v0_45;
                int v3_6;
                v5_4.setUpdateTime(this.__dataConverters.fromTimestamp(v3_4));
                int v0_48 = v24;
                if (!v6.isNull(v0_48)) {
                    v3_6 = Long.valueOf(v6.getLong(v0_48));
                } else {
                    v3_6 = 0;
                }
                v24 = v0_48;
                int v3_8;
                v5_4.setSyncTime(this.__dataConverters.fromTimestamp(v3_6));
                int v0_51 = v25;
                if (!v6.isNull(v0_51)) {
                    v3_8 = Long.valueOf(v6.getLong(v0_51));
                } else {
                    v3_8 = 0;
                }
                v25 = v0_51;
                int v3_11;
                v5_4.setLocalCommunicationTime(this.__dataConverters.fromTimestamp(v3_8));
                int v0_54 = v26;
                if (!v6.isNull(v0_54)) {
                    v3_11 = Integer.valueOf(v6.getInt(v0_54));
                } else {
                    v3_11 = 0;
                }
                int v0_55;
                v5_4.setCompanyWechat(v3_11);
                int v3_12 = v27;
                if (!v6.isNull(v3_12)) {
                    v26 = v0_54;
                    v0_55 = Integer.valueOf(v6.getInt(v3_12));
                } else {
                    v26 = v0_54;
                    v0_55 = 0;
                }
                int v0_57;
                v5_4.setCommunicationStatus(v0_55);
                int v0_56 = v28;
                if (!v6.isNull(v0_56)) {
                    v28 = v0_56;
                    v0_57 = v6.getString(v0_56);
                } else {
                    v28 = v0_56;
                    v0_57 = 0;
                }
                int v0_59;
                v5_4.setSalesProgressStr(v0_57);
                int v0_58 = v29;
                if (!v6.isNull(v0_58)) {
                    v29 = v0_58;
                    v0_59 = v6.getString(v0_58);
                } else {
                    v29 = v0_58;
                    v0_59 = 0;
                }
                int v0_61;
                v5_4.setContactResultsStr(v0_59);
                int v0_60 = v30;
                if (!v6.isNull(v0_60)) {
                    v30 = v0_60;
                    v0_61 = v6.getString(v0_60);
                } else {
                    v30 = v0_60;
                    v0_61 = 0;
                }
                int v0_63;
                v5_4.setPersonalWechat(v0_61);
                int v0_62 = v31;
                v31 = v0_62;
                if (v6.getInt(v0_62) == 0) {
                    v0_63 = 0;
                } else {
                    v0_63 = 1;
                }
                int v0_65;
                v5_4.setTop(v0_63);
                int v0_64 = v32;
                if (!v6.isNull(v0_64)) {
                    v32 = v0_64;
                    v0_65 = Integer.valueOf(v6.getInt(v0_64));
                } else {
                    v32 = v0_64;
                    v0_65 = 0;
                }
                v5_4.setStar(v0_65);
                v2_15.add(v5_4);
                v27 = v3_12;
                v17_27 = v33_3;
                v0_21 = v35;
                v33_0 = v36_2;
                v3_13 = v42_0;
                v42_1 = v7_7;
                v7_3 = v34_2;
            }
            v6.close();
            v16.release();
            return v2_15;
        } catch (int v0_66) {
            v16 = v2_17;
        }
    }

    public java.util.List wechatFriendInformationQueryStartFriendInfo(String p40)
    {
        java.util.ArrayList v2_16 = androidx.room.RoomSQLiteQuery.acquire("SELECT  * From wechat_friend_information_table where userId=? and star==1 order by top desc, updateTime desc", 1);
        if (p40 != null) {
            v2_16.bindString(1, p40);
        } else {
            v2_16.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_16, 0, 0);
        try {
            int v0_13 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v7_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userWxId");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendWxId");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendPhone");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendHeaderUrl");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "avatarLocalPath");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "avatarUpdateTime");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "avatarSyncTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendNickName");
            int v3_13 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendRemark");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendPhoneRemark");
            androidx.room.RoomSQLiteQuery v16 = v2_16;
            try {
                int v17_17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendArea");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendDesc");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "source");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "channel");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "remark");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "labelNames");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "createTime");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "syncTime");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "localCommunicationTime");
                int v27_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "companyWechat");
                int v28_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "communicationStatus");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "salesProgressStr");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "contactResultsStr");
                int v31 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "personalWechat");
                int v32 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "top");
                int v33 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "star");
                int v34 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "friendSex");
                java.util.ArrayList v2_14 = new java.util.ArrayList(v6.getCount());
            } catch (int v0_65) {
                v6.close();
                v16.release();
                throw v0_65;
            }
            while (v6.moveToNext()) {
                int v36;
                int v0_2;
                com.yunke.repository.db.table.WechatFriendInformationModel v5_4 = new com.yunke.repository.db.table.WechatFriendInformationModel();
                if (!v6.isNull(v0_13)) {
                    v36 = v0_13;
                    v0_2 = v6.getString(v0_13);
                } else {
                    v36 = v0_13;
                    v0_2 = 0;
                }
                int v0_4;
                v5_4.setId(v0_2);
                if (!v6.isNull(v7_2)) {
                    v0_4 = v6.getString(v7_2);
                } else {
                    v0_4 = 0;
                }
                int v0_7;
                v5_4.setUserId(v0_4);
                if (!v6.isNull(v8_1)) {
                    v0_7 = v6.getString(v8_1);
                } else {
                    v0_7 = 0;
                }
                int v0_9;
                v5_4.setUserWxId(v0_7);
                if (!v6.isNull(v9_1)) {
                    v0_9 = v6.getString(v9_1);
                } else {
                    v0_9 = 0;
                }
                int v0_11;
                v5_4.setFriendWxId(v0_9);
                if (!v6.isNull(v10_1)) {
                    v0_11 = v6.getString(v10_1);
                } else {
                    v0_11 = 0;
                }
                int v0_14;
                v5_4.setFriendPhone(v0_11);
                if (!v6.isNull(v11_1)) {
                    v0_14 = v6.getString(v11_1);
                } else {
                    v0_14 = 0;
                }
                int v0_16;
                v5_4.setFriendHeaderUrl(v0_14);
                if (!v6.isNull(v12_1)) {
                    v0_16 = v6.getString(v12_1);
                } else {
                    v0_16 = 0;
                }
                int v0_18;
                v5_4.setAvatarLocalPath(v0_16);
                if (!v6.isNull(v13_1)) {
                    v0_18 = Long.valueOf(v6.getLong(v13_1));
                } else {
                    v0_18 = 0;
                }
                int v35_2 = v7_2;
                int v0_21;
                v5_4.setAvatarUpdateTime(this.__dataConverters.fromTimestamp(v0_18));
                if (!v6.isNull(v14_1)) {
                    v0_21 = Long.valueOf(v6.getLong(v14_1));
                } else {
                    v0_21 = 0;
                }
                int v0_24;
                v5_4.setAvatarSyncTime(this.__dataConverters.fromTimestamp(v0_21));
                if (!v6.isNull(v15_1)) {
                    v0_24 = v6.getString(v15_1);
                } else {
                    v0_24 = 0;
                }
                int v0_26;
                v5_4.setFriendNickName(v0_24);
                if (!v6.isNull(v3_13)) {
                    v0_26 = v6.getString(v3_13);
                } else {
                    v0_26 = 0;
                }
                int v0_28;
                v5_4.setFriendRemark(v0_26);
                if (!v6.isNull(v4_2)) {
                    v0_28 = v6.getString(v4_2);
                } else {
                    v0_28 = 0;
                }
                int v7_6;
                v5_4.setFriendPhoneRemark(v0_28);
                int v0_29 = v34;
                if (!v6.isNull(v0_29)) {
                    v7_6 = Integer.valueOf(v6.getInt(v0_29));
                } else {
                    v7_6 = 0;
                }
                int v0_30;
                v5_4.setFriendSex(v7_6);
                int v7_7 = v17_17;
                if (!v6.isNull(v7_7)) {
                    v34 = v0_29;
                    v0_30 = v6.getString(v7_7);
                } else {
                    v34 = v0_29;
                    v0_30 = 0;
                }
                int v0_32;
                v5_4.setFriendArea(v0_30);
                int v0_31 = v18;
                if (!v6.isNull(v0_31)) {
                    v18 = v0_31;
                    v0_32 = v6.getString(v0_31);
                } else {
                    v18 = v0_31;
                    v0_32 = 0;
                }
                int v0_34;
                v5_4.setFriendDesc(v0_32);
                int v0_33 = v19;
                if (!v6.isNull(v0_33)) {
                    v19 = v0_33;
                    v0_34 = Integer.valueOf(v6.getInt(v0_33));
                } else {
                    v19 = v0_33;
                    v0_34 = 0;
                }
                int v0_36;
                v5_4.setSource(v0_34);
                int v0_35 = v20;
                if (!v6.isNull(v0_35)) {
                    v20 = v0_35;
                    v0_36 = Integer.valueOf(v6.getInt(v0_35));
                } else {
                    v20 = v0_35;
                    v0_36 = 0;
                }
                int v0_38;
                v5_4.setChannel(v0_36);
                int v0_37 = v21;
                if (!v6.isNull(v0_37)) {
                    v21 = v0_37;
                    v0_38 = v6.getString(v0_37);
                } else {
                    v21 = v0_37;
                    v0_38 = 0;
                }
                int v0_40;
                v5_4.setRemark(v0_38);
                int v0_39 = v22;
                if (!v6.isNull(v0_39)) {
                    v22 = v0_39;
                    v0_40 = v6.getString(v0_39);
                } else {
                    v22 = v0_39;
                    v0_40 = 0;
                }
                int v0_42;
                v5_4.setLabelNames(v0_40);
                int v0_41 = v23;
                if (!v6.isNull(v0_41)) {
                    v23 = v0_41;
                    v0_42 = Long.valueOf(v6.getLong(v0_41));
                } else {
                    v23 = v0_41;
                    v0_42 = 0;
                }
                int v17_16 = v3_13;
                int v3_3;
                v5_4.setCreateTime(this.__dataConverters.fromTimestamp(v0_42));
                int v0_44 = v24;
                if (!v6.isNull(v0_44)) {
                    v3_3 = Long.valueOf(v6.getLong(v0_44));
                } else {
                    v3_3 = 0;
                }
                v24 = v0_44;
                int v3_5;
                v5_4.setUpdateTime(this.__dataConverters.fromTimestamp(v3_3));
                int v0_47 = v25;
                if (!v6.isNull(v0_47)) {
                    v3_5 = Long.valueOf(v6.getLong(v0_47));
                } else {
                    v3_5 = 0;
                }
                v25 = v0_47;
                int v3_7;
                v5_4.setSyncTime(this.__dataConverters.fromTimestamp(v3_5));
                int v0_50 = v26;
                if (!v6.isNull(v0_50)) {
                    v3_7 = Long.valueOf(v6.getLong(v0_50));
                } else {
                    v3_7 = 0;
                }
                v26 = v0_50;
                int v3_10;
                v5_4.setLocalCommunicationTime(this.__dataConverters.fromTimestamp(v3_7));
                int v0_53 = v27_0;
                if (!v6.isNull(v0_53)) {
                    v3_10 = Integer.valueOf(v6.getInt(v0_53));
                } else {
                    v3_10 = 0;
                }
                int v0_54;
                int v28_1;
                v5_4.setCompanyWechat(v3_10);
                int v3_11 = v28_0;
                if (!v6.isNull(v3_11)) {
                    v28_1 = v0_53;
                    v0_54 = Integer.valueOf(v6.getInt(v3_11));
                } else {
                    v28_1 = v0_53;
                    v0_54 = 0;
                }
                int v0_56;
                v5_4.setCommunicationStatus(v0_54);
                int v0_55 = v29;
                if (!v6.isNull(v0_55)) {
                    v29 = v0_55;
                    v0_56 = v6.getString(v0_55);
                } else {
                    v29 = v0_55;
                    v0_56 = 0;
                }
                int v0_58;
                v5_4.setSalesProgressStr(v0_56);
                int v0_57 = v30;
                if (!v6.isNull(v0_57)) {
                    v30 = v0_57;
                    v0_58 = v6.getString(v0_57);
                } else {
                    v30 = v0_57;
                    v0_58 = 0;
                }
                int v0_60;
                v5_4.setContactResultsStr(v0_58);
                int v0_59 = v31;
                if (!v6.isNull(v0_59)) {
                    v31 = v0_59;
                    v0_60 = v6.getString(v0_59);
                } else {
                    v31 = v0_59;
                    v0_60 = 0;
                }
                int v0_62;
                v5_4.setPersonalWechat(v0_60);
                int v0_61 = v32;
                v32 = v0_61;
                if (v6.getInt(v0_61) == 0) {
                    v0_62 = 0;
                } else {
                    v0_62 = 1;
                }
                int v0_64;
                v5_4.setTop(v0_62);
                int v0_63 = v33;
                if (!v6.isNull(v0_63)) {
                    v33 = v0_63;
                    v0_64 = Integer.valueOf(v6.getInt(v0_63));
                } else {
                    v33 = v0_63;
                    v0_64 = 0;
                }
                v5_4.setStar(v0_64);
                v2_14.add(v5_4);
                v27_0 = v28_1;
                v0_13 = v36;
                v28_0 = v3_11;
                v3_13 = v17_16;
                v17_17 = v7_7;
                v7_2 = v35_2;
            }
            v6.close();
            v16.release();
            return v2_14;
        } catch (int v0_65) {
            v16 = v2_16;
        }
    }

    public com.yunke.repository.db.table.WechatFriendInformationModel wechatFriendInformationQueryWechactAlias(String p35, String p36, String p37)
    {
        com.yunke.repository.db.table.WechatFriendInformationModel v4_22 = androidx.room.RoomSQLiteQuery.acquire("SELECT * From wechat_friend_information_table Where friendWxId=? and userWxId=? and userId=?", 3);
        if (p35 != null) {
            v4_22.bindString(1, p35);
        } else {
            v4_22.bindNull(1);
        }
        if (p36 != null) {
            v4_22.bindString(2, p36);
        } else {
            v4_22.bindNull(2);
        }
        if (p37 != 0) {
            v4_22.bindString(3, p37);
        } else {
            v4_22.bindNull(3);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5_0 = androidx.room.util.DBUtil.query(this.__db, v4_22, 0, 0);
        try {
            int v0_43 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "id");
            com.yunke.repository.db.DataConverters v7_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "userWxId");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendWxId");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendPhone");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendHeaderUrl");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "avatarLocalPath");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "avatarUpdateTime");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "avatarSyncTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendNickName");
            boolean v2_27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendRemark");
            com.yunke.repository.db.table.WechatFriendInformationModel v3_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendPhoneRemark");
            int v6_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendSex");
            androidx.room.RoomSQLiteQuery v16 = v4_22;
            try {
                com.yunke.repository.db.table.WechatFriendInformationModel v3_0;
                int v37_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendArea");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "friendDesc");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "source");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "channel");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "remark");
                int v21 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "labelNames");
                int v22 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "createTime");
                int v23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "updateTime");
                int v24 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "syncTime");
                int v25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "localCommunicationTime");
                int v26 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "companyWechat");
                int v27 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "communicationStatus");
                int v28 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "salesProgressStr");
                int v29 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "contactResultsStr");
                int v30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "personalWechat");
                int v31 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "top");
                com.yunke.repository.db.table.WechatFriendInformationModel v4_17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5_0, "star");
            } catch (int v0_76) {
                v5_0.close();
                v16.release();
                throw v0_76;
            }
            if (!v5_0.moveToFirst()) {
                v3_0 = 0;
            } else {
                int v0_2;
                int v32_1 = v4_17;
                com.yunke.repository.db.table.WechatFriendInformationModel v4_19 = new com.yunke.repository.db.table.WechatFriendInformationModel();
                if (!v5_0.isNull(v0_43)) {
                    v0_2 = v5_0.getString(v0_43);
                } else {
                    v0_2 = 0;
                }
                int v0_4;
                v4_19.setId(v0_2);
                if (!v5_0.isNull(v7_5)) {
                    v0_4 = v5_0.getString(v7_5);
                } else {
                    v0_4 = 0;
                }
                int v0_6;
                v4_19.setUserId(v0_4);
                if (!v5_0.isNull(v8_1)) {
                    v0_6 = v5_0.getString(v8_1);
                } else {
                    v0_6 = 0;
                }
                int v0_8;
                v4_19.setUserWxId(v0_6);
                if (!v5_0.isNull(v9_1)) {
                    v0_8 = v5_0.getString(v9_1);
                } else {
                    v0_8 = 0;
                }
                int v0_10;
                v4_19.setFriendWxId(v0_8);
                if (!v5_0.isNull(v10_1)) {
                    v0_10 = v5_0.getString(v10_1);
                } else {
                    v0_10 = 0;
                }
                int v0_12;
                v4_19.setFriendPhone(v0_10);
                if (!v5_0.isNull(v11_1)) {
                    v0_12 = v5_0.getString(v11_1);
                } else {
                    v0_12 = 0;
                }
                int v0_14;
                v4_19.setFriendHeaderUrl(v0_12);
                if (!v5_0.isNull(v12_1)) {
                    v0_14 = v5_0.getString(v12_1);
                } else {
                    v0_14 = 0;
                }
                int v0_17;
                v4_19.setAvatarLocalPath(v0_14);
                if (!v5_0.isNull(v13_1)) {
                    v0_17 = Long.valueOf(v5_0.getLong(v13_1));
                } else {
                    v0_17 = 0;
                }
                int v0_20;
                v4_19.setAvatarUpdateTime(this.__dataConverters.fromTimestamp(v0_17));
                if (!v5_0.isNull(v14_1)) {
                    v0_20 = Long.valueOf(v5_0.getLong(v14_1));
                } else {
                    v0_20 = 0;
                }
                int v0_24;
                v4_19.setAvatarSyncTime(this.__dataConverters.fromTimestamp(v0_20));
                if (!v5_0.isNull(v15_1)) {
                    v0_24 = v5_0.getString(v15_1);
                } else {
                    v0_24 = 0;
                }
                int v0_26;
                v4_19.setFriendNickName(v0_24);
                if (!v5_0.isNull(v2_27)) {
                    v0_26 = v5_0.getString(v2_27);
                } else {
                    v0_26 = 0;
                }
                int v0_28;
                v4_19.setFriendRemark(v0_26);
                if (!v5_0.isNull(v3_5)) {
                    v0_28 = v5_0.getString(v3_5);
                } else {
                    v0_28 = 0;
                }
                int v0_31;
                v4_19.setFriendPhoneRemark(v0_28);
                if (!v5_0.isNull(v6_2)) {
                    v0_31 = Integer.valueOf(v5_0.getInt(v6_2));
                } else {
                    v0_31 = 0;
                }
                int v0_33;
                v4_19.setFriendSex(v0_31);
                int v0_32 = v37_1;
                if (!v5_0.isNull(v0_32)) {
                    v0_33 = v5_0.getString(v0_32);
                } else {
                    v0_33 = 0;
                }
                int v0_35;
                v4_19.setFriendArea(v0_33);
                int v0_34 = v17;
                if (!v5_0.isNull(v0_34)) {
                    v0_35 = v5_0.getString(v0_34);
                } else {
                    v0_35 = 0;
                }
                int v0_39;
                v4_19.setFriendDesc(v0_35);
                int v0_37 = v18;
                if (!v5_0.isNull(v0_37)) {
                    v0_39 = Integer.valueOf(v5_0.getInt(v0_37));
                } else {
                    v0_39 = 0;
                }
                int v0_42;
                v4_19.setSource(v0_39);
                int v0_40 = v19;
                if (!v5_0.isNull(v0_40)) {
                    v0_42 = Integer.valueOf(v5_0.getInt(v0_40));
                } else {
                    v0_42 = 0;
                }
                int v0_45;
                v4_19.setChannel(v0_42);
                int v0_44 = v20;
                if (!v5_0.isNull(v0_44)) {
                    v0_45 = v5_0.getString(v0_44);
                } else {
                    v0_45 = 0;
                }
                int v0_47;
                v4_19.setRemark(v0_45);
                int v0_46 = v21;
                if (!v5_0.isNull(v0_46)) {
                    v0_47 = v5_0.getString(v0_46);
                } else {
                    v0_47 = 0;
                }
                int v0_49;
                v4_19.setLabelNames(v0_47);
                int v0_48 = v22;
                if (!v5_0.isNull(v0_48)) {
                    v0_49 = Long.valueOf(v5_0.getLong(v0_48));
                } else {
                    v0_49 = 0;
                }
                int v0_52;
                v4_19.setCreateTime(this.__dataConverters.fromTimestamp(v0_49));
                int v0_51 = v23;
                if (!v5_0.isNull(v0_51)) {
                    v0_52 = Long.valueOf(v5_0.getLong(v0_51));
                } else {
                    v0_52 = 0;
                }
                int v0_55;
                v4_19.setUpdateTime(this.__dataConverters.fromTimestamp(v0_52));
                int v0_54 = v24;
                if (!v5_0.isNull(v0_54)) {
                    v0_55 = Long.valueOf(v5_0.getLong(v0_54));
                } else {
                    v0_55 = 0;
                }
                int v0_58;
                v4_19.setSyncTime(this.__dataConverters.fromTimestamp(v0_55));
                int v0_57 = v25;
                if (!v5_0.isNull(v0_57)) {
                    v0_58 = Long.valueOf(v5_0.getLong(v0_57));
                } else {
                    v0_58 = 0;
                }
                int v0_62;
                v4_19.setLocalCommunicationTime(this.__dataConverters.fromTimestamp(v0_58));
                int v0_60 = v26;
                if (!v5_0.isNull(v0_60)) {
                    v0_62 = Integer.valueOf(v5_0.getInt(v0_60));
                } else {
                    v0_62 = 0;
                }
                int v0_65;
                v4_19.setCompanyWechat(v0_62);
                int v0_63 = v27;
                if (!v5_0.isNull(v0_63)) {
                    v0_65 = Integer.valueOf(v5_0.getInt(v0_63));
                } else {
                    v0_65 = 0;
                }
                int v0_67;
                v4_19.setCommunicationStatus(v0_65);
                int v0_66 = v28;
                if (!v5_0.isNull(v0_66)) {
                    v0_67 = v5_0.getString(v0_66);
                } else {
                    v0_67 = 0;
                }
                int v0_69;
                v4_19.setSalesProgressStr(v0_67);
                int v0_68 = v29;
                if (!v5_0.isNull(v0_68)) {
                    v0_69 = v5_0.getString(v0_68);
                } else {
                    v0_69 = 0;
                }
                int v0_71;
                v4_19.setContactResultsStr(v0_69);
                int v0_70 = v30;
                if (!v5_0.isNull(v0_70)) {
                    v0_71 = v5_0.getString(v0_70);
                } else {
                    v0_71 = 0;
                }
                int v6_0;
                v4_19.setPersonalWechat(v0_71);
                if (v5_0.getInt(v31) == 0) {
                    v6_0 = 0;
                } else {
                    v6_0 = 1;
                }
                com.yunke.repository.db.table.WechatFriendInformationModel v3_3;
                v4_19.setTop(v6_0);
                int v0_74 = v32_1;
                if (!v5_0.isNull(v0_74)) {
                    v3_3 = Integer.valueOf(v5_0.getInt(v0_74));
                } else {
                    v3_3 = 0;
                }
                v4_19.setStar(v3_3);
                v3_0 = v4_19;
            }
            v5_0.close();
            v16.release();
            return v3_0;
        } catch (int v0_76) {
            v16 = v4_22;
        }
    }

    public androidx.lifecycle.LiveData wechatFriendInformationStatistics(String p4)
    {
        int v0_2 = androidx.room.RoomSQLiteQuery.acquire("SELECT  ( SELECT count(*) FROM wechat_friend_information_table where userId=?)  as contactsCount ,(SELECT count(*)  FROM wechat_friend_information_table WHERE userId=? AND star==1 )as startFriend", 2);
        if (p4 != null) {
            v0_2.bindString(1, p4);
        } else {
            v0_2.bindNull(1);
        }
        if (p4 != null) {
            v0_2.bindString(2, p4);
        } else {
            v0_2.bindNull(2);
        }
        return this.__db.getInvalidationTracker().createLiveData(new String[] {"wechat_friend_information_table"}), 0, new com.yunke.repository.db.dao.WechatFriendInformationDao_Impl$18(this, v0_2));
    }

    public int wechatFriendInformationUpdateAvatarLocalPath(String p4, java.util.Date p5, String p6, String p7, String p8)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfWechatFriendInformationUpdateAvatarLocalPath.acquire();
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
        if (p8 != null) {
            v0_2.bindString(5, p8);
        } else {
            v0_2.bindNull(5);
        }
        this.__db.beginTransaction();
        try {
            Throwable v4_6 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendInformationUpdateAvatarLocalPath.release(v0_2);
            return v4_6;
        } catch (Throwable v4_7) {
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendInformationUpdateAvatarLocalPath.release(v0_2);
            throw v4_7;
        }
    }

    public int wechatFriendInformationUpdateAvatarUrl(String p4, java.util.Date p5, String p6, String p7, String p8)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfWechatFriendInformationUpdateAvatarUrl.acquire();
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
        if (p8 != null) {
            v0_2.bindString(5, p8);
        } else {
            v0_2.bindNull(5);
        }
        this.__db.beginTransaction();
        try {
            Throwable v4_6 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendInformationUpdateAvatarUrl.release(v0_2);
            return v4_6;
        } catch (Throwable v4_7) {
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendInformationUpdateAvatarUrl.release(v0_2);
            throw v4_7;
        }
    }

    public int wechatFriendInformationUpdateCommunicationTime(java.util.Date p5, String p6, String p7, String p8)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfWechatFriendInformationUpdateCommunicationTime.acquire();
        Throwable v5_7 = this.__dataConverters.dateToTimestamp(p5);
        if (v5_7 != null) {
            v0_2.bindLong(1, v5_7.longValue());
        } else {
            v0_2.bindNull(1);
        }
        if (p6 != null) {
            v0_2.bindString(2, p6);
        } else {
            v0_2.bindNull(2);
        }
        if (p7 != null) {
            v0_2.bindString(3, p7);
        } else {
            v0_2.bindNull(3);
        }
        if (p8 != null) {
            v0_2.bindString(4, p8);
        } else {
            v0_2.bindNull(4);
        }
        this.__db.beginTransaction();
        try {
            Throwable v5_5 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendInformationUpdateCommunicationTime.release(v0_2);
            return v5_5;
        } catch (Throwable v5_6) {
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendInformationUpdateCommunicationTime.release(v0_2);
            throw v5_6;
        }
    }

    public int wechatFriendInformationUpdateContactResults(String p3, String p4, String p5, String p6)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfWechatFriendInformationUpdateContactResults.acquire();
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
            Throwable v3_4 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendInformationUpdateContactResults.release(v0_2);
            return v3_4;
        } catch (Throwable v3_5) {
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendInformationUpdateContactResults.release(v0_2);
            throw v3_5;
        }
    }

    public int wechatFriendInformationUpdateInfo(String p3, String p4, String p5, Integer p6, String p7, String p8, String p9, java.util.Date p10, String p11, String p12, String p13, Integer p14, String p15)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfWechatFriendInformationUpdateInfo.acquire();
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
        if (p5 != 0) {
            v0_2.bindString(3, p5);
        } else {
            v0_2.bindNull(3);
        }
        if (p6 != null) {
            v0_2.bindLong(4, ((long) p6.intValue()));
        } else {
            v0_2.bindNull(4);
        }
        if (p7 != null) {
            v0_2.bindString(5, p7);
        } else {
            v0_2.bindNull(5);
        }
        if (p8 != null) {
            v0_2.bindString(6, p8);
        } else {
            v0_2.bindNull(6);
        }
        if (p9 != null) {
            v0_2.bindString(7, p9);
        } else {
            v0_2.bindNull(7);
        }
        Throwable v3_7 = this.__dataConverters.dateToTimestamp(p10);
        if (v3_7 != null) {
            v0_2.bindLong(8, v3_7.longValue());
        } else {
            v0_2.bindNull(8);
        }
        if (p14 != null) {
            v0_2.bindLong(9, ((long) p14.intValue()));
        } else {
            v0_2.bindNull(9);
        }
        if (p15 != null) {
            v0_2.bindString(10, p15);
        } else {
            v0_2.bindNull(10);
        }
        if (p11 != null) {
            v0_2.bindString(11, p11);
        } else {
            v0_2.bindNull(11);
        }
        if (p12 != null) {
            v0_2.bindString(12, p12);
        } else {
            v0_2.bindNull(12);
        }
        if (p13 != null) {
            v0_2.bindString(13, p13);
        } else {
            v0_2.bindNull(13);
        }
        this.__db.beginTransaction();
        try {
            Throwable v3_14 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendInformationUpdateInfo.release(v0_2);
            return v3_14;
        } catch (Throwable v3_15) {
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendInformationUpdateInfo.release(v0_2);
            throw v3_15;
        }
    }

    public int wechatFriendInformationUpdateRemark(String p3, String p4, String p5, String p6)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfWechatFriendInformationUpdateRemark.acquire();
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
            Throwable v3_4 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendInformationUpdateRemark.release(v0_2);
            return v3_4;
        } catch (Throwable v3_5) {
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendInformationUpdateRemark.release(v0_2);
            throw v3_5;
        }
    }

    public int wechatFriendInformationUpdateSalesProgress(String p3, String p4, String p5, String p6)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfWechatFriendInformationUpdateSalesProgress.acquire();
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
            Throwable v3_4 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendInformationUpdateSalesProgress.release(v0_2);
            return v3_4;
        } catch (Throwable v3_5) {
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendInformationUpdateSalesProgress.release(v0_2);
            throw v3_5;
        }
    }

    public int wechatFriendInformationUpdateSyncInfo(String p4, Integer p5, java.util.Date p6, String p7, String p8, String p9)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfWechatFriendInformationUpdateSyncInfo.acquire();
        if (p4 != null) {
            v0_2.bindString(1, p4);
        } else {
            v0_2.bindNull(1);
        }
        if (p5 != null) {
            v0_2.bindLong(2, ((long) p5.intValue()));
        } else {
            v0_2.bindNull(2);
        }
        Throwable v4_2 = this.__dataConverters.dateToTimestamp(p6);
        if (v4_2 != null) {
            v0_2.bindLong(3, v4_2.longValue());
        } else {
            v0_2.bindNull(3);
        }
        if (p7 != null) {
            v0_2.bindString(4, p7);
        } else {
            v0_2.bindNull(4);
        }
        if (p8 != null) {
            v0_2.bindString(5, p8);
        } else {
            v0_2.bindNull(5);
        }
        if (p9 != null) {
            v0_2.bindString(6, p9);
        } else {
            v0_2.bindNull(6);
        }
        this.__db.beginTransaction();
        try {
            Throwable v4_7 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendInformationUpdateSyncInfo.release(v0_2);
            return v4_7;
        } catch (Throwable v4_8) {
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendInformationUpdateSyncInfo.release(v0_2);
            throw v4_8;
        }
    }

    public int wechatFriendInformationUpdateWeWorkState(Integer p5, java.util.Date p6, String p7, String p8, String p9)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfWechatFriendInformationUpdateWeWorkState.acquire();
        if (p5 != null) {
            v0_2.bindLong(1, ((long) p5.intValue()));
        } else {
            v0_2.bindNull(1);
        }
        Throwable v5_2 = this.__dataConverters.dateToTimestamp(p6);
        if (v5_2 != null) {
            v0_2.bindLong(2, v5_2.longValue());
        } else {
            v0_2.bindNull(2);
        }
        if (p7 != null) {
            v0_2.bindString(3, p7);
        } else {
            v0_2.bindNull(3);
        }
        if (p8 != null) {
            v0_2.bindString(4, p8);
        } else {
            v0_2.bindNull(4);
        }
        if (p9 != null) {
            v0_2.bindString(5, p9);
        } else {
            v0_2.bindNull(5);
        }
        this.__db.beginTransaction();
        try {
            Throwable v5_7 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendInformationUpdateWeWorkState.release(v0_2);
            return v5_7;
        } catch (Throwable v5_8) {
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendInformationUpdateWeWorkState.release(v0_2);
            throw v5_8;
        }
    }

    public int wechatFriendSysInformationUpdateInfo(String p3, String p4, String p5, Integer p6, String p7, String p8, String p9, java.util.Date p10, String p11, String p12, String p13, Integer p14, String p15)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfWechatFriendSysInformationUpdateInfo.acquire();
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
        if (p5 != 0) {
            v0_2.bindString(3, p5);
        } else {
            v0_2.bindNull(3);
        }
        if (p6 != null) {
            v0_2.bindLong(4, ((long) p6.intValue()));
        } else {
            v0_2.bindNull(4);
        }
        if (p7 != null) {
            v0_2.bindString(5, p7);
        } else {
            v0_2.bindNull(5);
        }
        if (p8 != null) {
            v0_2.bindString(6, p8);
        } else {
            v0_2.bindNull(6);
        }
        if (p9 != null) {
            v0_2.bindString(7, p9);
        } else {
            v0_2.bindNull(7);
        }
        Throwable v3_7 = this.__dataConverters.dateToTimestamp(p10);
        if (v3_7 != null) {
            v0_2.bindLong(8, v3_7.longValue());
        } else {
            v0_2.bindNull(8);
        }
        if (p14 != null) {
            v0_2.bindLong(9, ((long) p14.intValue()));
        } else {
            v0_2.bindNull(9);
        }
        if (p15 != null) {
            v0_2.bindString(10, p15);
        } else {
            v0_2.bindNull(10);
        }
        if (p11 != null) {
            v0_2.bindString(11, p11);
        } else {
            v0_2.bindNull(11);
        }
        if (p12 != null) {
            v0_2.bindString(12, p12);
        } else {
            v0_2.bindNull(12);
        }
        if (p13 != null) {
            v0_2.bindString(13, p13);
        } else {
            v0_2.bindNull(13);
        }
        this.__db.beginTransaction();
        try {
            Throwable v3_14 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendSysInformationUpdateInfo.release(v0_2);
            return v3_14;
        } catch (Throwable v3_15) {
            this.__db.endTransaction();
            this.__preparedStmtOfWechatFriendSysInformationUpdateInfo.release(v0_2);
            throw v3_15;
        }
    }

    public androidx.lifecycle.LiveData wechatLabelInformationStatistics(String p4, String p5)
    {
        int v0_2 = androidx.room.RoomSQLiteQuery.acquire("SELECT ( SELECT count(*) FROM wechat_friend_label_table where userId=? and labelName=?)  as contactsCount ,(SELECT count(*)  FROM wechat_friend_information_table WHERE userId=? AND star==1 )as startFriend", 3);
        if (p4 != null) {
            v0_2.bindString(1, p4);
        } else {
            v0_2.bindNull(1);
        }
        if (p5 != null) {
            v0_2.bindString(2, p5);
        } else {
            v0_2.bindNull(2);
        }
        if (p4 != null) {
            v0_2.bindString(3, p4);
        } else {
            v0_2.bindNull(3);
        }
        return this.__db.getInvalidationTracker().createLiveData(new String[] {"wechat_friend_label_table", "wechat_friend_information_table"}), 0, new com.yunke.repository.db.dao.WechatFriendInformationDao_Impl$19(this, v0_2));
    }
}
