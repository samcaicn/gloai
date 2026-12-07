package com.yunke.common.net.entity.phrasery;
public final class NewPhraseryEntity implements x2.b {
    private String createTime;
    private Integer groupId;
    private String groupName;
    private String id;
    private Integer isUpdated;
    private java.util.List keywords;
    private String materialEndTime;
    private String materialStartTime;
    private int materialTimeEnabled;
    private String materialTitle;
    private java.util.List msgs;
    private Integer phraserySource;
    private Integer phraseryType;
    private Integer supportMoments;
    private String updateTime;
    private String updateUserName;
    private String useTime;
    private Integer useType;

    public NewPhraseryEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 262143, 0);
        return;
    }

    public NewPhraseryEntity(String p2, Integer p3, String p4, java.util.List p5, java.util.List p6, String p7, int p8, String p9, String p10, Integer p11, Integer p12, Integer p13, Integer p14, String p15, Integer p16, String p17, String p18, String p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "keywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "msgs");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "materialTitle");
        this.id = p2;
        this.groupId = p3;
        this.groupName = p4;
        this.keywords = p5;
        this.msgs = p6;
        this.materialTitle = p7;
        this.materialTimeEnabled = p8;
        this.materialStartTime = p9;
        this.materialEndTime = p10;
        this.supportMoments = p11;
        this.isUpdated = p12;
        this.phraserySource = p13;
        this.phraseryType = p14;
        this.useTime = p15;
        this.useType = p16;
        this.updateUserName = p17;
        this.createTime = p18;
        this.updateTime = p19;
        return;
    }

    public synthetic NewPhraseryEntity(String p20, Integer p21, String p22, java.util.List p23, java.util.List p24, String p25, int p26, String p27, String p28, Integer p29, Integer p30, Integer p31, Integer p32, String p33, Integer p34, String p35, String p36, String p37, int p38, kotlin.jvm.internal.DefaultConstructorMarker p39)
    {
        String v1_1;
        String v2 = "";
        if ((p38 & 1) == 0) {
            v1_1 = p20;
        } else {
            v1_1 = "";
        }
        Integer v3_1;
        if ((p38 & 2) == 0) {
            v3_1 = p21;
        } else {
            v3_1 = 0;
        }
        String v5_1;
        if ((p38 & 4) == 0) {
            v5_1 = p22;
        } else {
            v5_1 = 0;
        }
        java.util.List v6_1;
        if ((p38 & 8) == 0) {
            v6_1 = p23;
        } else {
            v6_1 = new java.util.ArrayList();
        }
        java.util.List v7_1;
        if ((p38 & 16) == 0) {
            v7_1 = p24;
        } else {
            v7_1 = new java.util.ArrayList();
        }
        if ((p38 & 32) == 0) {
            v2 = p25;
        }
        int v8_2;
        if ((p38 & 64) == 0) {
            v8_2 = p26;
        } else {
            v8_2 = 0;
        }
        String v9_1;
        if ((p38 & 128) == 0) {
            v9_1 = p27;
        } else {
            v9_1 = 0;
        }
        String v10_1;
        if ((p38 & 256) == 0) {
            v10_1 = p28;
        } else {
            v10_1 = 0;
        }
        Integer v11_1;
        if ((p38 & 512) == 0) {
            v11_1 = p29;
        } else {
            v11_1 = 0;
        }
        Integer v12_1;
        if ((p38 & 1024) == 0) {
            v12_1 = p30;
        } else {
            v12_1 = 0;
        }
        Integer v13_1;
        if ((p38 & 2048) == 0) {
            v13_1 = p31;
        } else {
            v13_1 = 0;
        }
        Integer v14_1;
        if ((p38 & 4096) == 0) {
            v14_1 = p32;
        } else {
            v14_1 = 0;
        }
        String v15_1;
        if ((p38 & 8192) == 0) {
            v15_1 = p33;
        } else {
            v15_1 = 0;
        }
        Integer v4_1;
        if ((p38 & 16384) == 0) {
            v4_1 = p34;
        } else {
            v4_1 = 0;
        }
        String v16_2;
        if ((p38 & 32768) == 0) {
            v16_2 = p35;
        } else {
            v16_2 = 0;
        }
        String v17_2;
        if ((p38 & 65536) == 0) {
            v17_2 = p36;
        } else {
            v17_2 = 0;
        }
        String v38_1;
        if ((p38 & 131072) == 0) {
            v38_1 = p37;
        } else {
            v38_1 = 0;
        }
        this(v1_1, v3_1, v5_1, v6_1, v7_1, v2, v8_2, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v4_1, v16_2, v17_2, v38_1);
        return;
    }

    public static synthetic com.yunke.common.net.entity.phrasery.NewPhraseryEntity copy$default(com.yunke.common.net.entity.phrasery.NewPhraseryEntity p17, String p18, Integer p19, String p20, java.util.List p21, java.util.List p22, String p23, int p24, String p25, String p26, Integer p27, Integer p28, Integer p29, Integer p30, String p31, Integer p32, String p33, String p34, String p35, int p36, Object p37)
    {
        Integer v2_1;
        if ((p36 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.id;
        }
        Integer v3_1;
        if ((p36 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.groupId;
        }
        String v4_1;
        if ((p36 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.groupName;
        }
        java.util.List v5_1;
        if ((p36 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.keywords;
        }
        java.util.List v6_1;
        if ((p36 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.msgs;
        }
        String v7_1;
        if ((p36 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.materialTitle;
        }
        int v8_1;
        if ((p36 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.materialTimeEnabled;
        }
        String v9_1;
        if ((p36 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.materialStartTime;
        }
        String v10_1;
        if ((p36 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.materialEndTime;
        }
        Integer v11_1;
        if ((p36 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.supportMoments;
        }
        Integer v12_1;
        if ((p36 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.isUpdated;
        }
        Integer v13_1;
        if ((p36 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.phraserySource;
        }
        Integer v14_1;
        if ((p36 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.phraseryType;
        }
        String v15_1;
        if ((p36 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.useTime;
        }
        Integer v2_3;
        if ((p36 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.useType;
        }
        String v1_1;
        if ((p36 & 32768) == 0) {
            v1_1 = p33;
        } else {
            v1_1 = p17.updateUserName;
        }
        String v1_2;
        if ((p36 & 65536) == 0) {
            v1_2 = p34;
        } else {
            v1_2 = p17.createTime;
        }
        String v35_1;
        String v36_1;
        if ((p36 & 131072) == 0) {
            v36_1 = p35;
            v35_1 = v1_2;
        } else {
            v35_1 = v1_2;
            v36_1 = p17.updateTime;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_1, v35_1, v36_1);
    }

    public final String component1()
    {
        return this.id;
    }

    public final Integer component10()
    {
        return this.supportMoments;
    }

    public final Integer component11()
    {
        return this.isUpdated;
    }

    public final Integer component12()
    {
        return this.phraserySource;
    }

    public final Integer component13()
    {
        return this.phraseryType;
    }

    public final String component14()
    {
        return this.useTime;
    }

    public final Integer component15()
    {
        return this.useType;
    }

    public final String component16()
    {
        return this.updateUserName;
    }

    public final String component17()
    {
        return this.createTime;
    }

    public final String component18()
    {
        return this.updateTime;
    }

    public final Integer component2()
    {
        return this.groupId;
    }

    public final String component3()
    {
        return this.groupName;
    }

    public final java.util.List component4()
    {
        return this.keywords;
    }

    public final java.util.List component5()
    {
        return this.msgs;
    }

    public final String component6()
    {
        return this.materialTitle;
    }

    public final int component7()
    {
        return this.materialTimeEnabled;
    }

    public final String component8()
    {
        return this.materialStartTime;
    }

    public final String component9()
    {
        return this.materialEndTime;
    }

    public final com.yunke.common.net.entity.phrasery.NewPhraseryEntity copy(String p21, Integer p22, String p23, java.util.List p24, java.util.List p25, String p26, int p27, String p28, String p29, Integer p30, Integer p31, Integer p32, Integer p33, String p34, Integer p35, String p36, String p37, String p38)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "keywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "msgs");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "materialTitle");
        return new com.yunke.common.net.entity.phrasery.NewPhraseryEntity(p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.phrasery.NewPhraseryEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupId, ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) p5).groupId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupName, ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) p5).groupName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.keywords, ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) p5).keywords)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgs, ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) p5).msgs)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.materialTitle, ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) p5).materialTitle)) {
                                        if (this.materialTimeEnabled == ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) p5).materialTimeEnabled) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.materialStartTime, ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) p5).materialStartTime)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.materialEndTime, ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) p5).materialEndTime)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.supportMoments, ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) p5).supportMoments)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.isUpdated, ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) p5).isUpdated)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.phraserySource, ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) p5).phraserySource)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.phraseryType, ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) p5).phraseryType)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.useTime, ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) p5).useTime)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.useType, ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) p5).useType)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateUserName, ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) p5).updateUserName)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) p5).createTime)) {
                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) p5).updateTime)) {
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
            return 1;
        }
    }

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final Integer getGroupId()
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

    public final java.util.List getKeywords()
    {
        return this.keywords;
    }

    public final String getMaterialEndTime()
    {
        return this.materialEndTime;
    }

    public final String getMaterialStartTime()
    {
        return this.materialStartTime;
    }

    public final int getMaterialTimeEnabled()
    {
        return this.materialTimeEnabled;
    }

    public final String getMaterialTitle()
    {
        return this.materialTitle;
    }

    public final java.util.List getMsgs()
    {
        return this.msgs;
    }

    public final Integer getPhraserySource()
    {
        return this.phraserySource;
    }

    public final Integer getPhraseryType()
    {
        return this.phraseryType;
    }

    public final Integer getSupportMoments()
    {
        return this.supportMoments;
    }

    public final String getUpdateTime()
    {
        return this.updateTime;
    }

    public final String getUpdateUserName()
    {
        return this.updateUserName;
    }

    public final String getUseTime()
    {
        return this.useTime;
    }

    public final Integer getUseType()
    {
        return this.useType;
    }

    public int hashCode()
    {
        String v1_26;
        int v0_15 = (this.id.hashCode() * 31);
        String v1_14 = this.groupId;
        int v2 = 0;
        if (v1_14 != null) {
            v1_26 = v1_14.hashCode();
        } else {
            v1_26 = 0;
        }
        String v1_4;
        int v0_6 = ((v0_15 + v1_26) * 31);
        String v1_3 = this.groupName;
        if (v1_3 != null) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        String v1_15;
        int v0_19 = ((((((((((v0_6 + v1_4) * 31) + this.keywords.hashCode()) * 31) + this.msgs.hashCode()) * 31) + this.materialTitle.hashCode()) * 31) + Integer.hashCode(this.materialTimeEnabled)) * 31);
        String v1_13 = this.materialStartTime;
        if (v1_13 != null) {
            v1_15 = v1_13.hashCode();
        } else {
            v1_15 = 0;
        }
        String v1_17;
        int v0_21 = ((v0_19 + v1_15) * 31);
        String v1_16 = this.materialEndTime;
        if (v1_16 != null) {
            v1_17 = v1_16.hashCode();
        } else {
            v1_17 = 0;
        }
        String v1_19;
        int v0_23 = ((v0_21 + v1_17) * 31);
        String v1_18 = this.supportMoments;
        if (v1_18 != null) {
            v1_19 = v1_18.hashCode();
        } else {
            v1_19 = 0;
        }
        String v1_21;
        int v0_25 = ((v0_23 + v1_19) * 31);
        String v1_20 = this.isUpdated;
        if (v1_20 != null) {
            v1_21 = v1_20.hashCode();
        } else {
            v1_21 = 0;
        }
        String v1_23;
        int v0_27 = ((v0_25 + v1_21) * 31);
        String v1_22 = this.phraserySource;
        if (v1_22 != null) {
            v1_23 = v1_22.hashCode();
        } else {
            v1_23 = 0;
        }
        String v1_25;
        int v0_29 = ((v0_27 + v1_23) * 31);
        String v1_24 = this.phraseryType;
        if (v1_24 != null) {
            v1_25 = v1_24.hashCode();
        } else {
            v1_25 = 0;
        }
        String v1_28;
        int v0_31 = ((v0_29 + v1_25) * 31);
        String v1_27 = this.useTime;
        if (v1_27 != null) {
            v1_28 = v1_27.hashCode();
        } else {
            v1_28 = 0;
        }
        String v1_30;
        int v0_33 = ((v0_31 + v1_28) * 31);
        String v1_29 = this.useType;
        if (v1_29 != null) {
            v1_30 = v1_29.hashCode();
        } else {
            v1_30 = 0;
        }
        String v1_32;
        int v0_35 = ((v0_33 + v1_30) * 31);
        String v1_31 = this.updateUserName;
        if (v1_31 != null) {
            v1_32 = v1_31.hashCode();
        } else {
            v1_32 = 0;
        }
        String v1_1;
        int v0_3 = ((v0_35 + v1_32) * 31);
        String v1_0 = this.createTime;
        if (v1_0 != null) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        int v0_5 = ((v0_3 + v1_1) * 31);
        String v1_2 = this.updateTime;
        if (v1_2 != null) {
            v2 = v1_2.hashCode();
        }
        return (v0_5 + v2);
    }

    public final Integer isUpdated()
    {
        return this.isUpdated;
    }

    public final void setCreateTime(String p1)
    {
        this.createTime = p1;
        return;
    }

    public final void setGroupId(Integer p1)
    {
        this.groupId = p1;
        return;
    }

    public final void setGroupName(String p1)
    {
        this.groupName = p1;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setKeywords(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.keywords = p2;
        return;
    }

    public final void setMaterialEndTime(String p1)
    {
        this.materialEndTime = p1;
        return;
    }

    public final void setMaterialStartTime(String p1)
    {
        this.materialStartTime = p1;
        return;
    }

    public final void setMaterialTimeEnabled(int p1)
    {
        this.materialTimeEnabled = p1;
        return;
    }

    public final void setMaterialTitle(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.materialTitle = p2;
        return;
    }

    public final void setMsgs(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.msgs = p2;
        return;
    }

    public final void setPhraserySource(Integer p1)
    {
        this.phraserySource = p1;
        return;
    }

    public final void setPhraseryType(Integer p1)
    {
        this.phraseryType = p1;
        return;
    }

    public final void setSupportMoments(Integer p1)
    {
        this.supportMoments = p1;
        return;
    }

    public final void setUpdateTime(String p1)
    {
        this.updateTime = p1;
        return;
    }

    public final void setUpdateUserName(String p1)
    {
        this.updateUserName = p1;
        return;
    }

    public final void setUpdated(Integer p1)
    {
        this.isUpdated = p1;
        return;
    }

    public final void setUseTime(String p1)
    {
        this.useTime = p1;
        return;
    }

    public final void setUseType(Integer p1)
    {
        this.useType = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("NewPhraseryEntity(id=");
        v0_1.append(this.id);
        v0_1.append(", groupId=");
        v0_1.append(this.groupId);
        v0_1.append(", groupName=");
        v0_1.append(this.groupName);
        v0_1.append(", keywords=");
        v0_1.append(this.keywords);
        v0_1.append(", msgs=");
        v0_1.append(this.msgs);
        v0_1.append(", materialTitle=");
        v0_1.append(this.materialTitle);
        v0_1.append(", materialTimeEnabled=");
        v0_1.append(this.materialTimeEnabled);
        v0_1.append(", materialStartTime=");
        v0_1.append(this.materialStartTime);
        v0_1.append(", materialEndTime=");
        v0_1.append(this.materialEndTime);
        v0_1.append(", supportMoments=");
        v0_1.append(this.supportMoments);
        v0_1.append(", isUpdated=");
        v0_1.append(this.isUpdated);
        v0_1.append(", phraserySource=");
        v0_1.append(this.phraserySource);
        v0_1.append(", phraseryType=");
        v0_1.append(this.phraseryType);
        v0_1.append(", useTime=");
        v0_1.append(this.useTime);
        v0_1.append(", useType=");
        v0_1.append(this.useType);
        v0_1.append(", updateUserName=");
        v0_1.append(this.updateUserName);
        v0_1.append(", createTime=");
        v0_1.append(this.createTime);
        v0_1.append(", updateTime=");
        v0_1.append(this.updateTime);
        v0_1.append(41);
        return v0_1.toString();
    }
}
