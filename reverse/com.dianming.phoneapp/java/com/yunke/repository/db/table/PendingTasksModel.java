package com.yunke.repository.db.table;
public final class PendingTasksModel {
    private int executeCount;
    private int failCount;
    private String isCondition;
    private boolean isGetComment;
    private java.util.List sendPeople;
    private java.util.Date superiorLimitTime;
    private String taskEntity;
    private String taskKey;
    private String taskName;
    private String taskStatus;
    private String taskType;
    private String taskTypeQ;
    private java.util.Date updateTime;
    private String userId;
    private String wechatId;

    public PendingTasksModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
        return;
    }

    public PendingTasksModel(String p3, String p4, String p5, String p6, String p7, java.util.List p8, java.util.Date p9, String p10, String p11, String p12, int p13, int p14, java.util.Date p15, boolean p16, String p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "taskType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "taskName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "taskEntity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "wechatId");
        this.taskKey = p3;
        this.userId = p4;
        this.taskType = p5;
        this.taskName = p6;
        this.taskEntity = p7;
        this.sendPeople = p8;
        this.updateTime = p9;
        this.taskStatus = p10;
        this.isCondition = p11;
        this.taskTypeQ = p12;
        this.failCount = p13;
        this.executeCount = p14;
        this.superiorLimitTime = p15;
        this.isGetComment = p16;
        this.wechatId = p17;
        return;
    }

    public synthetic PendingTasksModel(String p17, String p18, String p19, String p20, String p21, java.util.List p22, java.util.Date p23, String p24, String p25, String p26, int p27, int p28, java.util.Date p29, boolean p30, String p31, int p32, kotlin.jvm.internal.DefaultConstructorMarker p33)
    {
        String v1_1;
        if ((p32 & 1) == 0) {
            v1_1 = p17;
        } else {
            v1_1 = "";
        }
        String v3_1;
        if ((p32 & 2) == 0) {
            v3_1 = p18;
        } else {
            v3_1 = "";
        }
        String v4_1;
        if ((p32 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = "";
        }
        String v5_1;
        if ((p32 & 8) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = "";
        }
        String v6_1;
        if ((p32 & 16) == 0) {
            v6_1 = p21;
        } else {
            v6_1 = "";
        }
        java.util.List v7_1;
        if ((p32 & 32) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = 0;
        }
        java.util.Date v9_1;
        if ((p32 & 64) == 0) {
            v9_1 = p23;
        } else {
            v9_1 = 0;
        }
        String v10_1;
        if ((p32 & 128) == 0) {
            v10_1 = p24;
        } else {
            v10_1 = "";
        }
        String v11_1;
        if ((p32 & 256) == 0) {
            v11_1 = p25;
        } else {
            v11_1 = "";
        }
        String v12_1;
        if ((p32 & 512) == 0) {
            v12_1 = p26;
        } else {
            v12_1 = "";
        }
        int v13_1;
        if ((p32 & 1024) == 0) {
            v13_1 = p27;
        } else {
            v13_1 = 0;
        }
        int v15_1;
        if ((p32 & 2048) == 0) {
            v15_1 = p28;
        } else {
            v15_1 = 0;
        }
        java.util.Date v8_1;
        if ((p32 & 4096) == 0) {
            v8_1 = p29;
        } else {
            v8_1 = 0;
        }
        boolean v14_1;
        if ((p32 & 8192) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = 0;
        }
        String v32_1;
        if ((p32 & 16384) == 0) {
            v32_1 = p31;
        } else {
            v32_1 = "";
        }
        this(v1_1, v3_1, v4_1, v5_1, v6_1, v7_1, v9_1, v10_1, v11_1, v12_1, v13_1, v15_1, v8_1, v14_1, v32_1);
        return;
    }

    public static synthetic com.yunke.repository.db.table.PendingTasksModel copy$default(com.yunke.repository.db.table.PendingTasksModel p16, String p17, String p18, String p19, String p20, String p21, java.util.List p22, java.util.Date p23, String p24, String p25, String p26, int p27, int p28, java.util.Date p29, boolean p30, String p31, int p32, Object p33)
    {
        String v2_1;
        if ((p32 & 1) == 0) {
            v2_1 = p17;
        } else {
            v2_1 = p16.taskKey;
        }
        String v3_1;
        if ((p32 & 2) == 0) {
            v3_1 = p18;
        } else {
            v3_1 = p16.userId;
        }
        String v4_1;
        if ((p32 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = p16.taskType;
        }
        String v5_1;
        if ((p32 & 8) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = p16.taskName;
        }
        String v6_1;
        if ((p32 & 16) == 0) {
            v6_1 = p21;
        } else {
            v6_1 = p16.taskEntity;
        }
        java.util.List v7_1;
        if ((p32 & 32) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = p16.sendPeople;
        }
        java.util.Date v8_1;
        if ((p32 & 64) == 0) {
            v8_1 = p23;
        } else {
            v8_1 = p16.updateTime;
        }
        String v9_1;
        if ((p32 & 128) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = p16.taskStatus;
        }
        String v10_1;
        if ((p32 & 256) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = p16.isCondition;
        }
        String v11_1;
        if ((p32 & 512) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = p16.taskTypeQ;
        }
        int v12_1;
        if ((p32 & 1024) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = p16.failCount;
        }
        int v13_1;
        if ((p32 & 2048) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = p16.executeCount;
        }
        java.util.Date v14_1;
        if ((p32 & 4096) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = p16.superiorLimitTime;
        }
        boolean v15_1;
        if ((p32 & 8192) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = p16.isGetComment;
        }
        String v32_1;
        if ((p32 & 16384) == 0) {
            v32_1 = p31;
        } else {
            v32_1 = p16.wechatId;
        }
        return p16.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v32_1);
    }

    public final String component1()
    {
        return this.taskKey;
    }

    public final String component10()
    {
        return this.taskTypeQ;
    }

    public final int component11()
    {
        return this.failCount;
    }

    public final int component12()
    {
        return this.executeCount;
    }

    public final java.util.Date component13()
    {
        return this.superiorLimitTime;
    }

    public final boolean component14()
    {
        return this.isGetComment;
    }

    public final String component15()
    {
        return this.wechatId;
    }

    public final String component2()
    {
        return this.userId;
    }

    public final String component3()
    {
        return this.taskType;
    }

    public final String component4()
    {
        return this.taskName;
    }

    public final String component5()
    {
        return this.taskEntity;
    }

    public final java.util.List component6()
    {
        return this.sendPeople;
    }

    public final java.util.Date component7()
    {
        return this.updateTime;
    }

    public final String component8()
    {
        return this.taskStatus;
    }

    public final String component9()
    {
        return this.isCondition;
    }

    public final com.yunke.repository.db.table.PendingTasksModel copy(String p18, String p19, String p20, String p21, String p22, java.util.List p23, java.util.Date p24, String p25, String p26, String p27, int p28, int p29, java.util.Date p30, boolean p31, String p32)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "taskType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "taskName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "taskEntity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "wechatId");
        return new com.yunke.repository.db.table.PendingTasksModel(p18, p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.db.table.PendingTasksModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskKey, ((com.yunke.repository.db.table.PendingTasksModel) p5).taskKey)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.repository.db.table.PendingTasksModel) p5).userId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskType, ((com.yunke.repository.db.table.PendingTasksModel) p5).taskType)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskName, ((com.yunke.repository.db.table.PendingTasksModel) p5).taskName)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskEntity, ((com.yunke.repository.db.table.PendingTasksModel) p5).taskEntity)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.sendPeople, ((com.yunke.repository.db.table.PendingTasksModel) p5).sendPeople)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.repository.db.table.PendingTasksModel) p5).updateTime)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskStatus, ((com.yunke.repository.db.table.PendingTasksModel) p5).taskStatus)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.isCondition, ((com.yunke.repository.db.table.PendingTasksModel) p5).isCondition)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskTypeQ, ((com.yunke.repository.db.table.PendingTasksModel) p5).taskTypeQ)) {
                                                        if (this.failCount == ((com.yunke.repository.db.table.PendingTasksModel) p5).failCount) {
                                                            if (this.executeCount == ((com.yunke.repository.db.table.PendingTasksModel) p5).executeCount) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.superiorLimitTime, ((com.yunke.repository.db.table.PendingTasksModel) p5).superiorLimitTime)) {
                                                                    if (this.isGetComment == ((com.yunke.repository.db.table.PendingTasksModel) p5).isGetComment) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.wechatId, ((com.yunke.repository.db.table.PendingTasksModel) p5).wechatId)) {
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
            return 1;
        }
    }

    public final int getExecuteCount()
    {
        return this.executeCount;
    }

    public final int getFailCount()
    {
        return this.failCount;
    }

    public final java.util.List getSendPeople()
    {
        return this.sendPeople;
    }

    public final java.util.Date getSuperiorLimitTime()
    {
        return this.superiorLimitTime;
    }

    public final String getTaskEntity()
    {
        return this.taskEntity;
    }

    public final String getTaskKey()
    {
        return this.taskKey;
    }

    public final String getTaskName()
    {
        return this.taskName;
    }

    public final String getTaskStatus()
    {
        return this.taskStatus;
    }

    public final String getTaskType()
    {
        return this.taskType;
    }

    public final String getTaskTypeQ()
    {
        return this.taskTypeQ;
    }

    public final java.util.Date getUpdateTime()
    {
        return this.updateTime;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final String getWechatId()
    {
        return this.wechatId;
    }

    public int hashCode()
    {
        int v1_6;
        int v0_7 = (((((((((this.taskKey.hashCode() * 31) + this.userId.hashCode()) * 31) + this.taskType.hashCode()) * 31) + this.taskName.hashCode()) * 31) + this.taskEntity.hashCode()) * 31);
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
        int v1_9 = this.taskStatus;
        if (v1_9 != 0) {
            v1_11 = v1_9.hashCode();
        } else {
            v1_11 = 0;
        }
        int v1_13;
        int v0_14 = ((v0_12 + v1_11) * 31);
        int v1_12 = this.isCondition;
        if (v1_12 != 0) {
            v1_13 = v1_12.hashCode();
        } else {
            v1_13 = 0;
        }
        int v1_15;
        int v0_16 = ((v0_14 + v1_13) * 31);
        int v1_14 = this.taskTypeQ;
        if (v1_14 != 0) {
            v1_15 = v1_14.hashCode();
        } else {
            v1_15 = 0;
        }
        int v0_22 = ((((((v0_16 + v1_15) * 31) + Integer.hashCode(this.failCount)) * 31) + Integer.hashCode(this.executeCount)) * 31);
        int v1_21 = this.superiorLimitTime;
        if (v1_21 != 0) {
            v2 = v1_21.hashCode();
        }
        int v1_22 = this.isGetComment;
        if (v1_22 != 0) {
            v1_22 = 1;
        }
        return (((((v0_22 + v2) * 31) + v1_22) * 31) + this.wechatId.hashCode());
    }

    public final String isCondition()
    {
        return this.isCondition;
    }

    public final boolean isGetComment()
    {
        return this.isGetComment;
    }

    public final void setCondition(String p1)
    {
        this.isCondition = p1;
        return;
    }

    public final void setExecuteCount(int p1)
    {
        this.executeCount = p1;
        return;
    }

    public final void setFailCount(int p1)
    {
        this.failCount = p1;
        return;
    }

    public final void setGetComment(boolean p1)
    {
        this.isGetComment = p1;
        return;
    }

    public final void setSendPeople(java.util.List p1)
    {
        this.sendPeople = p1;
        return;
    }

    public final void setSuperiorLimitTime(java.util.Date p1)
    {
        this.superiorLimitTime = p1;
        return;
    }

    public final void setTaskEntity(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskEntity = p2;
        return;
    }

    public final void setTaskKey(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskKey = p2;
        return;
    }

    public final void setTaskName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskName = p2;
        return;
    }

    public final void setTaskStatus(String p1)
    {
        this.taskStatus = p1;
        return;
    }

    public final void setTaskType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskType = p2;
        return;
    }

    public final void setTaskTypeQ(String p1)
    {
        this.taskTypeQ = p1;
        return;
    }

    public final void setUpdateTime(java.util.Date p1)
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

    public final void setWechatId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.wechatId = p2;
        return;
    }

    public String toString()
    {
        String v1_0 = this.taskKey;
        String v2 = this.userId;
        String v3 = this.taskType;
        String v4 = this.taskName;
        String v5 = this.taskEntity;
        java.util.List v6 = this.sendPeople;
        java.util.Date v7 = this.updateTime;
        String v8 = this.taskStatus;
        String v9 = this.isCondition;
        String v10 = this.taskTypeQ;
        int v11 = this.failCount;
        int v12 = this.executeCount;
        java.util.Date v13 = this.superiorLimitTime;
        boolean v14 = this.isGetComment;
        String v15_0 = this.wechatId;
        String v0_2 = new StringBuilder();
        String v16 = v15_0;
        v0_2.append("PendingTasksModel(taskKey=");
        v0_2.append(v1_0);
        v0_2.append(", userId=");
        v0_2.append(v2);
        v0_2.append(", taskType=");
        v0_2.append(v3);
        v0_2.append(", taskName=");
        v0_2.append(v4);
        v0_2.append(", taskEntity=");
        v0_2.append(v5);
        v0_2.append(", sendPeople=");
        v0_2.append(v6);
        v0_2.append(", updateTime=");
        v0_2.append(v7);
        v0_2.append(", taskStatus=");
        v0_2.append(v8);
        v0_2.append(", isCondition=");
        v0_2.append(v9);
        v0_2.append(", taskTypeQ=");
        v0_2.append(v10);
        v0_2.append(", failCount=");
        v0_2.append(v11);
        v0_2.append(", executeCount=");
        v0_2.append(v12);
        v0_2.append(", superiorLimitTime=");
        v0_2.append(v13);
        v0_2.append(", isGetComment=");
        v0_2.append(v14);
        v0_2.append(", wechatId=");
        v0_2.append(v16);
        v0_2.append(")");
        return v0_2.toString();
    }
}
