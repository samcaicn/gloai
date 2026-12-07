package com.yunke.common.net;
public final class AutoMaticFriendVerificationModel {
    private java.util.List contents;
    private String createUserId;
    private String createUserName;
    private int id;
    private boolean isActiveVerification;
    private boolean isAutoSend;
    private boolean isModify;
    private boolean isPassiveVerification;
    private boolean isRemarksStart;
    private String label;
    private String name;
    private String remarks;
    private int sendCardToWecom;
    private int status;
    private String updateTime;
    private java.util.Map variables;
    private java.util.List wecoms;

    public AutoMaticFriendVerificationModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131071, 0);
        return;
    }

    public AutoMaticFriendVerificationModel(int p6, String p7, int p8, String p9, String p10, String p11, boolean p12, java.util.List p13, boolean p14, boolean p15, boolean p16, boolean p17, String p18, String p19, java.util.Map p20, java.util.List p21, int p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "createUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "createUserName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "updateTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "contents");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "remarks");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "variables");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "wecoms");
        this.id = p6;
        this.name = p7;
        this.status = p8;
        this.createUserId = p9;
        this.createUserName = p10;
        this.updateTime = p11;
        this.isModify = p12;
        this.contents = p13;
        this.isPassiveVerification = p14;
        this.isActiveVerification = p15;
        this.isRemarksStart = p16;
        this.isAutoSend = p17;
        this.remarks = p18;
        this.label = p19;
        this.variables = p20;
        this.wecoms = p21;
        this.sendCardToWecom = p22;
        return;
    }

    public synthetic AutoMaticFriendVerificationModel(int p19, String p20, int p21, String p22, String p23, String p24, boolean p25, java.util.List p26, boolean p27, boolean p28, boolean p29, boolean p30, String p31, String p32, java.util.Map p33, java.util.List p34, int p35, int p36, kotlin.jvm.internal.DefaultConstructorMarker p37)
    {
        int v1_1;
        if ((p36 & 1) == 0) {
            v1_1 = p19;
        } else {
            v1_1 = 0;
        }
        String v3_1;
        String v4 = "";
        if ((p36 & 2) == 0) {
            v3_1 = p20;
        } else {
            v3_1 = "";
        }
        int v5_1;
        boolean v6 = 1;
        if ((p36 & 4) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = 1;
        }
        String v7_1;
        if ((p36 & 8) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = "";
        }
        String v8_1;
        if ((p36 & 16) == 0) {
            v8_1 = p23;
        } else {
            v8_1 = "";
        }
        String v9_1;
        if ((p36 & 32) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = "";
        }
        boolean v10_1;
        if ((p36 & 64) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = 1;
        }
        java.util.List v11_1;
        if ((p36 & 128) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = kotlin.collections.CollectionsKt.emptyList();
        }
        if ((p36 & 256) == 0) {
            v6 = p27;
        }
        boolean v12_2;
        if ((p36 & 512) == 0) {
            v12_2 = p28;
        } else {
            v12_2 = 0;
        }
        boolean v13_1;
        if ((p36 & 1024) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = 0;
        }
        boolean v14_1;
        if ((p36 & 2048) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = 0;
        }
        String v15_1;
        if ((p36 & 4096) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = "";
        }
        if ((p36 & 8192) == 0) {
            v4 = p32;
        }
        java.util.Map v2_2;
        if ((p36 & 16384) == 0) {
            v2_2 = p33;
        } else {
            v2_2 = kotlin.collections.MapsKt.emptyMap();
        }
        java.util.List v16_2;
        if ((p36 & 32768) == 0) {
            v16_2 = p34;
        } else {
            v16_2 = kotlin.collections.CollectionsKt.emptyList();
        }
        int v36_1;
        if ((p36 & 65536) == 0) {
            v36_1 = p35;
        } else {
            v36_1 = 0;
        }
        this(v1_1, v3_1, v5_1, v7_1, v8_1, v9_1, v10_1, v11_1, v6, v12_2, v13_1, v14_1, v15_1, v4, v2_2, v16_2, v36_1);
        return;
    }

    public static synthetic com.yunke.common.net.AutoMaticFriendVerificationModel copy$default(com.yunke.common.net.AutoMaticFriendVerificationModel p17, int p18, String p19, int p20, String p21, String p22, String p23, boolean p24, java.util.List p25, boolean p26, boolean p27, boolean p28, boolean p29, String p30, String p31, java.util.Map p32, java.util.List p33, int p34, int p35, Object p36)
    {
        java.util.Map v2_1;
        if ((p35 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.id;
        }
        String v3_1;
        if ((p35 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.name;
        }
        int v4_1;
        if ((p35 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.status;
        }
        String v5_1;
        if ((p35 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.createUserId;
        }
        String v6_1;
        if ((p35 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.createUserName;
        }
        String v7_1;
        if ((p35 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.updateTime;
        }
        boolean v8_1;
        if ((p35 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.isModify;
        }
        java.util.List v9_1;
        if ((p35 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.contents;
        }
        boolean v10_1;
        if ((p35 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.isPassiveVerification;
        }
        boolean v11_1;
        if ((p35 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.isActiveVerification;
        }
        boolean v12_1;
        if ((p35 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.isRemarksStart;
        }
        boolean v13_1;
        if ((p35 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.isAutoSend;
        }
        String v14_1;
        if ((p35 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.remarks;
        }
        String v15_1;
        if ((p35 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.label;
        }
        java.util.Map v2_3;
        com.yunke.common.net.AutoMaticFriendVerificationModel v18_2 = v2_1;
        if ((p35 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.variables;
        }
        int v1_1;
        if ((p35 & 32768) == 0) {
            v1_1 = p33;
        } else {
            v1_1 = p17.wecoms;
        }
        String v24_1;
        boolean v29_1;
        String v20_1;
        String v32_1;
        boolean v25_1;
        int v21_1;
        com.yunke.common.net.AutoMaticFriendVerificationModel v18_1;
        java.util.Map v33_1;
        java.util.List v26_1;
        String v22_1;
        int v34_1;
        boolean v27_1;
        boolean v30_1;
        String v23_1;
        com.yunke.common.net.AutoMaticFriendVerificationModel v19_1;
        java.util.List v35_1;
        boolean v28_1;
        String v31_1;
        if ((p35 & 65536) == 0) {
            v35_1 = p34;
            v34_1 = v1_1;
            v19_1 = v18_2;
            v18_1 = p17;
            v33_1 = v2_3;
            v20_1 = v3_1;
            v21_1 = v4_1;
            v22_1 = v5_1;
            v23_1 = v6_1;
            v24_1 = v7_1;
            v25_1 = v8_1;
            v26_1 = v9_1;
            v27_1 = v10_1;
            v28_1 = v11_1;
            v29_1 = v12_1;
            v30_1 = v13_1;
            v31_1 = v14_1;
            v32_1 = v15_1;
        } else {
            v34_1 = v1_1;
            v35_1 = p17.sendCardToWecom;
            v33_1 = v2_3;
            v20_1 = v3_1;
            v21_1 = v4_1;
            v22_1 = v5_1;
            v23_1 = v6_1;
            v24_1 = v7_1;
            v25_1 = v8_1;
            v26_1 = v9_1;
            v27_1 = v10_1;
            v28_1 = v11_1;
            v29_1 = v12_1;
            v30_1 = v13_1;
            v31_1 = v14_1;
            v32_1 = v15_1;
            v19_1 = v18_2;
            v18_1 = p17;
        }
        return v18_1.copy(v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32_1, v33_1, v34_1, v35_1);
    }

    public final int component1()
    {
        return this.id;
    }

    public final boolean component10()
    {
        return this.isActiveVerification;
    }

    public final boolean component11()
    {
        return this.isRemarksStart;
    }

    public final boolean component12()
    {
        return this.isAutoSend;
    }

    public final String component13()
    {
        return this.remarks;
    }

    public final String component14()
    {
        return this.label;
    }

    public final java.util.Map component15()
    {
        return this.variables;
    }

    public final java.util.List component16()
    {
        return this.wecoms;
    }

    public final int component17()
    {
        return this.sendCardToWecom;
    }

    public final String component2()
    {
        return this.name;
    }

    public final int component3()
    {
        return this.status;
    }

    public final String component4()
    {
        return this.createUserId;
    }

    public final String component5()
    {
        return this.createUserName;
    }

    public final String component6()
    {
        return this.updateTime;
    }

    public final boolean component7()
    {
        return this.isModify;
    }

    public final java.util.List component8()
    {
        return this.contents;
    }

    public final boolean component9()
    {
        return this.isPassiveVerification;
    }

    public final com.yunke.common.net.AutoMaticFriendVerificationModel copy(int p20, String p21, int p22, String p23, String p24, String p25, boolean p26, java.util.List p27, boolean p28, boolean p29, boolean p30, boolean p31, String p32, String p33, java.util.Map p34, java.util.List p35, int p36)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "createUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "createUserName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "updateTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "contents");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "remarks");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "variables");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "wecoms");
        return new com.yunke.common.net.AutoMaticFriendVerificationModel(p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.AutoMaticFriendVerificationModel)) {
                if (this.id == ((com.yunke.common.net.AutoMaticFriendVerificationModel) p5).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.common.net.AutoMaticFriendVerificationModel) p5).name)) {
                        if (this.status == ((com.yunke.common.net.AutoMaticFriendVerificationModel) p5).status) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.createUserId, ((com.yunke.common.net.AutoMaticFriendVerificationModel) p5).createUserId)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.createUserName, ((com.yunke.common.net.AutoMaticFriendVerificationModel) p5).createUserName)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.common.net.AutoMaticFriendVerificationModel) p5).updateTime)) {
                                        if (this.isModify == ((com.yunke.common.net.AutoMaticFriendVerificationModel) p5).isModify) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.contents, ((com.yunke.common.net.AutoMaticFriendVerificationModel) p5).contents)) {
                                                if (this.isPassiveVerification == ((com.yunke.common.net.AutoMaticFriendVerificationModel) p5).isPassiveVerification) {
                                                    if (this.isActiveVerification == ((com.yunke.common.net.AutoMaticFriendVerificationModel) p5).isActiveVerification) {
                                                        if (this.isRemarksStart == ((com.yunke.common.net.AutoMaticFriendVerificationModel) p5).isRemarksStart) {
                                                            if (this.isAutoSend == ((com.yunke.common.net.AutoMaticFriendVerificationModel) p5).isAutoSend) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.remarks, ((com.yunke.common.net.AutoMaticFriendVerificationModel) p5).remarks)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.label, ((com.yunke.common.net.AutoMaticFriendVerificationModel) p5).label)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.variables, ((com.yunke.common.net.AutoMaticFriendVerificationModel) p5).variables)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.wecoms, ((com.yunke.common.net.AutoMaticFriendVerificationModel) p5).wecoms)) {
                                                                                if (this.sendCardToWecom == ((com.yunke.common.net.AutoMaticFriendVerificationModel) p5).sendCardToWecom) {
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

    public final java.util.List getContents()
    {
        return this.contents;
    }

    public final String getCreateUserId()
    {
        return this.createUserId;
    }

    public final String getCreateUserName()
    {
        return this.createUserName;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getLabel()
    {
        return this.label;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getRemarks()
    {
        return this.remarks;
    }

    public final int getSendCardToWecom()
    {
        return this.sendCardToWecom;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public final String getUpdateTime()
    {
        return this.updateTime;
    }

    public final java.util.Map getVariables()
    {
        return this.variables;
    }

    public final java.util.List getWecoms()
    {
        return this.wecoms;
    }

    public int hashCode()
    {
        int v0_8 = ((((((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.status)) * 31) + this.createUserId.hashCode()) * 31) + this.createUserName.hashCode()) * 31) + this.updateTime.hashCode());
        int v1_7 = this.isModify;
        boolean v2 = 1;
        if (v1_7 != 0) {
            v1_7 = 1;
        }
        int v0_13 = ((((v0_8 * 31) + v1_7) * 31) + this.contents.hashCode());
        int v1_11 = this.isPassiveVerification;
        if (v1_11 != 0) {
            v1_11 = 1;
        }
        int v1_12 = this.isActiveVerification;
        if (v1_12 != 0) {
            v1_12 = 1;
        }
        int v1_13 = this.isRemarksStart;
        if (v1_13 != 0) {
            v1_13 = 1;
        }
        int v1_14 = this.isAutoSend;
        if (v1_14 == 0) {
            v2 = v1_14;
        }
        return ((((((((((((((((((v0_13 * 31) + v1_11) * 31) + v1_12) * 31) + v1_13) * 31) + v2) * 31) + this.remarks.hashCode()) * 31) + this.label.hashCode()) * 31) + this.variables.hashCode()) * 31) + this.wecoms.hashCode()) * 31) + Integer.hashCode(this.sendCardToWecom));
    }

    public final boolean isActiveVerification()
    {
        return this.isActiveVerification;
    }

    public final boolean isAutoSend()
    {
        return this.isAutoSend;
    }

    public final boolean isModify()
    {
        return this.isModify;
    }

    public final boolean isPassiveVerification()
    {
        return this.isPassiveVerification;
    }

    public final boolean isRemarksStart()
    {
        return this.isRemarksStart;
    }

    public final void setActiveVerification(boolean p1)
    {
        this.isActiveVerification = p1;
        return;
    }

    public final void setAutoSend(boolean p1)
    {
        this.isAutoSend = p1;
        return;
    }

    public final void setContents(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.contents = p2;
        return;
    }

    public final void setCreateUserId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.createUserId = p2;
        return;
    }

    public final void setCreateUserName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.createUserName = p2;
        return;
    }

    public final void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public final void setLabel(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.label = p2;
        return;
    }

    public final void setModify(boolean p1)
    {
        this.isModify = p1;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setPassiveVerification(boolean p1)
    {
        this.isPassiveVerification = p1;
        return;
    }

    public final void setRemarks(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.remarks = p2;
        return;
    }

    public final void setRemarksStart(boolean p1)
    {
        this.isRemarksStart = p1;
        return;
    }

    public final void setSendCardToWecom(int p1)
    {
        this.sendCardToWecom = p1;
        return;
    }

    public final void setStatus(int p1)
    {
        this.status = p1;
        return;
    }

    public final void setUpdateTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.updateTime = p2;
        return;
    }

    public final void setVariables(java.util.Map p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.variables = p2;
        return;
    }

    public final void setWecoms(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.wecoms = p2;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("AutoMaticFriendVerificationModel(id=");
        v0_1.append(this.id);
        v0_1.append(", name=");
        v0_1.append(this.name);
        v0_1.append(", status=");
        v0_1.append(this.status);
        v0_1.append(", createUserId=");
        v0_1.append(this.createUserId);
        v0_1.append(", createUserName=");
        v0_1.append(this.createUserName);
        v0_1.append(", updateTime=");
        v0_1.append(this.updateTime);
        v0_1.append(", isModify=");
        v0_1.append(this.isModify);
        v0_1.append(", contents=");
        v0_1.append(this.contents);
        v0_1.append(", isPassiveVerification=");
        v0_1.append(this.isPassiveVerification);
        v0_1.append(", isActiveVerification=");
        v0_1.append(this.isActiveVerification);
        v0_1.append(", isRemarksStart=");
        v0_1.append(this.isRemarksStart);
        v0_1.append(", isAutoSend=");
        v0_1.append(this.isAutoSend);
        v0_1.append(", remarks=");
        v0_1.append(this.remarks);
        v0_1.append(", label=");
        v0_1.append(this.label);
        v0_1.append(", variables=");
        v0_1.append(this.variables);
        v0_1.append(", wecoms=");
        v0_1.append(this.wecoms);
        v0_1.append(", sendCardToWecom=");
        v0_1.append(this.sendCardToWecom);
        v0_1.append(41);
        return v0_1.toString();
    }
}
