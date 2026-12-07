package com.yunke.module_db.bean;
public final class CustomerDbBean implements java.io.Serializable {
    private final String cellPhone;
    private final String company;
    private final String createdTime;
    private final String customerName;
    private long dbID;
    private final String editorID;
    private final String firstChar;
    private final String followTime;
    private final String groupId;
    private final String groupName;
    private final String id;
    private final String lastActionTime;
    private final String lastConnectTime;
    private final String lastToSeaTime;
    private String planId;
    private final String position;
    private String remark;
    private String taskId;
    private final String updateTime;
    private final String userId;
    private final String version;
    private String wechatID;

    public CustomerDbBean(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, String p13, String p14, String p15, String p16, String p17, String p18, String p19, String p20)
    {
        p5.getClass();
        p17.getClass();
        this.id = p1;
        this.customerName = p2;
        this.company = p3;
        this.position = p4;
        this.cellPhone = p5;
        this.groupId = p6;
        this.groupName = p7;
        this.userId = p8;
        this.editorID = p9;
        this.createdTime = p10;
        this.updateTime = p11;
        this.followTime = p12;
        this.lastActionTime = p13;
        this.lastToSeaTime = p14;
        this.lastConnectTime = p15;
        this.version = p16;
        this.firstChar = p17;
        this.wechatID = p18;
        this.taskId = p19;
        this.planId = p20;
        this.remark = "";
        return;
    }

    public synthetic CustomerDbBean(String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, String p34, String p35, String p36, String p37, String p38, String p39, String p40, String p41, String p42, String p43, String p44, int p45, kotlin.jvm.internal.DefaultConstructorMarker p46)
    {
        String v6;
        if ((p45 & 4) == 0) {
            v6 = p27;
        } else {
            v6 = 0;
        }
        String v7;
        if ((p45 & 8) == 0) {
            v7 = p28;
        } else {
            v7 = 0;
        }
        String v9;
        if ((p45 & 32) == 0) {
            v9 = p30;
        } else {
            v9 = 0;
        }
        String v10;
        if ((p45 & 64) == 0) {
            v10 = p31;
        } else {
            v10 = 0;
        }
        String v11;
        if ((p45 & 128) == 0) {
            v11 = p32;
        } else {
            v11 = 0;
        }
        String v12;
        if ((p45 & 256) == 0) {
            v12 = p33;
        } else {
            v12 = 0;
        }
        String v13;
        if ((p45 & 512) == 0) {
            v13 = p34;
        } else {
            v13 = 0;
        }
        String v14;
        if ((p45 & 1024) == 0) {
            v14 = p35;
        } else {
            v14 = 0;
        }
        String v15;
        if ((p45 & 2048) == 0) {
            v15 = p36;
        } else {
            v15 = 0;
        }
        String v16;
        if ((p45 & 4096) == 0) {
            v16 = p37;
        } else {
            v16 = 0;
        }
        String v17;
        if ((p45 & 8192) == 0) {
            v17 = p38;
        } else {
            v17 = 0;
        }
        String v18;
        if ((p45 & 16384) == 0) {
            v18 = p39;
        } else {
            v18 = 0;
        }
        String v19;
        if ((32768 & p45) == 0) {
            v19 = p40;
        } else {
            v19 = 0;
        }
        String v21;
        if ((131072 & p45) == 0) {
            v21 = p42;
        } else {
            v21 = "";
        }
        String v22;
        if ((262144 & p45) == 0) {
            v22 = p43;
        } else {
            v22 = "";
        }
        String v23;
        if ((p45 & 524288) == 0) {
            v23 = p44;
        } else {
            v23 = "";
        }
        this(p25, p26, v6, v7, p29, v9, v10, v11, v12, v13, v14, v15, v16, v17, v18, v19, p41, v21, v22, v23);
        return;
    }

    public static synthetic com.yunke.module_db.bean.CustomerDbBean copy$default(com.yunke.module_db.bean.CustomerDbBean p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, String p34, String p35, String p36, String p37, int p38, Object p39)
    {
        String v2_1;
        if ((p38 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.id;
        }
        String v3_1;
        if ((p38 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.customerName;
        }
        String v4_1;
        if ((p38 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.company;
        }
        String v5_1;
        if ((p38 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.position;
        }
        String v6_1;
        if ((p38 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.cellPhone;
        }
        String v7_1;
        if ((p38 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.groupId;
        }
        String v8_1;
        if ((p38 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.groupName;
        }
        String v9_1;
        if ((p38 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.userId;
        }
        String v10_1;
        if ((p38 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.editorID;
        }
        String v11_1;
        if ((p38 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.createdTime;
        }
        String v12_1;
        if ((p38 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.updateTime;
        }
        String v13_1;
        if ((p38 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.followTime;
        }
        String v14_1;
        if ((p38 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.lastActionTime;
        }
        String v15_1;
        if ((p38 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.lastToSeaTime;
        }
        String v2_3;
        if ((p38 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.lastConnectTime;
        }
        String v1_1;
        if ((p38 & 32768) == 0) {
            v1_1 = p33;
        } else {
            v1_1 = p17.version;
        }
        String v1_2;
        if ((p38 & 65536) == 0) {
            v1_2 = p34;
        } else {
            v1_2 = p17.firstChar;
        }
        String v1_3;
        if ((p38 & 131072) == 0) {
            v1_3 = p35;
        } else {
            v1_3 = p17.wechatID;
        }
        String v1_4;
        if ((p38 & 262144) == 0) {
            v1_4 = p36;
        } else {
            v1_4 = p17.taskId;
        }
        String v37_1;
        String v38_1;
        if ((p38 & 524288) == 0) {
            v38_1 = p37;
            v37_1 = v1_4;
        } else {
            v37_1 = v1_4;
            v38_1 = p17.planId;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_1, v1_2, v1_3, v37_1, v38_1);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.createdTime;
    }

    public final String component11()
    {
        return this.updateTime;
    }

    public final String component12()
    {
        return this.followTime;
    }

    public final String component13()
    {
        return this.lastActionTime;
    }

    public final String component14()
    {
        return this.lastToSeaTime;
    }

    public final String component15()
    {
        return this.lastConnectTime;
    }

    public final String component16()
    {
        return this.version;
    }

    public final String component17()
    {
        return this.firstChar;
    }

    public final String component18()
    {
        return this.wechatID;
    }

    public final String component19()
    {
        return this.taskId;
    }

    public final String component2()
    {
        return this.customerName;
    }

    public final String component20()
    {
        return this.planId;
    }

    public final String component3()
    {
        return this.company;
    }

    public final String component4()
    {
        return this.position;
    }

    public final String component5()
    {
        return this.cellPhone;
    }

    public final String component6()
    {
        return this.groupId;
    }

    public final String component7()
    {
        return this.groupName;
    }

    public final String component8()
    {
        return this.userId;
    }

    public final String component9()
    {
        return this.editorID;
    }

    public final com.yunke.module_db.bean.CustomerDbBean copy(String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, String p34, String p35, String p36, String p37, String p38, String p39, String p40, String p41)
    {
        p26.getClass();
        p38.getClass();
        return new com.yunke.module_db.bean.CustomerDbBean(p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_db.bean.CustomerDbBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_db.bean.CustomerDbBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerName, ((com.yunke.module_db.bean.CustomerDbBean) p5).customerName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.company, ((com.yunke.module_db.bean.CustomerDbBean) p5).company)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.position, ((com.yunke.module_db.bean.CustomerDbBean) p5).position)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.cellPhone, ((com.yunke.module_db.bean.CustomerDbBean) p5).cellPhone)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupId, ((com.yunke.module_db.bean.CustomerDbBean) p5).groupId)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupName, ((com.yunke.module_db.bean.CustomerDbBean) p5).groupName)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.module_db.bean.CustomerDbBean) p5).userId)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.editorID, ((com.yunke.module_db.bean.CustomerDbBean) p5).editorID)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.createdTime, ((com.yunke.module_db.bean.CustomerDbBean) p5).createdTime)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.module_db.bean.CustomerDbBean) p5).updateTime)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.followTime, ((com.yunke.module_db.bean.CustomerDbBean) p5).followTime)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.lastActionTime, ((com.yunke.module_db.bean.CustomerDbBean) p5).lastActionTime)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.lastToSeaTime, ((com.yunke.module_db.bean.CustomerDbBean) p5).lastToSeaTime)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.lastConnectTime, ((com.yunke.module_db.bean.CustomerDbBean) p5).lastConnectTime)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.version, ((com.yunke.module_db.bean.CustomerDbBean) p5).version)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.firstChar, ((com.yunke.module_db.bean.CustomerDbBean) p5).firstChar)) {
                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.wechatID, ((com.yunke.module_db.bean.CustomerDbBean) p5).wechatID)) {
                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskId, ((com.yunke.module_db.bean.CustomerDbBean) p5).taskId)) {
                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.planId, ((com.yunke.module_db.bean.CustomerDbBean) p5).planId)) {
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
            return 1;
        }
    }

    public final String getCellPhone()
    {
        return this.cellPhone;
    }

    public final String getCompany()
    {
        return this.company;
    }

    public final String getCreatedTime()
    {
        return this.createdTime;
    }

    public final String getCustomerName()
    {
        return this.customerName;
    }

    public final long getDbID()
    {
        return this.dbID;
    }

    public final String getEditorID()
    {
        return this.editorID;
    }

    public final String getFirstChar()
    {
        return this.firstChar;
    }

    public final String getFollowTime()
    {
        return this.followTime;
    }

    public final String getGroupId()
    {
        return this.groupId;
    }

    public final String getGroupName()
    {
        return this.groupName;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getLastActionTime()
    {
        return this.lastActionTime;
    }

    public final String getLastConnectTime()
    {
        return this.lastConnectTime;
    }

    public final String getLastToSeaTime()
    {
        return this.lastToSeaTime;
    }

    public final String getPlanId()
    {
        return this.planId;
    }

    public final String getPosition()
    {
        return this.position;
    }

    public final String getRemark()
    {
        return this.remark;
    }

    public final String getTaskId()
    {
        return this.taskId;
    }

    public final String getUpdateTime()
    {
        return this.updateTime;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final String getVersion()
    {
        return this.version;
    }

    public final String getWechatID()
    {
        return this.wechatID;
    }

    public int hashCode()
    {
        int v0_20;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_20 = v0_0.hashCode();
        } else {
            v0_20 = 0;
        }
        int v3_3;
        int v0_29 = (v0_20 * 31);
        int v3_27 = this.customerName;
        if (v3_27 != 0) {
            v3_3 = v3_27.hashCode();
        } else {
            v3_3 = 0;
        }
        int v3_9;
        int v0_12 = ((v0_29 + v3_3) * 31);
        int v3_8 = this.company;
        if (v3_8 != 0) {
            v3_9 = v3_8.hashCode();
        } else {
            v3_9 = 0;
        }
        int v3_11;
        int v0_14 = ((v0_12 + v3_9) * 31);
        int v3_10 = this.position;
        if (v3_10 != 0) {
            v3_11 = v3_10.hashCode();
        } else {
            v3_11 = 0;
        }
        int v3_14;
        int v0_17 = ax3.b(((v0_14 + v3_11) * 31), 31, this.cellPhone);
        int v3_13 = this.groupId;
        if (v3_13 != 0) {
            v3_14 = v3_13.hashCode();
        } else {
            v3_14 = 0;
        }
        int v3_16;
        int v0_19 = ((v0_17 + v3_14) * 31);
        int v3_15 = this.groupName;
        if (v3_15 != 0) {
            v3_16 = v3_15.hashCode();
        } else {
            v3_16 = 0;
        }
        int v3_18;
        int v0_22 = ((v0_19 + v3_16) * 31);
        int v3_17 = this.userId;
        if (v3_17 != 0) {
            v3_18 = v3_17.hashCode();
        } else {
            v3_18 = 0;
        }
        int v3_20;
        int v0_24 = ((v0_22 + v3_18) * 31);
        int v3_19 = this.editorID;
        if (v3_19 != 0) {
            v3_20 = v3_19.hashCode();
        } else {
            v3_20 = 0;
        }
        int v3_22;
        int v0_26 = ((v0_24 + v3_20) * 31);
        int v3_21 = this.createdTime;
        if (v3_21 != 0) {
            v3_22 = v3_21.hashCode();
        } else {
            v3_22 = 0;
        }
        int v3_24;
        int v0_28 = ((v0_26 + v3_22) * 31);
        int v3_23 = this.updateTime;
        if (v3_23 != 0) {
            v3_24 = v3_23.hashCode();
        } else {
            v3_24 = 0;
        }
        int v3_26;
        int v0_31 = ((v0_28 + v3_24) * 31);
        int v3_25 = this.followTime;
        if (v3_25 != 0) {
            v3_26 = v3_25.hashCode();
        } else {
            v3_26 = 0;
        }
        int v3_29;
        int v0_33 = ((v0_31 + v3_26) * 31);
        int v3_28 = this.lastActionTime;
        if (v3_28 != 0) {
            v3_29 = v3_28.hashCode();
        } else {
            v3_29 = 0;
        }
        int v3_31;
        int v0_35 = ((v0_33 + v3_29) * 31);
        int v3_30 = this.lastToSeaTime;
        if (v3_30 != 0) {
            v3_31 = v3_30.hashCode();
        } else {
            v3_31 = 0;
        }
        int v3_33;
        int v0_37 = ((v0_35 + v3_31) * 31);
        int v3_32 = this.lastConnectTime;
        if (v3_32 != 0) {
            v3_33 = v3_32.hashCode();
        } else {
            v3_33 = 0;
        }
        int v3_1;
        int v0_2 = ((v0_37 + v3_33) * 31);
        int v3_0 = this.version;
        if (v3_0 != 0) {
            v3_1 = v3_0.hashCode();
        } else {
            v3_1 = 0;
        }
        int v3_5;
        int v0_5 = ax3.b(((v0_2 + v3_1) * 31), 31, this.firstChar);
        int v3_4 = this.wechatID;
        if (v3_4 != 0) {
            v3_5 = v3_4.hashCode();
        } else {
            v3_5 = 0;
        }
        int v3_7;
        int v0_7 = ((v0_5 + v3_5) * 31);
        int v3_6 = this.taskId;
        if (v3_6 != 0) {
            v3_7 = v3_6.hashCode();
        } else {
            v3_7 = 0;
        }
        int v0_9 = ((v0_7 + v3_7) * 31);
        String v4_1 = this.planId;
        if (v4_1 != null) {
            v1 = v4_1.hashCode();
        }
        return (v0_9 + v1);
    }

    public final void setDbID(long p1)
    {
        this.dbID = p1;
        return;
    }

    public final void setPlanId(String p1)
    {
        this.planId = p1;
        return;
    }

    public final void setRemark(String p1)
    {
        this.remark = p1;
        return;
    }

    public final void setTaskId(String p1)
    {
        this.taskId = p1;
        return;
    }

    public final void setWechatID(String p1)
    {
        this.wechatID = p1;
        return;
    }

    public String toString()
    {
        String v3_0 = this.company;
        String v4_0 = this.position;
        String v5 = this.cellPhone;
        String v6 = this.groupId;
        String v7 = this.groupName;
        String v8 = this.userId;
        String v9 = this.editorID;
        String v10 = this.createdTime;
        String v11 = this.updateTime;
        String v12 = this.followTime;
        String v14 = this.lastToSeaTime;
        String v16 = this.lastConnectTime;
        String v17 = this.version;
        String v18 = this.firstChar;
        String v19 = this.wechatID;
        String v22_1 = this.planId;
        String v20 = this.taskId;
        String v21 = this.lastActionTime;
        String v0_3 = qq0.m("CustomerDbBean(id=", this.id, ", customerName=", this.customerName, ", company=");
        qq0.x(v0_3, v3_0, ", position=", v4_0, ", cellPhone=");
        qq0.x(v0_3, v5, ", groupId=", v6, ", groupName=");
        qq0.x(v0_3, v7, ", userId=", v8, ", editorID=");
        qq0.x(v0_3, v9, ", createdTime=", v10, ", updateTime=");
        qq0.x(v0_3, v11, ", followTime=", v12, ", lastActionTime=");
        qq0.x(v0_3, v21, ", lastToSeaTime=", v14, ", lastConnectTime=");
        qq0.x(v0_3, v16, ", version=", v17, ", firstChar=");
        qq0.x(v0_3, v18, ", wechatID=", v19, ", taskId=");
        return s12.l(v0_3, v20, ", planId=", v22_1, ")");
    }
}
