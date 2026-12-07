package com.yunke.helper.entity;
public final class AggregateChatAllEntity {
    public static final int $stable = 8;
    private Integer friendType;
    private String friendWechatNumber;
    private String id;
    private boolean isSend;
    private int mainType;
    private java.util.List msgContentList;
    private String nickName;
    private String phoneInfo;
    private String receiverWechatId;
    private String remarkInfo;
    private int sendStatus;
    private String senderWechatId;
    private String userId;
    private String wechatNumber;
    private Integer wechatType;

    static AggregateChatAllEntity()
    {
        return;
    }

    public AggregateChatAllEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
        return;
    }

    public AggregateChatAllEntity(String p1, String p2, Integer p3, Integer p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, java.util.List p12, boolean p13, int p14, int p15)
    {
        this.userId = p1;
        this.id = p2;
        this.friendType = p3;
        this.wechatType = p4;
        this.receiverWechatId = p5;
        this.friendWechatNumber = p6;
        this.phoneInfo = p7;
        this.remarkInfo = p8;
        this.nickName = p9;
        this.senderWechatId = p10;
        this.wechatNumber = p11;
        this.msgContentList = p12;
        this.isSend = p13;
        this.sendStatus = p14;
        this.mainType = p15;
        return;
    }

    public synthetic AggregateChatAllEntity(String p17, String p18, Integer p19, Integer p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, java.util.List p28, boolean p29, int p30, int p31, int p32, kotlin.jvm.internal.DefaultConstructorMarker p33)
    {
        String v1_1;
        String v2 = "";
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
        Integer v4_1;
        if ((p32 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = Integer.valueOf(1);
        }
        Integer v5_1;
        if ((p32 & 8) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = Integer.valueOf(1);
        }
        String v6_2;
        if ((p32 & 16) == 0) {
            v6_2 = p21;
        } else {
            v6_2 = "";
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
            v2 = p27;
        }
        java.util.List v12_2;
        if ((p32 & 2048) == 0) {
            v12_2 = p28;
        } else {
            v12_2 = 0;
        }
        boolean v13_1;
        if ((p32 & 4096) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = 0;
        }
        int v15_1;
        if ((p32 & 8192) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = 0;
        }
        int v32_1;
        if ((p32 & 16384) == 0) {
            v32_1 = p31;
        } else {
            v32_1 = 0;
        }
        this(v1_1, v3_1, v4_1, v5_1, v6_2, v7_1, v8_1, v9_1, v10_1, v11_1, v2, v12_2, v13_1, v15_1, v32_1);
        return;
    }

    public static synthetic com.yunke.helper.entity.AggregateChatAllEntity copy$default(com.yunke.helper.entity.AggregateChatAllEntity p16, String p17, String p18, Integer p19, Integer p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, java.util.List p28, boolean p29, int p30, int p31, int p32, Object p33)
    {
        String v2_1;
        if ((p32 & 1) == 0) {
            v2_1 = p17;
        } else {
            v2_1 = p16.userId;
        }
        String v3_1;
        if ((p32 & 2) == 0) {
            v3_1 = p18;
        } else {
            v3_1 = p16.id;
        }
        Integer v4_1;
        if ((p32 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = p16.friendType;
        }
        Integer v5_1;
        if ((p32 & 8) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = p16.wechatType;
        }
        String v6_1;
        if ((p32 & 16) == 0) {
            v6_1 = p21;
        } else {
            v6_1 = p16.receiverWechatId;
        }
        String v7_1;
        if ((p32 & 32) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = p16.friendWechatNumber;
        }
        String v8_1;
        if ((p32 & 64) == 0) {
            v8_1 = p23;
        } else {
            v8_1 = p16.phoneInfo;
        }
        String v9_1;
        if ((p32 & 128) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = p16.remarkInfo;
        }
        String v10_1;
        if ((p32 & 256) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = p16.nickName;
        }
        String v11_1;
        if ((p32 & 512) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = p16.senderWechatId;
        }
        String v12_1;
        if ((p32 & 1024) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = p16.wechatNumber;
        }
        java.util.List v13_1;
        if ((p32 & 2048) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = p16.msgContentList;
        }
        boolean v14_1;
        if ((p32 & 4096) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = p16.isSend;
        }
        int v15_1;
        if ((p32 & 8192) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = p16.sendStatus;
        }
        int v32_1;
        if ((p32 & 16384) == 0) {
            v32_1 = p31;
        } else {
            v32_1 = p16.mainType;
        }
        return p16.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v32_1);
    }

    public final String component1()
    {
        return this.userId;
    }

    public final String component10()
    {
        return this.senderWechatId;
    }

    public final String component11()
    {
        return this.wechatNumber;
    }

    public final java.util.List component12()
    {
        return this.msgContentList;
    }

    public final boolean component13()
    {
        return this.isSend;
    }

    public final int component14()
    {
        return this.sendStatus;
    }

    public final int component15()
    {
        return this.mainType;
    }

    public final String component2()
    {
        return this.id;
    }

    public final Integer component3()
    {
        return this.friendType;
    }

    public final Integer component4()
    {
        return this.wechatType;
    }

    public final String component5()
    {
        return this.receiverWechatId;
    }

    public final String component6()
    {
        return this.friendWechatNumber;
    }

    public final String component7()
    {
        return this.phoneInfo;
    }

    public final String component8()
    {
        return this.remarkInfo;
    }

    public final String component9()
    {
        return this.nickName;
    }

    public final com.yunke.helper.entity.AggregateChatAllEntity copy(String p17, String p18, Integer p19, Integer p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, java.util.List p28, boolean p29, int p30, int p31)
    {
        return new com.yunke.helper.entity.AggregateChatAllEntity(p17, p18, p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.entity.AggregateChatAllEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.helper.entity.AggregateChatAllEntity) p5).userId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.helper.entity.AggregateChatAllEntity) p5).id)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.friendType, ((com.yunke.helper.entity.AggregateChatAllEntity) p5).friendType)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.wechatType, ((com.yunke.helper.entity.AggregateChatAllEntity) p5).wechatType)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.receiverWechatId, ((com.yunke.helper.entity.AggregateChatAllEntity) p5).receiverWechatId)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.friendWechatNumber, ((com.yunke.helper.entity.AggregateChatAllEntity) p5).friendWechatNumber)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.phoneInfo, ((com.yunke.helper.entity.AggregateChatAllEntity) p5).phoneInfo)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.remarkInfo, ((com.yunke.helper.entity.AggregateChatAllEntity) p5).remarkInfo)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.nickName, ((com.yunke.helper.entity.AggregateChatAllEntity) p5).nickName)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.senderWechatId, ((com.yunke.helper.entity.AggregateChatAllEntity) p5).senderWechatId)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.wechatNumber, ((com.yunke.helper.entity.AggregateChatAllEntity) p5).wechatNumber)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgContentList, ((com.yunke.helper.entity.AggregateChatAllEntity) p5).msgContentList)) {
                                                                if (this.isSend == ((com.yunke.helper.entity.AggregateChatAllEntity) p5).isSend) {
                                                                    if (this.sendStatus == ((com.yunke.helper.entity.AggregateChatAllEntity) p5).sendStatus) {
                                                                        if (this.mainType == ((com.yunke.helper.entity.AggregateChatAllEntity) p5).mainType) {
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

    public final Integer getFriendType()
    {
        return this.friendType;
    }

    public final String getFriendWechatNumber()
    {
        return this.friendWechatNumber;
    }

    public final String getId()
    {
        return this.id;
    }

    public final int getMainType()
    {
        return this.mainType;
    }

    public final java.util.List getMsgContentList()
    {
        return this.msgContentList;
    }

    public final String getNickName()
    {
        return this.nickName;
    }

    public final String getPhoneInfo()
    {
        return this.phoneInfo;
    }

    public final String getReceiverWechatId()
    {
        return this.receiverWechatId;
    }

    public final String getRemarkInfo()
    {
        return this.remarkInfo;
    }

    public final int getSendStatus()
    {
        return this.sendStatus;
    }

    public final String getSenderWechatId()
    {
        return this.senderWechatId;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final String getWechatNumber()
    {
        return this.wechatNumber;
    }

    public final Integer getWechatType()
    {
        return this.wechatType;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.userId;
        int v1_0 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        java.util.List v2_0;
        int v0_16 = (v0_9 * 31);
        java.util.List v2_17 = this.id;
        if (v2_17 != null) {
            v2_0 = v2_17.hashCode();
        } else {
            v2_0 = 0;
        }
        java.util.List v2_2;
        int v0_2 = ((v0_16 + v2_0) * 31);
        java.util.List v2_1 = this.friendType;
        if (v2_1 != null) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        java.util.List v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        java.util.List v2_3 = this.wechatType;
        if (v2_3 != null) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        java.util.List v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        java.util.List v2_5 = this.receiverWechatId;
        if (v2_5 != null) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        java.util.List v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        java.util.List v2_7 = this.friendWechatNumber;
        if (v2_7 != null) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        java.util.List v2_10;
        int v0_11 = ((v0_8 + v2_8) * 31);
        java.util.List v2_9 = this.phoneInfo;
        if (v2_9 != null) {
            v2_10 = v2_9.hashCode();
        } else {
            v2_10 = 0;
        }
        java.util.List v2_12;
        int v0_13 = ((v0_11 + v2_10) * 31);
        java.util.List v2_11 = this.remarkInfo;
        if (v2_11 != null) {
            v2_12 = v2_11.hashCode();
        } else {
            v2_12 = 0;
        }
        java.util.List v2_14;
        int v0_15 = ((v0_13 + v2_12) * 31);
        java.util.List v2_13 = this.nickName;
        if (v2_13 != null) {
            v2_14 = v2_13.hashCode();
        } else {
            v2_14 = 0;
        }
        java.util.List v2_16;
        int v0_18 = ((v0_15 + v2_14) * 31);
        java.util.List v2_15 = this.senderWechatId;
        if (v2_15 != null) {
            v2_16 = v2_15.hashCode();
        } else {
            v2_16 = 0;
        }
        java.util.List v2_19;
        int v0_20 = ((v0_18 + v2_16) * 31);
        java.util.List v2_18 = this.wechatNumber;
        if (v2_18 != null) {
            v2_19 = v2_18.hashCode();
        } else {
            v2_19 = 0;
        }
        int v0_22 = ((v0_20 + v2_19) * 31);
        java.util.List v2_20 = this.msgContentList;
        if (v2_20 != null) {
            v1_0 = v2_20.hashCode();
        }
        int v1_1 = this.isSend;
        if (v1_1 != 0) {
            v1_1 = 1;
        }
        return (((((((v0_22 + v1_0) * 31) + v1_1) * 31) + Integer.hashCode(this.sendStatus)) * 31) + Integer.hashCode(this.mainType));
    }

    public final boolean isSend()
    {
        return this.isSend;
    }

    public final void setFriendType(Integer p1)
    {
        this.friendType = p1;
        return;
    }

    public final void setFriendWechatNumber(String p1)
    {
        this.friendWechatNumber = p1;
        return;
    }

    public final void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public final void setMainType(int p1)
    {
        this.mainType = p1;
        return;
    }

    public final void setMsgContentList(java.util.List p1)
    {
        this.msgContentList = p1;
        return;
    }

    public final void setNickName(String p1)
    {
        this.nickName = p1;
        return;
    }

    public final void setPhoneInfo(String p1)
    {
        this.phoneInfo = p1;
        return;
    }

    public final void setReceiverWechatId(String p1)
    {
        this.receiverWechatId = p1;
        return;
    }

    public final void setRemarkInfo(String p1)
    {
        this.remarkInfo = p1;
        return;
    }

    public final void setSend(boolean p1)
    {
        this.isSend = p1;
        return;
    }

    public final void setSendStatus(int p1)
    {
        this.sendStatus = p1;
        return;
    }

    public final void setSenderWechatId(String p1)
    {
        this.senderWechatId = p1;
        return;
    }

    public final void setUserId(String p1)
    {
        this.userId = p1;
        return;
    }

    public final void setWechatNumber(String p1)
    {
        this.wechatNumber = p1;
        return;
    }

    public final void setWechatType(Integer p1)
    {
        this.wechatType = p1;
        return;
    }

    public String toString()
    {
        String v1_0 = this.userId;
        String v2 = this.id;
        Integer v3 = this.friendType;
        Integer v4 = this.wechatType;
        String v5 = this.receiverWechatId;
        String v6 = this.friendWechatNumber;
        String v7 = this.phoneInfo;
        String v8 = this.remarkInfo;
        String v9 = this.nickName;
        String v10 = this.senderWechatId;
        String v11 = this.wechatNumber;
        java.util.List v12 = this.msgContentList;
        boolean v13 = this.isSend;
        int v14 = this.sendStatus;
        String v15_0 = this.mainType;
        String v0_2 = new StringBuilder();
        int v16 = v15_0;
        v0_2.append("AggregateChatAllEntity(userId=");
        v0_2.append(v1_0);
        v0_2.append(", id=");
        v0_2.append(v2);
        v0_2.append(", friendType=");
        v0_2.append(v3);
        v0_2.append(", wechatType=");
        v0_2.append(v4);
        v0_2.append(", receiverWechatId=");
        v0_2.append(v5);
        v0_2.append(", friendWechatNumber=");
        v0_2.append(v6);
        v0_2.append(", phoneInfo=");
        v0_2.append(v7);
        v0_2.append(", remarkInfo=");
        v0_2.append(v8);
        v0_2.append(", nickName=");
        v0_2.append(v9);
        v0_2.append(", senderWechatId=");
        v0_2.append(v10);
        v0_2.append(", wechatNumber=");
        v0_2.append(v11);
        v0_2.append(", msgContentList=");
        v0_2.append(v12);
        v0_2.append(", isSend=");
        v0_2.append(v13);
        v0_2.append(", sendStatus=");
        v0_2.append(v14);
        v0_2.append(", mainType=");
        v0_2.append(v16);
        v0_2.append(")");
        return v0_2.toString();
    }
}
