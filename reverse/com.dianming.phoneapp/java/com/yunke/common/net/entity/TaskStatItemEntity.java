package com.yunke.common.net.entity;
public final class TaskStatItemEntity {
    private Integer completeNum;
    private String createUserId;
    private String createUserName;
    private String createUserRoleName;
    private String endTime;
    private int executeStatus;
    private String startTime;
    private String statusTime;
    private String taskKey;
    private String taskName;
    private int taskTypeQ;
    private int type;

    public TaskStatItemEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        return;
    }

    public TaskStatItemEntity(String p2, String p3, int p4, int p5, String p6, String p7, String p8, String p9, String p10, int p11, String p12, Integer p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "createUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "startTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "endTime");
        this.taskKey = p2;
        this.taskName = p3;
        this.type = p4;
        this.taskTypeQ = p5;
        this.createUserId = p6;
        this.createUserName = p7;
        this.createUserRoleName = p8;
        this.startTime = p9;
        this.endTime = p10;
        this.executeStatus = p11;
        this.statusTime = p12;
        this.completeNum = p13;
        return;
    }

    public synthetic TaskStatItemEntity(String p12, String p13, int p14, int p15, String p16, String p17, String p18, String p19, String p20, int p21, String p22, Integer p23, int p24, kotlin.jvm.internal.DefaultConstructorMarker p25)
    {
        String v2 = "";
        if ((p24 & 1) != 0) {
            p12 = "";
        }
        if ((p24 & 2) != 0) {
            p13 = "";
        }
        int v1_1;
        int v3 = 0;
        if ((p24 & 4) == 0) {
            v1_1 = p14;
        } else {
            v1_1 = 0;
        }
        if ((p24 & 8) == 0) {
            v3 = p15;
        }
        String v4_2;
        if ((p24 & 16) == 0) {
            v4_2 = p16;
        } else {
            v4_2 = "";
        }
        String v5_1;
        if ((p24 & 32) == 0) {
            v5_1 = p17;
        } else {
            v5_1 = 0;
        }
        String v7_1;
        if ((p24 & 64) == 0) {
            v7_1 = p18;
        } else {
            v7_1 = 0;
        }
        String v8_1;
        if ((p24 & 128) == 0) {
            v8_1 = p19;
        } else {
            v8_1 = "";
        }
        if ((p24 & 256) == 0) {
            v2 = p20;
        }
        int v9_2;
        if ((p24 & 512) == 0) {
            v9_2 = p21;
        } else {
            v9_2 = 1;
        }
        String v10_1;
        if ((p24 & 1024) == 0) {
            v10_1 = p22;
        } else {
            v10_1 = 0;
        }
        Integer v24_1;
        if ((p24 & 2048) == 0) {
            v24_1 = p23;
        } else {
            v24_1 = 0;
        }
        this(p12, p13, v1_1, v3, v4_2, v5_1, v7_1, v8_1, v2, v9_2, v10_1, v24_1);
        return;
    }

    public static synthetic com.yunke.common.net.entity.TaskStatItemEntity copy$default(com.yunke.common.net.entity.TaskStatItemEntity p0, String p1, String p2, int p3, int p4, String p5, String p6, String p7, String p8, String p9, int p10, String p11, Integer p12, int p13, Object p14)
    {
        if ((p13 & 1) != 0) {
            p1 = p0.taskKey;
        }
        if ((p13 & 2) != 0) {
            p2 = p0.taskName;
        }
        if ((p13 & 4) != 0) {
            p3 = p0.type;
        }
        if ((p13 & 8) != 0) {
            p4 = p0.taskTypeQ;
        }
        if ((p13 & 16) != 0) {
            p5 = p0.createUserId;
        }
        if ((p13 & 32) != 0) {
            p6 = p0.createUserName;
        }
        if ((p13 & 64) != 0) {
            p7 = p0.createUserRoleName;
        }
        if ((p13 & 128) != 0) {
            p8 = p0.startTime;
        }
        if ((p13 & 256) != 0) {
            p9 = p0.endTime;
        }
        if ((p13 & 512) != 0) {
            p10 = p0.executeStatus;
        }
        if ((p13 & 1024) != 0) {
            p11 = p0.statusTime;
        }
        if ((p13 & 2048) != 0) {
            p12 = p0.completeNum;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    public final String component1()
    {
        return this.taskKey;
    }

    public final int component10()
    {
        return this.executeStatus;
    }

    public final String component11()
    {
        return this.statusTime;
    }

    public final Integer component12()
    {
        return this.completeNum;
    }

    public final String component2()
    {
        return this.taskName;
    }

    public final int component3()
    {
        return this.type;
    }

    public final int component4()
    {
        return this.taskTypeQ;
    }

    public final String component5()
    {
        return this.createUserId;
    }

    public final String component6()
    {
        return this.createUserName;
    }

    public final String component7()
    {
        return this.createUserRoleName;
    }

    public final String component8()
    {
        return this.startTime;
    }

    public final String component9()
    {
        return this.endTime;
    }

    public final com.yunke.common.net.entity.TaskStatItemEntity copy(String p15, String p16, int p17, int p18, String p19, String p20, String p21, String p22, String p23, int p24, String p25, Integer p26)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "taskName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "createUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "startTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "endTime");
        return new com.yunke.common.net.entity.TaskStatItemEntity(p15, p16, p17, p18, p19, p20, p21, p22, p23, p24, p25, p26);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.TaskStatItemEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskKey, ((com.yunke.common.net.entity.TaskStatItemEntity) p5).taskKey)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskName, ((com.yunke.common.net.entity.TaskStatItemEntity) p5).taskName)) {
                        if (this.type == ((com.yunke.common.net.entity.TaskStatItemEntity) p5).type) {
                            if (this.taskTypeQ == ((com.yunke.common.net.entity.TaskStatItemEntity) p5).taskTypeQ) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.createUserId, ((com.yunke.common.net.entity.TaskStatItemEntity) p5).createUserId)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.createUserName, ((com.yunke.common.net.entity.TaskStatItemEntity) p5).createUserName)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.createUserRoleName, ((com.yunke.common.net.entity.TaskStatItemEntity) p5).createUserRoleName)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.startTime, ((com.yunke.common.net.entity.TaskStatItemEntity) p5).startTime)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.endTime, ((com.yunke.common.net.entity.TaskStatItemEntity) p5).endTime)) {
                                                    if (this.executeStatus == ((com.yunke.common.net.entity.TaskStatItemEntity) p5).executeStatus) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.statusTime, ((com.yunke.common.net.entity.TaskStatItemEntity) p5).statusTime)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.completeNum, ((com.yunke.common.net.entity.TaskStatItemEntity) p5).completeNum)) {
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
            return 1;
        }
    }

    public final Integer getCompleteNum()
    {
        return this.completeNum;
    }

    public final String getCreateUserId()
    {
        return this.createUserId;
    }

    public final String getCreateUserName()
    {
        return this.createUserName;
    }

    public final String getCreateUserRoleName()
    {
        return this.createUserRoleName;
    }

    public final String getEndTime()
    {
        return this.endTime;
    }

    public final int getExecuteStatus()
    {
        return this.executeStatus;
    }

    public final String getStartTime()
    {
        return this.startTime;
    }

    public final String getStatusTime()
    {
        return this.statusTime;
    }

    public final String getTaskKey()
    {
        return this.taskKey;
    }

    public final String getTaskName()
    {
        return this.taskName;
    }

    public final int getTaskTypeQ()
    {
        return this.taskTypeQ;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        Integer v1_6;
        int v0_7 = (((((((((this.taskKey.hashCode() * 31) + this.taskName.hashCode()) * 31) + Integer.hashCode(this.type)) * 31) + Integer.hashCode(this.taskTypeQ)) * 31) + this.createUserId.hashCode()) * 31);
        Integer v1_5 = this.createUserName;
        int v2 = 0;
        if (v1_5 != null) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        Integer v1_8;
        int v0_10 = ((v0_7 + v1_6) * 31);
        Integer v1_7 = this.createUserRoleName;
        if (v1_7 != null) {
            v1_8 = v1_7.hashCode();
        } else {
            v1_8 = 0;
        }
        Integer v1_17;
        int v0_18 = ((((((((v0_10 + v1_8) * 31) + this.startTime.hashCode()) * 31) + this.endTime.hashCode()) * 31) + Integer.hashCode(this.executeStatus)) * 31);
        Integer v1_16 = this.statusTime;
        if (v1_16 != null) {
            v1_17 = v1_16.hashCode();
        } else {
            v1_17 = 0;
        }
        int v0_20 = ((v0_18 + v1_17) * 31);
        Integer v1_19 = this.completeNum;
        if (v1_19 != null) {
            v2 = v1_19.hashCode();
        }
        return (v0_20 + v2);
    }

    public final void setCompleteNum(Integer p1)
    {
        this.completeNum = p1;
        return;
    }

    public final void setCreateUserId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.createUserId = p2;
        return;
    }

    public final void setCreateUserName(String p1)
    {
        this.createUserName = p1;
        return;
    }

    public final void setCreateUserRoleName(String p1)
    {
        this.createUserRoleName = p1;
        return;
    }

    public final void setEndTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.endTime = p2;
        return;
    }

    public final void setExecuteStatus(int p1)
    {
        this.executeStatus = p1;
        return;
    }

    public final void setStartTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.startTime = p2;
        return;
    }

    public final void setStatusTime(String p1)
    {
        this.statusTime = p1;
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

    public final void setTaskTypeQ(int p1)
    {
        this.taskTypeQ = p1;
        return;
    }

    public final void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("TaskStatItemEntity(taskKey=");
        v0_1.append(this.taskKey);
        v0_1.append(", taskName=");
        v0_1.append(this.taskName);
        v0_1.append(", type=");
        v0_1.append(this.type);
        v0_1.append(", taskTypeQ=");
        v0_1.append(this.taskTypeQ);
        v0_1.append(", createUserId=");
        v0_1.append(this.createUserId);
        v0_1.append(", createUserName=");
        v0_1.append(this.createUserName);
        v0_1.append(", createUserRoleName=");
        v0_1.append(this.createUserRoleName);
        v0_1.append(", startTime=");
        v0_1.append(this.startTime);
        v0_1.append(", endTime=");
        v0_1.append(this.endTime);
        v0_1.append(", executeStatus=");
        v0_1.append(this.executeStatus);
        v0_1.append(", statusTime=");
        v0_1.append(this.statusTime);
        v0_1.append(", completeNum=");
        v0_1.append(this.completeNum);
        v0_1.append(41);
        return v0_1.toString();
    }
}
