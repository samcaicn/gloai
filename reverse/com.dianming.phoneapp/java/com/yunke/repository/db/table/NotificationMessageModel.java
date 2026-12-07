package com.yunke.repository.db.table;
public final class NotificationMessageModel {
    private final String compositeKey;
    private final long createTime;
    private final int exceptionType;
    private int failCount;
    private final String groupName;
    private final int id;
    private final boolean isCloneApp;
    private final String messageContent;
    private final int messageType;
    private final int notificationId;
    private final long notificationPostTime;
    private final int notificationUserId;
    private final String originalNotificationKey;
    private final String packageName;
    private final long receiveTime;
    private final String remark;
    private int saveState;
    private String senderName;
    private long updateTime;
    private final String userHandle;
    private String userId;
    private final int wechatInstanceNumber;

    public NotificationMessageModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194303, 0);
        return;
    }

    public NotificationMessageModel(int p2, String p3, String p4, String p5, int p6, int p7, String p8, String p9, String p10, int p11, int p12, String p13, long p14, long p16, boolean p18, String p19, int p20, String p21, long p22, long p24, int p26, int p27)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "senderName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "messageContent");
        this.id = p2;
        this.userId = p3;
        this.senderName = p4;
        this.messageContent = p5;
        this.notificationUserId = p6;
        this.wechatInstanceNumber = p7;
        this.compositeKey = p8;
        this.packageName = p9;
        this.originalNotificationKey = p10;
        this.messageType = p11;
        this.exceptionType = p12;
        this.groupName = p13;
        this.receiveTime = p14;
        this.notificationPostTime = p16;
        this.isCloneApp = p18;
        this.userHandle = p19;
        this.notificationId = p20;
        this.remark = p21;
        this.createTime = p22;
        this.updateTime = p24;
        this.failCount = p26;
        this.saveState = p27;
        return;
    }

    public synthetic NotificationMessageModel(int p29, String p30, String p31, String p32, int p33, int p34, String p35, String p36, String p37, int p38, int p39, String p40, long p41, long p43, boolean p45, String p46, int p47, String p48, long p49, long p51, int p53, int p54, int p55, kotlin.jvm.internal.DefaultConstructorMarker p56)
    {
        int v1_1;
        if ((p55 & 1) == 0) {
            v1_1 = p29;
        } else {
            v1_1 = 0;
        }
        String v3_1;
        String v4 = "";
        if ((p55 & 2) == 0) {
            v3_1 = p30;
        } else {
            v3_1 = "";
        }
        String v5_1;
        if ((p55 & 4) == 0) {
            v5_1 = p31;
        } else {
            v5_1 = "";
        }
        if ((p55 & 8) == 0) {
            v4 = p32;
        }
        int v6_2;
        if ((p55 & 16) == 0) {
            v6_2 = p33;
        } else {
            v6_2 = 0;
        }
        int v7_1;
        if ((p55 & 32) == 0) {
            v7_1 = p34;
        } else {
            v7_1 = 1;
        }
        String v9_1;
        String v10 = 0;
        if ((p55 & 64) == 0) {
            v9_1 = p35;
        } else {
            v9_1 = 0;
        }
        String v11_1;
        if ((p55 & 128) == 0) {
            v11_1 = p36;
        } else {
            v11_1 = 0;
        }
        String v12_1;
        if ((p55 & 256) == 0) {
            v12_1 = p37;
        } else {
            v12_1 = 0;
        }
        int v13_1;
        if ((p55 & 512) == 0) {
            v13_1 = p38;
        } else {
            v13_1 = 1;
        }
        int v14_1;
        if ((p55 & 1024) == 0) {
            v14_1 = p39;
        } else {
            v14_1 = 0;
        }
        String v15_1;
        if ((p55 & 2048) == 0) {
            v15_1 = p40;
        } else {
            v15_1 = 0;
        }
        long v16;
        if ((p55 & 4096) == 0) {
            v16 = p41;
        } else {
            v16 = System.currentTimeMillis();
        }
        long v18;
        if ((p55 & 8192) == 0) {
            v18 = p43;
        } else {
            v18 = 0;
        }
        boolean v2_3;
        if ((p55 & 16384) == 0) {
            v2_3 = p45;
        } else {
            v2_3 = 0;
        }
        String v20_2;
        if ((p55 & 32768) == 0) {
            v20_2 = p46;
        } else {
            v20_2 = 0;
        }
        int v21_2;
        if ((p55 & 65536) == 0) {
            v21_2 = p47;
        } else {
            v21_2 = 0;
        }
        if ((p55 & 131072) == 0) {
            v10 = p48;
        }
        long v22_4;
        if ((p55 & 262144) == 0) {
            v22_4 = p49;
        } else {
            v22_4 = System.currentTimeMillis();
        }
        long v24_2;
        if ((p55 & 524288) == 0) {
            v24_2 = p51;
        } else {
            v24_2 = System.currentTimeMillis();
        }
        int v26_2;
        if ((p55 & 1048576) == 0) {
            v26_2 = p53;
        } else {
            v26_2 = 0;
        }
        int v55_1;
        if ((p55 & 2097152) == 0) {
            v55_1 = p54;
        } else {
            v55_1 = 1;
        }
        this(v1_1, v3_1, v5_1, v4, v6_2, v7_1, v9_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16, v18, v2_3, v20_2, v21_2, v10, v22_4, v24_2, v26_2, v55_1);
        return;
    }

    public static synthetic com.yunke.repository.db.table.NotificationMessageModel copy$default(com.yunke.repository.db.table.NotificationMessageModel p17, int p18, String p19, String p20, String p21, int p22, int p23, String p24, String p25, String p26, int p27, int p28, String p29, long p30, long p32, boolean p34, String p35, int p36, String p37, long p38, long p40, int p42, int p43, int p44, Object p45)
    {
        int v2_4;
        if ((p44 & 1) == 0) {
            v2_4 = p18;
        } else {
            v2_4 = p17.id;
        }
        String v3_4;
        if ((p44 & 2) == 0) {
            v3_4 = p19;
        } else {
            v3_4 = p17.userId;
        }
        String v4_1;
        if ((p44 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.senderName;
        }
        String v5_1;
        if ((p44 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.messageContent;
        }
        int v6_1;
        if ((p44 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.notificationUserId;
        }
        int v7_1;
        if ((p44 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.wechatInstanceNumber;
        }
        String v8_1;
        if ((p44 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.compositeKey;
        }
        String v9_1;
        if ((p44 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.packageName;
        }
        String v10_1;
        if ((p44 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.originalNotificationKey;
        }
        int v11_1;
        if ((p44 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.messageType;
        }
        int v12_1;
        if ((p44 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.exceptionType;
        }
        String v13_1;
        if ((p44 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.groupName;
        }
        long v14_1;
        if ((p44 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.receiveTime;
        }
        int v2_6;
        if ((p44 & 8192) == 0) {
            v2_6 = p32;
        } else {
            v2_6 = p17.notificationPostTime;
        }
        int v2_8;
        if ((p44 & 16384) == 0) {
            v2_8 = p34;
        } else {
            v2_8 = p17.isCloneApp;
        }
        String v3_3;
        if ((32768 & p44) == 0) {
            v3_3 = p35;
        } else {
            v3_3 = p17.userHandle;
        }
        int v1_1;
        if ((p44 & 65536) == 0) {
            v1_1 = p36;
        } else {
            v1_1 = p17.notificationId;
        }
        int v1_2;
        if ((p44 & 131072) == 0) {
            v1_2 = p37;
        } else {
            v1_2 = p17.remark;
        }
        int v1_3;
        if ((p44 & 262144) == 0) {
            v1_3 = p38;
        } else {
            v1_3 = p17.createTime;
        }
        int v1_4;
        if ((p44 & 524288) == 0) {
            v1_4 = p40;
        } else {
            v1_4 = p17.updateTime;
        }
        int v1_5;
        if ((p44 & 1048576) == 0) {
            v1_5 = p42;
        } else {
            v1_5 = p17.failCount;
        }
        int v44_1;
        if ((p44 & 2097152) == 0) {
            v44_1 = p43;
        } else {
            v44_1 = p17.saveState;
        }
        return p17.copy(v2_4, v3_4, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v2_6, v2_8, v3_3, v1_1, v1_2, v1_3, v1_4, v1_5, v44_1);
    }

    public final int component1()
    {
        return this.id;
    }

    public final int component10()
    {
        return this.messageType;
    }

    public final int component11()
    {
        return this.exceptionType;
    }

    public final String component12()
    {
        return this.groupName;
    }

    public final long component13()
    {
        return this.receiveTime;
    }

    public final long component14()
    {
        return this.notificationPostTime;
    }

    public final boolean component15()
    {
        return this.isCloneApp;
    }

    public final String component16()
    {
        return this.userHandle;
    }

    public final int component17()
    {
        return this.notificationId;
    }

    public final String component18()
    {
        return this.remark;
    }

    public final long component19()
    {
        return this.createTime;
    }

    public final String component2()
    {
        return this.userId;
    }

    public final long component20()
    {
        return this.updateTime;
    }

    public final int component21()
    {
        return this.failCount;
    }

    public final int component22()
    {
        return this.saveState;
    }

    public final String component3()
    {
        return this.senderName;
    }

    public final String component4()
    {
        return this.messageContent;
    }

    public final int component5()
    {
        return this.notificationUserId;
    }

    public final int component6()
    {
        return this.wechatInstanceNumber;
    }

    public final String component7()
    {
        return this.compositeKey;
    }

    public final String component8()
    {
        return this.packageName;
    }

    public final String component9()
    {
        return this.originalNotificationKey;
    }

    public final com.yunke.repository.db.table.NotificationMessageModel copy(int p29, String p30, String p31, String p32, int p33, int p34, String p35, String p36, String p37, int p38, int p39, String p40, long p41, long p43, boolean p45, String p46, int p47, String p48, long p49, long p51, int p53, int p54)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "senderName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "messageContent");
        return new com.yunke.repository.db.table.NotificationMessageModel(p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, p43, p45, p46, p47, p48, p49, p51, p53, p54);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.repository.db.table.NotificationMessageModel)) {
                if (this.id == ((com.yunke.repository.db.table.NotificationMessageModel) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.repository.db.table.NotificationMessageModel) p8).userId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.senderName, ((com.yunke.repository.db.table.NotificationMessageModel) p8).senderName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.messageContent, ((com.yunke.repository.db.table.NotificationMessageModel) p8).messageContent)) {
                                if (this.notificationUserId == ((com.yunke.repository.db.table.NotificationMessageModel) p8).notificationUserId) {
                                    if (this.wechatInstanceNumber == ((com.yunke.repository.db.table.NotificationMessageModel) p8).wechatInstanceNumber) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.compositeKey, ((com.yunke.repository.db.table.NotificationMessageModel) p8).compositeKey)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.packageName, ((com.yunke.repository.db.table.NotificationMessageModel) p8).packageName)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.originalNotificationKey, ((com.yunke.repository.db.table.NotificationMessageModel) p8).originalNotificationKey)) {
                                                    if (this.messageType == ((com.yunke.repository.db.table.NotificationMessageModel) p8).messageType) {
                                                        if (this.exceptionType == ((com.yunke.repository.db.table.NotificationMessageModel) p8).exceptionType) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupName, ((com.yunke.repository.db.table.NotificationMessageModel) p8).groupName)) {
                                                                if (this.receiveTime == ((com.yunke.repository.db.table.NotificationMessageModel) p8).receiveTime) {
                                                                    if (this.notificationPostTime == ((com.yunke.repository.db.table.NotificationMessageModel) p8).notificationPostTime) {
                                                                        if (this.isCloneApp == ((com.yunke.repository.db.table.NotificationMessageModel) p8).isCloneApp) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.userHandle, ((com.yunke.repository.db.table.NotificationMessageModel) p8).userHandle)) {
                                                                                if (this.notificationId == ((com.yunke.repository.db.table.NotificationMessageModel) p8).notificationId) {
                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.remark, ((com.yunke.repository.db.table.NotificationMessageModel) p8).remark)) {
                                                                                        if (this.createTime == ((com.yunke.repository.db.table.NotificationMessageModel) p8).createTime) {
                                                                                            if (this.updateTime == ((com.yunke.repository.db.table.NotificationMessageModel) p8).updateTime) {
                                                                                                if (this.failCount == ((com.yunke.repository.db.table.NotificationMessageModel) p8).failCount) {
                                                                                                    if (this.saveState == ((com.yunke.repository.db.table.NotificationMessageModel) p8).saveState) {
                                                                                                        return 1;
                                                                                                    } else {
                                                                                                        return 0;
                                                                                                    }
                                                                                                } else {
                                                                                                    return 0;
                                                                                                }
                                                                                            } else {
                                                                                                return 0;
                                                                                            }
                                                                                        } else {
                                                                                            return 0;
                                                                                        }
                                                                                    } else {
                                                                                        return 0;
                                                                                    }
                                                                                } else {
                                                                                    return 0;
                                                                                }
                                                                            } else {
                                                                                return 0;
                                                                            }
                                                                        } else {
                                                                            return 0;
                                                                        }
                                                                    } else {
                                                                        return 0;
                                                                    }
                                                                } else {
                                                                    return 0;
                                                                }
                                                            } else {
                                                                return 0;
                                                            }
                                                        } else {
                                                            return 0;
                                                        }
                                                    } else {
                                                        return 0;
                                                    }
                                                } else {
                                                    return 0;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getCompositeKey()
    {
        return this.compositeKey;
    }

    public final long getCreateTime()
    {
        return this.createTime;
    }

    public final int getExceptionType()
    {
        return this.exceptionType;
    }

    public final int getFailCount()
    {
        return this.failCount;
    }

    public final String getGroupName()
    {
        return this.groupName;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getMessageContent()
    {
        return this.messageContent;
    }

    public final int getMessageType()
    {
        return this.messageType;
    }

    public final int getNotificationId()
    {
        return this.notificationId;
    }

    public final long getNotificationPostTime()
    {
        return this.notificationPostTime;
    }

    public final int getNotificationUserId()
    {
        return this.notificationUserId;
    }

    public final String getOriginalNotificationKey()
    {
        return this.originalNotificationKey;
    }

    public final String getPackageName()
    {
        return this.packageName;
    }

    public final long getReceiveTime()
    {
        return this.receiveTime;
    }

    public final String getRemark()
    {
        return this.remark;
    }

    public final int getSaveState()
    {
        return this.saveState;
    }

    public final String getSenderName()
    {
        return this.senderName;
    }

    public final long getUpdateTime()
    {
        return this.updateTime;
    }

    public final String getUserHandle()
    {
        return this.userHandle;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final int getWechatInstanceNumber()
    {
        return this.wechatInstanceNumber;
    }

    public int hashCode()
    {
        int v1_16;
        int v0_17 = (((((((((((Integer.hashCode(this.id) * 31) + this.userId.hashCode()) * 31) + this.senderName.hashCode()) * 31) + this.messageContent.hashCode()) * 31) + Integer.hashCode(this.notificationUserId)) * 31) + Integer.hashCode(this.wechatInstanceNumber)) * 31);
        int v1_15 = this.compositeKey;
        int v2 = 0;
        if (v1_15 != 0) {
            v1_16 = v1_15.hashCode();
        } else {
            v1_16 = 0;
        }
        int v1_19;
        int v0_20 = ((v0_17 + v1_16) * 31);
        int v1_17 = this.packageName;
        if (v1_17 != 0) {
            v1_19 = v1_17.hashCode();
        } else {
            v1_19 = 0;
        }
        int v1_21;
        int v0_22 = ((v0_20 + v1_19) * 31);
        int v1_20 = this.originalNotificationKey;
        if (v1_20 != 0) {
            v1_21 = v1_20.hashCode();
        } else {
            v1_21 = 0;
        }
        int v1_28;
        int v0_28 = ((((((v0_22 + v1_21) * 31) + Integer.hashCode(this.messageType)) * 31) + Integer.hashCode(this.exceptionType)) * 31);
        int v1_27 = this.groupName;
        if (v1_27 != 0) {
            v1_28 = v1_27.hashCode();
        } else {
            v1_28 = 0;
        }
        int v0_34 = (((((v0_28 + v1_28) * 31) + Long.hashCode(this.receiveTime)) * 31) + Long.hashCode(this.notificationPostTime));
        int v1_31 = this.isCloneApp;
        if (v1_31 != 0) {
            v1_31 = 1;
        }
        int v1_33;
        int v0_38 = (((v0_34 * 31) + v1_31) * 31);
        int v1_32 = this.userHandle;
        if (v1_32 != 0) {
            v1_33 = v1_32.hashCode();
        } else {
            v1_33 = 0;
        }
        int v0_42 = ((((v0_38 + v1_33) * 31) + Integer.hashCode(this.notificationId)) * 31);
        int v1_37 = this.remark;
        if (v1_37 != 0) {
            v2 = v1_37.hashCode();
        }
        return (((((((((v0_42 + v2) * 31) + Long.hashCode(this.createTime)) * 31) + Long.hashCode(this.updateTime)) * 31) + Integer.hashCode(this.failCount)) * 31) + Integer.hashCode(this.saveState));
    }

    public final boolean isCloneApp()
    {
        return this.isCloneApp;
    }

    public final void setFailCount(int p1)
    {
        this.failCount = p1;
        return;
    }

    public final void setSaveState(int p1)
    {
        this.saveState = p1;
        return;
    }

    public final void setSenderName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.senderName = p2;
        return;
    }

    public final void setUpdateTime(long p1)
    {
        this.updateTime = p1;
        return;
    }

    public final void setUserId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.userId = p2;
        return;
    }

    public String toString()
    {
        String v1_0 = this.id;
        String v2 = this.userId;
        String v3 = this.senderName;
        String v4 = this.messageContent;
        int v5 = this.notificationUserId;
        int v6 = this.wechatInstanceNumber;
        String v7 = this.compositeKey;
        String v8 = this.packageName;
        String v9 = this.originalNotificationKey;
        int v10 = this.messageType;
        int v11 = this.exceptionType;
        String v12 = this.groupName;
        long v17 = this.receiveTime;
        boolean v16 = this.isCloneApp;
        String v19 = this.userHandle;
        int v20 = this.notificationId;
        String v15_4 = this.remark;
        long v21 = this.notificationPostTime;
        long v23 = this.createTime;
        long v25 = this.updateTime;
        int v13_4 = this.failCount;
        String v14_0 = this.saveState;
        String v0_3 = new StringBuilder();
        int v27 = v14_0;
        v0_3.append("NotificationMessageModel(id=");
        v0_3.append(v1_0);
        v0_3.append(", userId=");
        v0_3.append(v2);
        v0_3.append(", senderName=");
        v0_3.append(v3);
        v0_3.append(", messageContent=");
        v0_3.append(v4);
        v0_3.append(", notificationUserId=");
        v0_3.append(v5);
        v0_3.append(", wechatInstanceNumber=");
        v0_3.append(v6);
        v0_3.append(", compositeKey=");
        v0_3.append(v7);
        v0_3.append(", packageName=");
        v0_3.append(v8);
        v0_3.append(", originalNotificationKey=");
        v0_3.append(v9);
        v0_3.append(", messageType=");
        v0_3.append(v10);
        v0_3.append(", exceptionType=");
        v0_3.append(v11);
        v0_3.append(", groupName=");
        v0_3.append(v12);
        v0_3.append(", receiveTime=");
        v0_3.append(v17);
        v0_3.append(", notificationPostTime=");
        v0_3.append(v21);
        v0_3.append(", isCloneApp=");
        v0_3.append(v16);
        v0_3.append(", userHandle=");
        v0_3.append(v19);
        v0_3.append(", notificationId=");
        v0_3.append(v20);
        v0_3.append(", remark=");
        v0_3.append(v15_4);
        v0_3.append(", createTime=");
        v0_3.append(v23);
        v0_3.append(", updateTime=");
        v0_3.append(v25);
        v0_3.append(", failCount=");
        v0_3.append(v13_4);
        v0_3.append(", saveState=");
        v0_3.append(v27);
        v0_3.append(")");
        return v0_3.toString();
    }
}
