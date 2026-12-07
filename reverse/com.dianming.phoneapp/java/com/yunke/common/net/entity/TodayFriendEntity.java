package com.yunke.common.net.entity;
public final class TodayFriendEntity implements x2.b {
    private String addTime;
    private Integer addType;
    private String alias;
    private String applyMsg;
    private String friendWxId;
    private String fromType;
    private String fromTypeDesc;
    private Integer gender;
    private String headUrl;
    private String labels;
    private String lastChatTime;
    private String nickName;
    private String remark;

    public TodayFriendEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8191, 0);
        return;
    }

    public TodayFriendEntity(String p1, String p2, String p3, String p4, Integer p5, String p6, String p7, String p8, String p9, String p10, Integer p11, String p12, String p13)
    {
        this.friendWxId = p1;
        this.nickName = p2;
        this.alias = p3;
        this.remark = p4;
        this.gender = p5;
        this.headUrl = p6;
        this.labels = p7;
        this.fromType = p8;
        this.addTime = p9;
        this.lastChatTime = p10;
        this.addType = p11;
        this.applyMsg = p12;
        this.fromTypeDesc = p13;
        return;
    }

    public synthetic TodayFriendEntity(String p14, String p15, String p16, String p17, Integer p18, String p19, String p20, String p21, String p22, String p23, Integer p24, String p25, String p26, int p27, kotlin.jvm.internal.DefaultConstructorMarker p28)
    {
        if ((p27 & 1) != 0) {
            p14 = 0;
        }
        String v1_2;
        if ((p27 & 2) == 0) {
            v1_2 = p15;
        } else {
            v1_2 = 0;
        }
        String v3_0;
        if ((p27 & 4) == 0) {
            v3_0 = p16;
        } else {
            v3_0 = 0;
        }
        String v4_1;
        if ((p27 & 8) == 0) {
            v4_1 = p17;
        } else {
            v4_1 = 0;
        }
        Integer v5_1;
        if ((p27 & 16) == 0) {
            v5_1 = p18;
        } else {
            v5_1 = 0;
        }
        String v6_1;
        if ((p27 & 32) == 0) {
            v6_1 = p19;
        } else {
            v6_1 = 0;
        }
        String v7_1;
        if ((p27 & 64) == 0) {
            v7_1 = p20;
        } else {
            v7_1 = 0;
        }
        String v8_1;
        if ((p27 & 128) == 0) {
            v8_1 = p21;
        } else {
            v8_1 = 0;
        }
        String v9_1;
        if ((p27 & 256) == 0) {
            v9_1 = p22;
        } else {
            v9_1 = 0;
        }
        String v10_1;
        if ((p27 & 512) == 0) {
            v10_1 = p23;
        } else {
            v10_1 = 0;
        }
        Integer v11_1;
        if ((p27 & 1024) == 0) {
            v11_1 = p24;
        } else {
            v11_1 = 0;
        }
        String v12_1;
        if ((p27 & 2048) == 0) {
            v12_1 = p25;
        } else {
            v12_1 = 0;
        }
        String v27_1;
        if ((p27 & 4096) == 0) {
            v27_1 = p26;
        } else {
            v27_1 = 0;
        }
        this(p14, v1_2, v3_0, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v27_1);
        return;
    }

    public static synthetic com.yunke.common.net.entity.TodayFriendEntity copy$default(com.yunke.common.net.entity.TodayFriendEntity p12, String p13, String p14, String p15, String p16, Integer p17, String p18, String p19, String p20, String p21, String p22, Integer p23, String p24, String p25, int p26, Object p27)
    {
        if ((p26 & 1) != 0) {
            p13 = p12.friendWxId;
        }
        String v1_2;
        if ((p26 & 2) == 0) {
            v1_2 = p14;
        } else {
            v1_2 = p12.nickName;
        }
        String v2_0;
        if ((p26 & 4) == 0) {
            v2_0 = p15;
        } else {
            v2_0 = p12.alias;
        }
        String v3_1;
        if ((p26 & 8) == 0) {
            v3_1 = p16;
        } else {
            v3_1 = p12.remark;
        }
        Integer v4_1;
        if ((p26 & 16) == 0) {
            v4_1 = p17;
        } else {
            v4_1 = p12.gender;
        }
        String v5_1;
        if ((p26 & 32) == 0) {
            v5_1 = p18;
        } else {
            v5_1 = p12.headUrl;
        }
        String v6_1;
        if ((p26 & 64) == 0) {
            v6_1 = p19;
        } else {
            v6_1 = p12.labels;
        }
        String v7_1;
        if ((p26 & 128) == 0) {
            v7_1 = p20;
        } else {
            v7_1 = p12.fromType;
        }
        String v8_1;
        if ((p26 & 256) == 0) {
            v8_1 = p21;
        } else {
            v8_1 = p12.addTime;
        }
        String v9_1;
        if ((p26 & 512) == 0) {
            v9_1 = p22;
        } else {
            v9_1 = p12.lastChatTime;
        }
        Integer v10_1;
        if ((p26 & 1024) == 0) {
            v10_1 = p23;
        } else {
            v10_1 = p12.addType;
        }
        String v11_1;
        if ((p26 & 2048) == 0) {
            v11_1 = p24;
        } else {
            v11_1 = p12.applyMsg;
        }
        if ((p26 & 4096) == 0) {
            p27 = p25;
        } else {
            p27 = p12.fromTypeDesc;
        }
        return p12.copy(p13, v1_2, v2_0, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, p27);
    }

    public final String component1()
    {
        return this.friendWxId;
    }

    public final String component10()
    {
        return this.lastChatTime;
    }

    public final Integer component11()
    {
        return this.addType;
    }

    public final String component12()
    {
        return this.applyMsg;
    }

    public final String component13()
    {
        return this.fromTypeDesc;
    }

    public final String component2()
    {
        return this.nickName;
    }

    public final String component3()
    {
        return this.alias;
    }

    public final String component4()
    {
        return this.remark;
    }

    public final Integer component5()
    {
        return this.gender;
    }

    public final String component6()
    {
        return this.headUrl;
    }

    public final String component7()
    {
        return this.labels;
    }

    public final String component8()
    {
        return this.fromType;
    }

    public final String component9()
    {
        return this.addTime;
    }

    public final com.yunke.common.net.entity.TodayFriendEntity copy(String p15, String p16, String p17, String p18, Integer p19, String p20, String p21, String p22, String p23, String p24, Integer p25, String p26, String p27)
    {
        return new com.yunke.common.net.entity.TodayFriendEntity(p15, p16, p17, p18, p19, p20, p21, p22, p23, p24, p25, p26, p27);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.TodayFriendEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.friendWxId, ((com.yunke.common.net.entity.TodayFriendEntity) p5).friendWxId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.nickName, ((com.yunke.common.net.entity.TodayFriendEntity) p5).nickName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.alias, ((com.yunke.common.net.entity.TodayFriendEntity) p5).alias)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.remark, ((com.yunke.common.net.entity.TodayFriendEntity) p5).remark)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.gender, ((com.yunke.common.net.entity.TodayFriendEntity) p5).gender)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.headUrl, ((com.yunke.common.net.entity.TodayFriendEntity) p5).headUrl)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.labels, ((com.yunke.common.net.entity.TodayFriendEntity) p5).labels)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.fromType, ((com.yunke.common.net.entity.TodayFriendEntity) p5).fromType)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.addTime, ((com.yunke.common.net.entity.TodayFriendEntity) p5).addTime)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.lastChatTime, ((com.yunke.common.net.entity.TodayFriendEntity) p5).lastChatTime)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.addType, ((com.yunke.common.net.entity.TodayFriendEntity) p5).addType)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.applyMsg, ((com.yunke.common.net.entity.TodayFriendEntity) p5).applyMsg)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.fromTypeDesc, ((com.yunke.common.net.entity.TodayFriendEntity) p5).fromTypeDesc)) {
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

    public final String getAddTime()
    {
        return this.addTime;
    }

    public final Integer getAddType()
    {
        return this.addType;
    }

    public final String getAlias()
    {
        return this.alias;
    }

    public final String getApplyMsg()
    {
        return this.applyMsg;
    }

    public final String getFriendWxId()
    {
        return this.friendWxId;
    }

    public final String getFromType()
    {
        return this.fromType;
    }

    public final String getFromTypeDesc()
    {
        return this.fromTypeDesc;
    }

    public final Integer getGender()
    {
        return this.gender;
    }

    public final String getHeadUrl()
    {
        return this.headUrl;
    }

    public final String getLabels()
    {
        return this.labels;
    }

    public final String getLastChatTime()
    {
        return this.lastChatTime;
    }

    public final String getNickName()
    {
        return this.nickName;
    }

    public final String getRemark()
    {
        return this.remark;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.friendWxId;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        String v2_0;
        int v0_16 = (v0_9 * 31);
        String v2_17 = this.nickName;
        if (v2_17 != null) {
            v2_0 = v2_17.hashCode();
        } else {
            v2_0 = 0;
        }
        String v2_2;
        int v0_2 = ((v0_16 + v2_0) * 31);
        String v2_1 = this.alias;
        if (v2_1 != null) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        String v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        String v2_3 = this.remark;
        if (v2_3 != null) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        String v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        String v2_5 = this.gender;
        if (v2_5 != null) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        String v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        String v2_7 = this.headUrl;
        if (v2_7 != null) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        String v2_10;
        int v0_11 = ((v0_8 + v2_8) * 31);
        String v2_9 = this.labels;
        if (v2_9 != null) {
            v2_10 = v2_9.hashCode();
        } else {
            v2_10 = 0;
        }
        String v2_12;
        int v0_13 = ((v0_11 + v2_10) * 31);
        String v2_11 = this.fromType;
        if (v2_11 != null) {
            v2_12 = v2_11.hashCode();
        } else {
            v2_12 = 0;
        }
        String v2_14;
        int v0_15 = ((v0_13 + v2_12) * 31);
        String v2_13 = this.addTime;
        if (v2_13 != null) {
            v2_14 = v2_13.hashCode();
        } else {
            v2_14 = 0;
        }
        String v2_16;
        int v0_18 = ((v0_15 + v2_14) * 31);
        String v2_15 = this.lastChatTime;
        if (v2_15 != null) {
            v2_16 = v2_15.hashCode();
        } else {
            v2_16 = 0;
        }
        String v2_19;
        int v0_20 = ((v0_18 + v2_16) * 31);
        String v2_18 = this.addType;
        if (v2_18 != null) {
            v2_19 = v2_18.hashCode();
        } else {
            v2_19 = 0;
        }
        String v2_21;
        int v0_22 = ((v0_20 + v2_19) * 31);
        String v2_20 = this.applyMsg;
        if (v2_20 != null) {
            v2_21 = v2_20.hashCode();
        } else {
            v2_21 = 0;
        }
        int v0_24 = ((v0_22 + v2_21) * 31);
        String v2_22 = this.fromTypeDesc;
        if (v2_22 != null) {
            v1 = v2_22.hashCode();
        }
        return (v0_24 + v1);
    }

    public final void setAddTime(String p1)
    {
        this.addTime = p1;
        return;
    }

    public final void setAddType(Integer p1)
    {
        this.addType = p1;
        return;
    }

    public final void setAlias(String p1)
    {
        this.alias = p1;
        return;
    }

    public final void setApplyMsg(String p1)
    {
        this.applyMsg = p1;
        return;
    }

    public final void setFriendWxId(String p1)
    {
        this.friendWxId = p1;
        return;
    }

    public final void setFromType(String p1)
    {
        this.fromType = p1;
        return;
    }

    public final void setFromTypeDesc(String p1)
    {
        this.fromTypeDesc = p1;
        return;
    }

    public final void setGender(Integer p1)
    {
        this.gender = p1;
        return;
    }

    public final void setHeadUrl(String p1)
    {
        this.headUrl = p1;
        return;
    }

    public final void setLabels(String p1)
    {
        this.labels = p1;
        return;
    }

    public final void setLastChatTime(String p1)
    {
        this.lastChatTime = p1;
        return;
    }

    public final void setNickName(String p1)
    {
        this.nickName = p1;
        return;
    }

    public final void setRemark(String p1)
    {
        this.remark = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("TodayFriendEntity(friendWxId=");
        v0_1.append(this.friendWxId);
        v0_1.append(", nickName=");
        v0_1.append(this.nickName);
        v0_1.append(", alias=");
        v0_1.append(this.alias);
        v0_1.append(", remark=");
        v0_1.append(this.remark);
        v0_1.append(", gender=");
        v0_1.append(this.gender);
        v0_1.append(", headUrl=");
        v0_1.append(this.headUrl);
        v0_1.append(", labels=");
        v0_1.append(this.labels);
        v0_1.append(", fromType=");
        v0_1.append(this.fromType);
        v0_1.append(", addTime=");
        v0_1.append(this.addTime);
        v0_1.append(", lastChatTime=");
        v0_1.append(this.lastChatTime);
        v0_1.append(", addType=");
        v0_1.append(this.addType);
        v0_1.append(", applyMsg=");
        v0_1.append(this.applyMsg);
        v0_1.append(", fromTypeDesc=");
        v0_1.append(this.fromTypeDesc);
        v0_1.append(41);
        return v0_1.toString();
    }
}
