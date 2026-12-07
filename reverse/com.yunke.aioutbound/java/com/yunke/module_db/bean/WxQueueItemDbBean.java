package com.yunke.module_db.bean;
public final class WxQueueItemDbBean implements java.io.Serializable {
    private final String actionType;
    private final String callActionId;
    private final long createTime;
    private final String customerName;
    private int executeType;
    private final String groupId;
    private long id;
    private final String phone;
    private String remark;
    private final String scriptIdListJson;
    private int status;
    private final String taskId;
    private final String taskSubId;
    private final String wechatNumber;

    public WxQueueItemDbBean(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, long p10, int p12, int p13, String p14)
    {
        s12.A(p1, p2, p3, p4, p5);
        s12.A(p6, p7, p8, p9, p14);
        this.taskId = p1;
        this.taskSubId = p2;
        this.phone = p3;
        this.customerName = p4;
        this.wechatNumber = p5;
        this.actionType = p6;
        this.groupId = p7;
        this.scriptIdListJson = p8;
        this.callActionId = p9;
        this.createTime = p10;
        this.status = p12;
        this.executeType = p13;
        this.remark = p14;
        return;
    }

    public synthetic WxQueueItemDbBean(String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, long p28, int p30, int p31, String p32, int p33, kotlin.jvm.internal.DefaultConstructorMarker p34)
    {
        int v15;
        if ((p33 & 1024) == 0) {
            v15 = p30;
        } else {
            v15 = 0;
        }
        int v16;
        if ((p33 & 2048) == 0) {
            v16 = p31;
        } else {
            v16 = 0;
        }
        String v17;
        if ((p33 & 4096) == 0) {
            v17 = p32;
        } else {
            v17 = "";
        }
        this(p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, v15, v16, v17);
        return;
    }

    public static synthetic com.yunke.module_db.bean.WxQueueItemDbBean copy$default(com.yunke.module_db.bean.WxQueueItemDbBean p14, String p15, String p16, String p17, String p18, String p19, String p20, String p21, String p22, String p23, long p24, int p26, int p27, String p28, int p29, Object p30)
    {
        String v1_1;
        if ((p29 & 1) == 0) {
            v1_1 = p15;
        } else {
            v1_1 = p14.taskId;
        }
        String v2_1;
        if ((p29 & 2) == 0) {
            v2_1 = p16;
        } else {
            v2_1 = p14.taskSubId;
        }
        String v3_0;
        if ((p29 & 4) == 0) {
            v3_0 = p17;
        } else {
            v3_0 = p14.phone;
        }
        String v4_1;
        if ((p29 & 8) == 0) {
            v4_1 = p18;
        } else {
            v4_1 = p14.customerName;
        }
        String v5_1;
        if ((p29 & 16) == 0) {
            v5_1 = p19;
        } else {
            v5_1 = p14.wechatNumber;
        }
        String v6_1;
        if ((p29 & 32) == 0) {
            v6_1 = p20;
        } else {
            v6_1 = p14.actionType;
        }
        String v7_1;
        if ((p29 & 64) == 0) {
            v7_1 = p21;
        } else {
            v7_1 = p14.groupId;
        }
        String v8_1;
        if ((p29 & 128) == 0) {
            v8_1 = p22;
        } else {
            v8_1 = p14.scriptIdListJson;
        }
        String v9_1;
        if ((p29 & 256) == 0) {
            v9_1 = p23;
        } else {
            v9_1 = p14.callActionId;
        }
        long v10_1;
        if ((p29 & 512) == 0) {
            v10_1 = p24;
        } else {
            v10_1 = p14.createTime;
        }
        int v12_1;
        if ((p29 & 1024) == 0) {
            v12_1 = p26;
        } else {
            v12_1 = p14.status;
        }
        int v13_1;
        if ((p29 & 2048) == 0) {
            v13_1 = p27;
        } else {
            v13_1 = p14.executeType;
        }
        String v29_1;
        if ((p29 & 4096) == 0) {
            v29_1 = p28;
        } else {
            v29_1 = p14.remark;
        }
        return p14.copy(v1_1, v2_1, v3_0, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v12_1, v13_1, v29_1);
    }

    public final String component1()
    {
        return this.taskId;
    }

    public final long component10()
    {
        return this.createTime;
    }

    public final int component11()
    {
        return this.status;
    }

    public final int component12()
    {
        return this.executeType;
    }

    public final String component13()
    {
        return this.remark;
    }

    public final String component2()
    {
        return this.taskSubId;
    }

    public final String component3()
    {
        return this.phone;
    }

    public final String component4()
    {
        return this.customerName;
    }

    public final String component5()
    {
        return this.wechatNumber;
    }

    public final String component6()
    {
        return this.actionType;
    }

    public final String component7()
    {
        return this.groupId;
    }

    public final String component8()
    {
        return this.scriptIdListJson;
    }

    public final String component9()
    {
        return this.callActionId;
    }

    public final com.yunke.module_db.bean.WxQueueItemDbBean copy(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, long p10, int p12, int p13, String p14)
    {
        s12.A(p1, p2, p3, p4, p5);
        p6.getClass();
        p7.getClass();
        p8.getClass();
        p9.getClass();
        p14.getClass();
        return new com.yunke.module_db.bean.WxQueueItemDbBean(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p12, p13, p14);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_db.bean.WxQueueItemDbBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskId, ((com.yunke.module_db.bean.WxQueueItemDbBean) p8).taskId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskSubId, ((com.yunke.module_db.bean.WxQueueItemDbBean) p8).taskSubId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.phone, ((com.yunke.module_db.bean.WxQueueItemDbBean) p8).phone)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerName, ((com.yunke.module_db.bean.WxQueueItemDbBean) p8).customerName)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.wechatNumber, ((com.yunke.module_db.bean.WxQueueItemDbBean) p8).wechatNumber)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.actionType, ((com.yunke.module_db.bean.WxQueueItemDbBean) p8).actionType)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupId, ((com.yunke.module_db.bean.WxQueueItemDbBean) p8).groupId)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.scriptIdListJson, ((com.yunke.module_db.bean.WxQueueItemDbBean) p8).scriptIdListJson)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.callActionId, ((com.yunke.module_db.bean.WxQueueItemDbBean) p8).callActionId)) {
                                                    if (this.createTime == ((com.yunke.module_db.bean.WxQueueItemDbBean) p8).createTime) {
                                                        if (this.status == ((com.yunke.module_db.bean.WxQueueItemDbBean) p8).status) {
                                                            if (this.executeType == ((com.yunke.module_db.bean.WxQueueItemDbBean) p8).executeType) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.remark, ((com.yunke.module_db.bean.WxQueueItemDbBean) p8).remark)) {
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
            return 1;
        }
    }

    public final String getActionType()
    {
        return this.actionType;
    }

    public final String getCallActionId()
    {
        return this.callActionId;
    }

    public final long getCreateTime()
    {
        return this.createTime;
    }

    public final String getCustomerName()
    {
        return this.customerName;
    }

    public final int getExecuteType()
    {
        return this.executeType;
    }

    public final String getGroupId()
    {
        return this.groupId;
    }

    public final long getId()
    {
        return this.id;
    }

    public final String getPhone()
    {
        return this.phone;
    }

    public final String getRemark()
    {
        return this.remark;
    }

    public final String getScriptIdListJson()
    {
        return this.scriptIdListJson;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public final String getTaskId()
    {
        return this.taskId;
    }

    public final String getTaskSubId()
    {
        return this.taskSubId;
    }

    public final String getWechatNumber()
    {
        return this.wechatNumber;
    }

    public int hashCode()
    {
        return (this.remark.hashCode() + s12.c(this.executeType, s12.c(this.status, ee.b(ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(ax3.b((this.taskId.hashCode() * 31), 31, this.taskSubId), 31, this.phone), 31, this.customerName), 31, this.wechatNumber), 31, this.actionType), 31, this.groupId), 31, this.scriptIdListJson), 31, this.callActionId), 31, this.createTime), 31), 31));
    }

    public final void setExecuteType(int p1)
    {
        this.executeType = p1;
        return;
    }

    public final void setId(long p1)
    {
        this.id = p1;
        return;
    }

    public final void setRemark(String p1)
    {
        p1.getClass();
        this.remark = p1;
        return;
    }

    public final void setStatus(int p1)
    {
        this.status = p1;
        return;
    }

    public String toString()
    {
        String v3_0 = this.phone;
        String v4 = this.customerName;
        String v5 = this.wechatNumber;
        String v6 = this.actionType;
        String v7 = this.groupId;
        String v8 = this.scriptIdListJson;
        String v9 = this.callActionId;
        long v10 = this.createTime;
        int v12 = this.status;
        int v13 = this.executeType;
        String v16_1 = this.remark;
        String v0_3 = qq0.m("WxQueueItemDbBean(taskId=", this.taskId, ", taskSubId=", this.taskSubId, ", phone=");
        qq0.x(v0_3, v3_0, ", customerName=", v4, ", wechatNumber=");
        qq0.x(v0_3, v5, ", actionType=", v6, ", groupId=");
        qq0.x(v0_3, v7, ", scriptIdListJson=", v8, ", callActionId=");
        v0_3.append(v9);
        v0_3.append(", createTime=");
        v0_3.append(v10);
        v0_3.append(", status=");
        v0_3.append(v12);
        v0_3.append(", executeType=");
        v0_3.append(v13);
        return ee.l(v0_3, ", remark=", v16_1, ")");
    }
}
