package com.yunke.repository.db.table;
public final class OpenMoreHostingSettingModel {
    private String appId;
    private int chooseAppIndex;
    private Long eachExecutionInterval;
    private String key;
    private long maximumDailyLimit;
    private java.util.Date nowDate;
    private long performRestrictionsEachTime;
    private java.util.List sendPeople;
    private String taskEntity;
    private java.util.Date taskExpirationTime;
    private String taskKey;
    private boolean taskStartType;
    private String taskType;
    private int toDayStartNumber;
    private long totalExecutionsTodayNumber;
    private Long updateTime;
    private String userId;

    public OpenMoreHostingSettingModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131071, 0);
        return;
    }

    public OpenMoreHostingSettingModel(String p3, String p4, String p5, String p6, String p7, java.util.List p8, Long p9, Long p10, long p11, long p13, long p15, java.util.Date p17, java.util.Date p18, int p19, int p20, String p21, boolean p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "taskType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "taskEntity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "appId");
        this.key = p3;
        this.taskKey = p4;
        this.userId = p5;
        this.taskType = p6;
        this.taskEntity = p7;
        this.sendPeople = p8;
        this.updateTime = p9;
        this.eachExecutionInterval = p10;
        this.performRestrictionsEachTime = p11;
        this.maximumDailyLimit = p13;
        this.totalExecutionsTodayNumber = p15;
        this.nowDate = p17;
        this.taskExpirationTime = p18;
        this.chooseAppIndex = p19;
        this.toDayStartNumber = p20;
        this.appId = p21;
        this.taskStartType = p22;
        return;
    }

    public synthetic OpenMoreHostingSettingModel(String p20, String p21, String p22, String p23, String p24, java.util.List p25, Long p26, Long p27, long p28, long p30, long p32, java.util.Date p34, java.util.Date p35, int p36, int p37, String p38, boolean p39, int p40, kotlin.jvm.internal.DefaultConstructorMarker p41)
    {
        int v1_1;
        String v2 = "";
        if ((p40 & 1) == 0) {
            v1_1 = p20;
        } else {
            v1_1 = "";
        }
        String v3_1;
        if ((p40 & 2) == 0) {
            v3_1 = p21;
        } else {
            v3_1 = "";
        }
        String v4_1;
        if ((p40 & 4) == 0) {
            v4_1 = p22;
        } else {
            v4_1 = "";
        }
        String v5_1;
        if ((p40 & 8) == 0) {
            v5_1 = p23;
        } else {
            v5_1 = "";
        }
        String v6_1;
        if ((p40 & 16) == 0) {
            v6_1 = p24;
        } else {
            v6_1 = "";
        }
        java.util.List v7_1;
        if ((p40 & 32) == 0) {
            v7_1 = p25;
        } else {
            v7_1 = 0;
        }
        Long v9_1;
        if ((p40 & 64) == 0) {
            v9_1 = p26;
        } else {
            v9_1 = 0;
        }
        Long v10_1;
        if ((p40 & 128) == 0) {
            v10_1 = p27;
        } else {
            v10_1 = 0;
        }
        long v11_1;
        if ((p40 & 256) == 0) {
            v11_1 = p28;
        } else {
            v11_1 = 9;
        }
        long v13_1;
        if ((p40 & 512) == 0) {
            v13_1 = p30;
        } else {
            v13_1 = 30;
        }
        long v15_1;
        if ((p40 & 1024) == 0) {
            v15_1 = p32;
        } else {
            v15_1 = 0;
        }
        java.util.Date v8_1;
        if ((p40 & 2048) == 0) {
            v8_1 = p34;
        } else {
            v8_1 = 0;
        }
        int v1_3;
        if ((p40 & 4096) == 0) {
            v1_3 = p35;
        } else {
            v1_3 = 0;
        }
        int v1_5;
        if ((p40 & 8192) == 0) {
            v1_5 = p36;
        } else {
            v1_5 = 0;
        }
        int v1_7;
        if ((p40 & 16384) == 0) {
            v1_7 = p37;
        } else {
            v1_7 = 0;
        }
        if ((p40 & 32768) == 0) {
            v2 = p38;
        }
        boolean v40_1;
        if ((p40 & 65536) == 0) {
            v40_1 = p39;
        } else {
            v40_1 = 0;
        }
        this(v1_1, v3_1, v4_1, v5_1, v6_1, v7_1, v9_1, v10_1, v11_1, v13_1, v15_1, v8_1, v1_3, v1_5, v1_7, v2, v40_1);
        return;
    }

    public static synthetic com.yunke.repository.db.table.OpenMoreHostingSettingModel copy$default(com.yunke.repository.db.table.OpenMoreHostingSettingModel p17, String p18, String p19, String p20, String p21, String p22, java.util.List p23, Long p24, Long p25, long p26, long p28, long p30, java.util.Date p32, java.util.Date p33, int p34, int p35, String p36, boolean p37, int p38, Object p39)
    {
        int v2_1;
        if ((p38 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.key;
        }
        String v3_1;
        if ((p38 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.taskKey;
        }
        String v4_1;
        if ((p38 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.userId;
        }
        String v5_1;
        if ((p38 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.taskType;
        }
        String v6_1;
        if ((p38 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.taskEntity;
        }
        java.util.List v7_1;
        if ((p38 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.sendPeople;
        }
        Long v8_1;
        if ((p38 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.updateTime;
        }
        Long v9_1;
        if ((p38 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.eachExecutionInterval;
        }
        long v10_1;
        if ((p38 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.performRestrictionsEachTime;
        }
        long v12_1;
        if ((p38 & 512) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.maximumDailyLimit;
        }
        long v14_1;
        if ((p38 & 1024) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.totalExecutionsTodayNumber;
        }
        int v2_3;
        if ((p38 & 2048) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.nowDate;
        }
        int v2_5;
        if ((p38 & 4096) == 0) {
            v2_5 = p33;
        } else {
            v2_5 = p17.taskExpirationTime;
        }
        int v2_7;
        if ((p38 & 8192) == 0) {
            v2_7 = p34;
        } else {
            v2_7 = p17.chooseAppIndex;
        }
        int v2_9;
        if ((p38 & 16384) == 0) {
            v2_9 = p35;
        } else {
            v2_9 = p17.toDayStartNumber;
        }
        boolean v1_1;
        if ((p38 & 32768) == 0) {
            v1_1 = p36;
        } else {
            v1_1 = p17.appId;
        }
        String v38_1;
        boolean v37_1;
        if ((p38 & 65536) == 0) {
            v38_1 = p37;
            v37_1 = v1_1;
        } else {
            v37_1 = v1_1;
            v38_1 = p17.taskStartType;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v12_1, v14_1, v2_3, v2_5, v2_7, v2_9, v37_1, v38_1);
    }

    public final String component1()
    {
        return this.key;
    }

    public final long component10()
    {
        return this.maximumDailyLimit;
    }

    public final long component11()
    {
        return this.totalExecutionsTodayNumber;
    }

    public final java.util.Date component12()
    {
        return this.nowDate;
    }

    public final java.util.Date component13()
    {
        return this.taskExpirationTime;
    }

    public final int component14()
    {
        return this.chooseAppIndex;
    }

    public final int component15()
    {
        return this.toDayStartNumber;
    }

    public final String component16()
    {
        return this.appId;
    }

    public final boolean component17()
    {
        return this.taskStartType;
    }

    public final String component2()
    {
        return this.taskKey;
    }

    public final String component3()
    {
        return this.userId;
    }

    public final String component4()
    {
        return this.taskType;
    }

    public final String component5()
    {
        return this.taskEntity;
    }

    public final java.util.List component6()
    {
        return this.sendPeople;
    }

    public final Long component7()
    {
        return this.updateTime;
    }

    public final Long component8()
    {
        return this.eachExecutionInterval;
    }

    public final long component9()
    {
        return this.performRestrictionsEachTime;
    }

    public final com.yunke.repository.db.table.OpenMoreHostingSettingModel copy(String p23, String p24, String p25, String p26, String p27, java.util.List p28, Long p29, Long p30, long p31, long p33, long p35, java.util.Date p37, java.util.Date p38, int p39, int p40, String p41, boolean p42)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "taskType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "taskEntity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p41, "appId");
        return new com.yunke.repository.db.table.OpenMoreHostingSettingModel(p23, p24, p25, p26, p27, p28, p29, p30, p31, p33, p35, p37, p38, p39, p40, p41, p42);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.repository.db.table.OpenMoreHostingSettingModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.key, ((com.yunke.repository.db.table.OpenMoreHostingSettingModel) p8).key)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskKey, ((com.yunke.repository.db.table.OpenMoreHostingSettingModel) p8).taskKey)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.repository.db.table.OpenMoreHostingSettingModel) p8).userId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskType, ((com.yunke.repository.db.table.OpenMoreHostingSettingModel) p8).taskType)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskEntity, ((com.yunke.repository.db.table.OpenMoreHostingSettingModel) p8).taskEntity)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.sendPeople, ((com.yunke.repository.db.table.OpenMoreHostingSettingModel) p8).sendPeople)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.repository.db.table.OpenMoreHostingSettingModel) p8).updateTime)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.eachExecutionInterval, ((com.yunke.repository.db.table.OpenMoreHostingSettingModel) p8).eachExecutionInterval)) {
                                                if (this.performRestrictionsEachTime == ((com.yunke.repository.db.table.OpenMoreHostingSettingModel) p8).performRestrictionsEachTime) {
                                                    if (this.maximumDailyLimit == ((com.yunke.repository.db.table.OpenMoreHostingSettingModel) p8).maximumDailyLimit) {
                                                        if (this.totalExecutionsTodayNumber == ((com.yunke.repository.db.table.OpenMoreHostingSettingModel) p8).totalExecutionsTodayNumber) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.nowDate, ((com.yunke.repository.db.table.OpenMoreHostingSettingModel) p8).nowDate)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskExpirationTime, ((com.yunke.repository.db.table.OpenMoreHostingSettingModel) p8).taskExpirationTime)) {
                                                                    if (this.chooseAppIndex == ((com.yunke.repository.db.table.OpenMoreHostingSettingModel) p8).chooseAppIndex) {
                                                                        if (this.toDayStartNumber == ((com.yunke.repository.db.table.OpenMoreHostingSettingModel) p8).toDayStartNumber) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.appId, ((com.yunke.repository.db.table.OpenMoreHostingSettingModel) p8).appId)) {
                                                                                if (this.taskStartType == ((com.yunke.repository.db.table.OpenMoreHostingSettingModel) p8).taskStartType) {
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
            return 1;
        }
    }

    public final String getAppId()
    {
        return this.appId;
    }

    public final int getChooseAppIndex()
    {
        return this.chooseAppIndex;
    }

    public final Long getEachExecutionInterval()
    {
        return this.eachExecutionInterval;
    }

    public final String getKey()
    {
        return this.key;
    }

    public final long getMaximumDailyLimit()
    {
        return this.maximumDailyLimit;
    }

    public final java.util.Date getNowDate()
    {
        return this.nowDate;
    }

    public final long getPerformRestrictionsEachTime()
    {
        return this.performRestrictionsEachTime;
    }

    public final java.util.List getSendPeople()
    {
        return this.sendPeople;
    }

    public final String getTaskEntity()
    {
        return this.taskEntity;
    }

    public final java.util.Date getTaskExpirationTime()
    {
        return this.taskExpirationTime;
    }

    public final String getTaskKey()
    {
        return this.taskKey;
    }

    public final boolean getTaskStartType()
    {
        return this.taskStartType;
    }

    public final String getTaskType()
    {
        return this.taskType;
    }

    public final int getToDayStartNumber()
    {
        return this.toDayStartNumber;
    }

    public final long getTotalExecutionsTodayNumber()
    {
        return this.totalExecutionsTodayNumber;
    }

    public final Long getUpdateTime()
    {
        return this.updateTime;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public int hashCode()
    {
        int v1_6;
        int v0_7 = (((((((((this.key.hashCode() * 31) + this.taskKey.hashCode()) * 31) + this.userId.hashCode()) * 31) + this.taskType.hashCode()) * 31) + this.taskEntity.hashCode()) * 31);
        int v1_5 = this.sendPeople;
        int v2 = 0;
        if (v1_5 != 0) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        int v1_8;
        int v0_10 = ((v0_7 + v1_6) * 31);
        int v1_7 = this.updateTime;
        if (v1_7 != 0) {
            v1_8 = v1_7.hashCode();
        } else {
            v1_8 = 0;
        }
        int v1_11;
        int v0_12 = ((v0_10 + v1_8) * 31);
        int v1_9 = this.eachExecutionInterval;
        if (v1_9 != 0) {
            v1_11 = v1_9.hashCode();
        } else {
            v1_11 = 0;
        }
        int v1_17;
        int v0_20 = ((((((((v0_12 + v1_11) * 31) + Long.hashCode(this.performRestrictionsEachTime)) * 31) + Long.hashCode(this.maximumDailyLimit)) * 31) + Long.hashCode(this.totalExecutionsTodayNumber)) * 31);
        int v1_16 = this.nowDate;
        if (v1_16 != 0) {
            v1_17 = v1_16.hashCode();
        } else {
            v1_17 = 0;
        }
        int v0_22 = ((v0_20 + v1_17) * 31);
        int v1_18 = this.taskExpirationTime;
        if (v1_18 != 0) {
            v2 = v1_18.hashCode();
        }
        int v0_31 = (((((((v0_22 + v2) * 31) + Integer.hashCode(this.chooseAppIndex)) * 31) + Integer.hashCode(this.toDayStartNumber)) * 31) + this.appId.hashCode());
        int v1_25 = this.taskStartType;
        if (v1_25 != 0) {
            v1_25 = 1;
        }
        return ((v0_31 * 31) + v1_25);
    }

    public final void setAppId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.appId = p2;
        return;
    }

    public final void setChooseAppIndex(int p1)
    {
        this.chooseAppIndex = p1;
        return;
    }

    public final void setEachExecutionInterval(Long p1)
    {
        this.eachExecutionInterval = p1;
        return;
    }

    public final void setKey(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.key = p2;
        return;
    }

    public final void setMaximumDailyLimit(long p1)
    {
        this.maximumDailyLimit = p1;
        return;
    }

    public final void setNowDate(java.util.Date p1)
    {
        this.nowDate = p1;
        return;
    }

    public final void setPerformRestrictionsEachTime(long p1)
    {
        this.performRestrictionsEachTime = p1;
        return;
    }

    public final void setSendPeople(java.util.List p1)
    {
        this.sendPeople = p1;
        return;
    }

    public final void setTaskEntity(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskEntity = p2;
        return;
    }

    public final void setTaskExpirationTime(java.util.Date p1)
    {
        this.taskExpirationTime = p1;
        return;
    }

    public final void setTaskKey(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskKey = p2;
        return;
    }

    public final void setTaskStartType(boolean p1)
    {
        this.taskStartType = p1;
        return;
    }

    public final void setTaskType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskType = p2;
        return;
    }

    public final void setToDayStartNumber(int p1)
    {
        this.toDayStartNumber = p1;
        return;
    }

    public final void setTotalExecutionsTodayNumber(long p1)
    {
        this.totalExecutionsTodayNumber = p1;
        return;
    }

    public final void setUpdateTime(Long p1)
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
        String v1_0 = this.key;
        String v2 = this.taskKey;
        String v3 = this.userId;
        String v4 = this.taskType;
        String v5 = this.taskEntity;
        java.util.List v6 = this.sendPeople;
        Long v7 = this.updateTime;
        Long v8 = this.eachExecutionInterval;
        long v9 = this.performRestrictionsEachTime;
        long v11 = this.maximumDailyLimit;
        long v13 = this.totalExecutionsTodayNumber;
        java.util.Date v16 = this.nowDate;
        java.util.Date v17 = this.taskExpirationTime;
        int v18 = this.chooseAppIndex;
        int v19 = this.toDayStartNumber;
        String v20 = this.appId;
        String v15_5 = this.taskStartType;
        String v0_2 = new StringBuilder();
        boolean v21 = v15_5;
        v0_2.append("OpenMoreHostingSettingModel(key=");
        v0_2.append(v1_0);
        v0_2.append(", taskKey=");
        v0_2.append(v2);
        v0_2.append(", userId=");
        v0_2.append(v3);
        v0_2.append(", taskType=");
        v0_2.append(v4);
        v0_2.append(", taskEntity=");
        v0_2.append(v5);
        v0_2.append(", sendPeople=");
        v0_2.append(v6);
        v0_2.append(", updateTime=");
        v0_2.append(v7);
        v0_2.append(", eachExecutionInterval=");
        v0_2.append(v8);
        v0_2.append(", performRestrictionsEachTime=");
        v0_2.append(v9);
        v0_2.append(", maximumDailyLimit=");
        v0_2.append(v11);
        v0_2.append(", totalExecutionsTodayNumber=");
        v0_2.append(v13);
        v0_2.append(", nowDate=");
        v0_2.append(v16);
        v0_2.append(", taskExpirationTime=");
        v0_2.append(v17);
        v0_2.append(", chooseAppIndex=");
        v0_2.append(v18);
        v0_2.append(", toDayStartNumber=");
        v0_2.append(v19);
        v0_2.append(", appId=");
        v0_2.append(v20);
        v0_2.append(", taskStartType=");
        v0_2.append(v21);
        v0_2.append(")");
        return v0_2.toString();
    }
}
