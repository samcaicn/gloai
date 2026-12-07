package com.yunke.common.net.entity;
public final class FriendVerificationTemplateModel {
    private String appLocalityId;
    private java.util.List contents;
    private String createTime;
    private int executeType;
    private int friendType;
    private String id;
    private String label;
    private String remark;
    private int templateId;
    private String thirdFriendId;
    private String thirdFriendName;
    private String thirdFriendNameOrigin;
    private String thirdUserId;
    private String thirdUserName;
    private java.util.List wecoms;

    public FriendVerificationTemplateModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
        return;
    }

    public FriendVerificationTemplateModel(int p10, int p11, int p12, String p13, String p14, String p15, String p16, String p17, String p18, String p19, String p20, java.util.List p21, java.util.List p22, String p23, String p24)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "thirdUserName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "thirdFriendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "thirdFriendName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "thirdFriendNameOrigin");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "remark");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "createTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "contents");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "wecoms");
        this.executeType = p10;
        this.templateId = p11;
        this.friendType = p12;
        this.thirdUserId = p13;
        this.thirdUserName = p14;
        this.thirdFriendId = p15;
        this.thirdFriendName = p16;
        this.thirdFriendNameOrigin = p17;
        this.label = p18;
        this.remark = p19;
        this.createTime = p20;
        this.contents = p21;
        this.wecoms = p22;
        this.appLocalityId = p23;
        this.id = p24;
        return;
    }

    public synthetic FriendVerificationTemplateModel(int p17, int p18, int p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, java.util.List p28, java.util.List p29, String p30, String p31, int p32, kotlin.jvm.internal.DefaultConstructorMarker p33)
    {
        int v1_1;
        if ((p32 & 1) == 0) {
            v1_1 = p17;
        } else {
            v1_1 = 1;
        }
        int v2_1;
        if ((p32 & 2) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = 0;
        }
        int v3_0;
        if ((p32 & 4) == 0) {
            v3_0 = p19;
        } else {
            v3_0 = 2;
        }
        String v4_1;
        String v5 = "";
        if ((p32 & 8) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = "";
        }
        String v6_1;
        if ((p32 & 16) == 0) {
            v6_1 = p21;
        } else {
            v6_1 = "";
        }
        String v7_1;
        if ((p32 & 32) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = "";
        }
        String v8_1;
        if ((p32 & 64) == 0) {
            v8_1 = p23;
        } else {
            v8_1 = "";
        }
        String v9_1;
        if ((p32 & 128) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = "";
        }
        String v10_1;
        if ((p32 & 256) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = "";
        }
        String v11_1;
        if ((p32 & 512) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = "";
        }
        if ((p32 & 1024) == 0) {
            v5 = p27;
        }
        java.util.List v12_2;
        if ((p32 & 2048) == 0) {
            v12_2 = p28;
        } else {
            v12_2 = kotlin.collections.CollectionsKt.emptyList();
        }
        java.util.List v13_1;
        if ((p32 & 4096) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = kotlin.collections.CollectionsKt.emptyList();
        }
        String v14_1;
        if ((p32 & 8192) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = 0;
        }
        String v32_1;
        if ((p32 & 16384) == 0) {
            v32_1 = p31;
        } else {
            v32_1 = 0;
        }
        this(v1_1, v2_1, v3_0, v4_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v5, v12_2, v13_1, v14_1, v32_1);
        return;
    }

    public static synthetic com.yunke.common.net.entity.FriendVerificationTemplateModel copy$default(com.yunke.common.net.entity.FriendVerificationTemplateModel p16, int p17, int p18, int p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, java.util.List p28, java.util.List p29, String p30, String p31, int p32, Object p33)
    {
        int v2_1;
        if ((p32 & 1) == 0) {
            v2_1 = p17;
        } else {
            v2_1 = p16.executeType;
        }
        int v3_1;
        if ((p32 & 2) == 0) {
            v3_1 = p18;
        } else {
            v3_1 = p16.templateId;
        }
        int v4_1;
        if ((p32 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = p16.friendType;
        }
        String v5_1;
        if ((p32 & 8) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = p16.thirdUserId;
        }
        String v6_1;
        if ((p32 & 16) == 0) {
            v6_1 = p21;
        } else {
            v6_1 = p16.thirdUserName;
        }
        String v7_1;
        if ((p32 & 32) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = p16.thirdFriendId;
        }
        String v8_1;
        if ((p32 & 64) == 0) {
            v8_1 = p23;
        } else {
            v8_1 = p16.thirdFriendName;
        }
        String v9_1;
        if ((p32 & 128) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = p16.thirdFriendNameOrigin;
        }
        String v10_1;
        if ((p32 & 256) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = p16.label;
        }
        String v11_1;
        if ((p32 & 512) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = p16.remark;
        }
        String v12_1;
        if ((p32 & 1024) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = p16.createTime;
        }
        java.util.List v13_1;
        if ((p32 & 2048) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = p16.contents;
        }
        java.util.List v14_1;
        if ((p32 & 4096) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = p16.wecoms;
        }
        String v15_1;
        if ((p32 & 8192) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = p16.appLocalityId;
        }
        String v32_1;
        if ((p32 & 16384) == 0) {
            v32_1 = p31;
        } else {
            v32_1 = p16.id;
        }
        return p16.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v32_1);
    }

    public final int component1()
    {
        return this.executeType;
    }

    public final String component10()
    {
        return this.remark;
    }

    public final String component11()
    {
        return this.createTime;
    }

    public final java.util.List component12()
    {
        return this.contents;
    }

    public final java.util.List component13()
    {
        return this.wecoms;
    }

    public final String component14()
    {
        return this.appLocalityId;
    }

    public final String component15()
    {
        return this.id;
    }

    public final int component2()
    {
        return this.templateId;
    }

    public final int component3()
    {
        return this.friendType;
    }

    public final String component4()
    {
        return this.thirdUserId;
    }

    public final String component5()
    {
        return this.thirdUserName;
    }

    public final String component6()
    {
        return this.thirdFriendId;
    }

    public final String component7()
    {
        return this.thirdFriendName;
    }

    public final String component8()
    {
        return this.thirdFriendNameOrigin;
    }

    public final String component9()
    {
        return this.label;
    }

    public final com.yunke.common.net.entity.FriendVerificationTemplateModel copy(int p18, int p19, int p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, java.util.List p29, java.util.List p30, String p31, String p32)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "thirdUserName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "thirdFriendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "thirdFriendName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "thirdFriendNameOrigin");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "remark");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "createTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "contents");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "wecoms");
        return new com.yunke.common.net.entity.FriendVerificationTemplateModel(p18, p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.FriendVerificationTemplateModel)) {
                if (this.executeType == ((com.yunke.common.net.entity.FriendVerificationTemplateModel) p5).executeType) {
                    if (this.templateId == ((com.yunke.common.net.entity.FriendVerificationTemplateModel) p5).templateId) {
                        if (this.friendType == ((com.yunke.common.net.entity.FriendVerificationTemplateModel) p5).friendType) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserId, ((com.yunke.common.net.entity.FriendVerificationTemplateModel) p5).thirdUserId)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserName, ((com.yunke.common.net.entity.FriendVerificationTemplateModel) p5).thirdUserName)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendId, ((com.yunke.common.net.entity.FriendVerificationTemplateModel) p5).thirdFriendId)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendName, ((com.yunke.common.net.entity.FriendVerificationTemplateModel) p5).thirdFriendName)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendNameOrigin, ((com.yunke.common.net.entity.FriendVerificationTemplateModel) p5).thirdFriendNameOrigin)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.label, ((com.yunke.common.net.entity.FriendVerificationTemplateModel) p5).label)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.remark, ((com.yunke.common.net.entity.FriendVerificationTemplateModel) p5).remark)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.common.net.entity.FriendVerificationTemplateModel) p5).createTime)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.contents, ((com.yunke.common.net.entity.FriendVerificationTemplateModel) p5).contents)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.wecoms, ((com.yunke.common.net.entity.FriendVerificationTemplateModel) p5).wecoms)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.appLocalityId, ((com.yunke.common.net.entity.FriendVerificationTemplateModel) p5).appLocalityId)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.common.net.entity.FriendVerificationTemplateModel) p5).id)) {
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

    public final String getAppLocalityId()
    {
        return this.appLocalityId;
    }

    public final java.util.List getContents()
    {
        return this.contents;
    }

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final int getExecuteType()
    {
        return this.executeType;
    }

    public final int getFriendType()
    {
        return this.friendType;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getLabel()
    {
        return this.label;
    }

    public final String getRemark()
    {
        return this.remark;
    }

    public final int getTemplateId()
    {
        return this.templateId;
    }

    public final String getThirdFriendId()
    {
        return this.thirdFriendId;
    }

    public final String getThirdFriendName()
    {
        return this.thirdFriendName;
    }

    public final String getThirdFriendNameOrigin()
    {
        return this.thirdFriendNameOrigin;
    }

    public final String getThirdUserId()
    {
        return this.thirdUserId;
    }

    public final String getThirdUserName()
    {
        return this.thirdUserName;
    }

    public final java.util.List getWecoms()
    {
        return this.wecoms;
    }

    public int hashCode()
    {
        String v1_24;
        int v0_24 = (((((((((((((((((((((((((Integer.hashCode(this.executeType) * 31) + Integer.hashCode(this.templateId)) * 31) + Integer.hashCode(this.friendType)) * 31) + this.thirdUserId.hashCode()) * 31) + this.thirdUserName.hashCode()) * 31) + this.thirdFriendId.hashCode()) * 31) + this.thirdFriendName.hashCode()) * 31) + this.thirdFriendNameOrigin.hashCode()) * 31) + this.label.hashCode()) * 31) + this.remark.hashCode()) * 31) + this.createTime.hashCode()) * 31) + this.contents.hashCode()) * 31) + this.wecoms.hashCode()) * 31);
        String v1_23 = this.appLocalityId;
        int v2 = 0;
        if (v1_23 != null) {
            v1_24 = v1_23.hashCode();
        } else {
            v1_24 = 0;
        }
        int v0_27 = ((v0_24 + v1_24) * 31);
        String v1_25 = this.id;
        if (v1_25 != null) {
            v2 = v1_25.hashCode();
        }
        return (v0_27 + v2);
    }

    public final void setAppLocalityId(String p1)
    {
        this.appLocalityId = p1;
        return;
    }

    public final void setContents(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.contents = p2;
        return;
    }

    public final void setCreateTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.createTime = p2;
        return;
    }

    public final void setExecuteType(int p1)
    {
        this.executeType = p1;
        return;
    }

    public final void setFriendType(int p1)
    {
        this.friendType = p1;
        return;
    }

    public final void setId(String p1)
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

    public final void setRemark(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.remark = p2;
        return;
    }

    public final void setTemplateId(int p1)
    {
        this.templateId = p1;
        return;
    }

    public final void setThirdFriendId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdFriendId = p2;
        return;
    }

    public final void setThirdFriendName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdFriendName = p2;
        return;
    }

    public final void setThirdFriendNameOrigin(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdFriendNameOrigin = p2;
        return;
    }

    public final void setThirdUserId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdUserId = p2;
        return;
    }

    public final void setThirdUserName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdUserName = p2;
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
        v0_1.append("FriendVerificationTemplateModel(executeType=");
        v0_1.append(this.executeType);
        v0_1.append(", templateId=");
        v0_1.append(this.templateId);
        v0_1.append(", friendType=");
        v0_1.append(this.friendType);
        v0_1.append(", thirdUserId=");
        v0_1.append(this.thirdUserId);
        v0_1.append(", thirdUserName=");
        v0_1.append(this.thirdUserName);
        v0_1.append(", thirdFriendId=");
        v0_1.append(this.thirdFriendId);
        v0_1.append(", thirdFriendName=");
        v0_1.append(this.thirdFriendName);
        v0_1.append(", thirdFriendNameOrigin=");
        v0_1.append(this.thirdFriendNameOrigin);
        v0_1.append(", label=");
        v0_1.append(this.label);
        v0_1.append(", remark=");
        v0_1.append(this.remark);
        v0_1.append(", createTime=");
        v0_1.append(this.createTime);
        v0_1.append(", contents=");
        v0_1.append(this.contents);
        v0_1.append(", wecoms=");
        v0_1.append(this.wecoms);
        v0_1.append(", appLocalityId=");
        v0_1.append(this.appLocalityId);
        v0_1.append(", id=");
        v0_1.append(this.id);
        v0_1.append(41);
        return v0_1.toString();
    }
}
