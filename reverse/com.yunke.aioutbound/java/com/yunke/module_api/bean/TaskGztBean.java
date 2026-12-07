package com.yunke.module_api.bean;
public final class TaskGztBean implements java.io.Serializable {
    private final Integer calledTotal;
    private final Integer callsTotal;
    private final String endTime;
    private final Integer isDelete;
    private final String planId;
    private final String planName;
    private String startTime;
    private final int status;
    private final Long taskId;

    public TaskGztBean(String p1, String p2, String p3, String p4, int p5, Integer p6, Integer p7, Integer p8, Long p9)
    {
        p2.getClass();
        p3.getClass();
        this.planId = p1;
        this.planName = p2;
        this.startTime = p3;
        this.endTime = p4;
        this.status = p5;
        this.isDelete = p6;
        this.callsTotal = p7;
        this.calledTotal = p8;
        this.taskId = p9;
        return;
    }

    public static synthetic com.yunke.module_api.bean.TaskGztBean copy$default(com.yunke.module_api.bean.TaskGztBean p0, String p1, String p2, String p3, String p4, int p5, Integer p6, Integer p7, Integer p8, Long p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.planId;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.planName;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.startTime;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.endTime;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.status;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.isDelete;
        }
        if ((p10 & 64) != 0) {
            p7 = p0.callsTotal;
        }
        if ((p10 & 128) != 0) {
            p8 = p0.calledTotal;
        }
        if ((p10 & 256) != 0) {
            p9 = p0.taskId;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public final String component1()
    {
        return this.planId;
    }

    public final String component2()
    {
        return this.planName;
    }

    public final String component3()
    {
        return this.startTime;
    }

    public final String component4()
    {
        return this.endTime;
    }

    public final int component5()
    {
        return this.status;
    }

    public final Integer component6()
    {
        return this.isDelete;
    }

    public final Integer component7()
    {
        return this.callsTotal;
    }

    public final Integer component8()
    {
        return this.calledTotal;
    }

    public final Long component9()
    {
        return this.taskId;
    }

    public final com.yunke.module_api.bean.TaskGztBean copy(String p1, String p2, String p3, String p4, int p5, Integer p6, Integer p7, Integer p8, Long p9)
    {
        p2.getClass();
        p3.getClass();
        return new com.yunke.module_api.bean.TaskGztBean(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.TaskGztBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.planId, ((com.yunke.module_api.bean.TaskGztBean) p5).planId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.planName, ((com.yunke.module_api.bean.TaskGztBean) p5).planName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.startTime, ((com.yunke.module_api.bean.TaskGztBean) p5).startTime)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.endTime, ((com.yunke.module_api.bean.TaskGztBean) p5).endTime)) {
                                if (this.status == ((com.yunke.module_api.bean.TaskGztBean) p5).status) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.isDelete, ((com.yunke.module_api.bean.TaskGztBean) p5).isDelete)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.callsTotal, ((com.yunke.module_api.bean.TaskGztBean) p5).callsTotal)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.calledTotal, ((com.yunke.module_api.bean.TaskGztBean) p5).calledTotal)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskId, ((com.yunke.module_api.bean.TaskGztBean) p5).taskId)) {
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
            return 1;
        }
    }

    public final Integer getCalledTotal()
    {
        return this.calledTotal;
    }

    public final Integer getCallsTotal()
    {
        return this.callsTotal;
    }

    public final String getEndTime()
    {
        return this.endTime;
    }

    public final String getPlanId()
    {
        return this.planId;
    }

    public final String getPlanName()
    {
        return this.planName;
    }

    public final String getStartTime()
    {
        return this.startTime;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public final Long getTaskId()
    {
        return this.taskId;
    }

    public int hashCode()
    {
        int v0_10;
        int v0_0 = this.planId;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_10 = v0_0.hashCode();
        } else {
            v0_10 = 0;
        }
        int v3_2;
        int v0_2 = ax3.b(ax3.b((v0_10 * 31), 31, this.planName), 31, this.startTime);
        int v3_1 = this.endTime;
        if (v3_1 != 0) {
            v3_2 = v3_1.hashCode();
        } else {
            v3_2 = 0;
        }
        int v3_5;
        int v0_5 = s12.c(this.status, ((v0_2 + v3_2) * 31), 31);
        int v3_4 = this.isDelete;
        if (v3_4 != 0) {
            v3_5 = v3_4.hashCode();
        } else {
            v3_5 = 0;
        }
        int v3_7;
        int v0_7 = ((v0_5 + v3_5) * 31);
        int v3_6 = this.callsTotal;
        if (v3_6 != 0) {
            v3_7 = v3_6.hashCode();
        } else {
            v3_7 = 0;
        }
        int v3_9;
        int v0_9 = ((v0_7 + v3_7) * 31);
        int v3_8 = this.calledTotal;
        if (v3_8 != 0) {
            v3_9 = v3_8.hashCode();
        } else {
            v3_9 = 0;
        }
        int v0_12 = ((v0_9 + v3_9) * 31);
        Long v4_1 = this.taskId;
        if (v4_1 != null) {
            v1 = v4_1.hashCode();
        }
        return (v0_12 + v1);
    }

    public final Integer isDelete()
    {
        return this.isDelete;
    }

    public final void setStartTime(String p1)
    {
        p1.getClass();
        this.startTime = p1;
        return;
    }

    public String toString()
    {
        String v2_0 = this.startTime;
        String v3 = this.endTime;
        int v4 = this.status;
        Integer v5 = this.isDelete;
        Integer v6 = this.callsTotal;
        Integer v7 = this.calledTotal;
        String v11_3 = this.taskId;
        StringBuilder v0_1 = qq0.m("TaskGztBean(planId=", this.planId, ", planName=", this.planName, ", startTime=");
        qq0.x(v0_1, v2_0, ", endTime=", v3, ", status=");
        v0_1.append(v4);
        v0_1.append(", isDelete=");
        v0_1.append(v5);
        v0_1.append(", callsTotal=");
        s12.x(v0_1, v6, ", calledTotal=", v7, ", taskId=");
        v0_1.append(v11_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}
