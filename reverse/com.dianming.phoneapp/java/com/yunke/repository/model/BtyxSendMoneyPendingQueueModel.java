package com.yunke.repository.model;
public final class BtyxSendMoneyPendingQueueModel {
    private String groupId;
    private String groupName;
    private String id;
    private String inviterWxAlias;
    private String inviterWxId;
    private String inviterWxNickName;
    private String phraseryGroupId;
    private java.util.List phraseryMsgs;
    private int queueType;
    private double redPacketAmount;
    private int status;
    private int triggerCount;
    private String userWxAlias;
    private String userWxId;
    private String userWxNickName;

    public BtyxSendMoneyPendingQueueModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
        return;
    }

    public BtyxSendMoneyPendingQueueModel(String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, int p12, double p13, String p15, int p16, int p17, java.util.List p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "userWxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "userWxAlias");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "userWxNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "inviterWxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "inviterWxAlias");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "inviterWxNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "groupId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "groupName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "phraseryGroupId");
        this.id = p3;
        this.userWxId = p4;
        this.userWxAlias = p5;
        this.userWxNickName = p6;
        this.inviterWxId = p7;
        this.inviterWxAlias = p8;
        this.inviterWxNickName = p9;
        this.groupId = p10;
        this.groupName = p11;
        this.queueType = p12;
        this.redPacketAmount = p13;
        this.phraseryGroupId = p15;
        this.triggerCount = p16;
        this.status = p17;
        this.phraseryMsgs = p18;
        return;
    }

    public synthetic BtyxSendMoneyPendingQueueModel(String p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, int p26, double p27, String p29, int p30, int p31, java.util.List p32, int p33, kotlin.jvm.internal.DefaultConstructorMarker p34)
    {
        String v1_1;
        String v2 = "";
        if ((p33 & 1) == 0) {
            v1_1 = p17;
        } else {
            v1_1 = "";
        }
        String v3_1;
        if ((p33 & 2) == 0) {
            v3_1 = p18;
        } else {
            v3_1 = "";
        }
        String v4_1;
        if ((p33 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = "";
        }
        String v5_1;
        if ((p33 & 8) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = "";
        }
        String v6_1;
        if ((p33 & 16) == 0) {
            v6_1 = p21;
        } else {
            v6_1 = "";
        }
        String v7_1;
        if ((p33 & 32) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = "";
        }
        String v8_1;
        if ((p33 & 64) == 0) {
            v8_1 = p23;
        } else {
            v8_1 = "";
        }
        String v9_1;
        if ((p33 & 128) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = "";
        }
        String v10_1;
        if ((p33 & 256) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = "";
        }
        int v11_1;
        if ((p33 & 512) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = 0;
        }
        double v13_1;
        if ((p33 & 1024) == 0) {
            v13_1 = p27;
        } else {
            v13_1 = 0;
        }
        if ((p33 & 2048) == 0) {
            v2 = p29;
        }
        int v15_2;
        if ((p33 & 4096) == 0) {
            v15_2 = p30;
        } else {
            v15_2 = 0;
        }
        int v12_1;
        if ((p33 & 8192) == 0) {
            v12_1 = p31;
        } else {
            v12_1 = 0;
        }
        java.util.List v33_1;
        if ((p33 & 16384) == 0) {
            v33_1 = p32;
        } else {
            v33_1 = 0;
        }
        this(v1_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v13_1, v2, v15_2, v12_1, v33_1);
        return;
    }

    public static synthetic com.yunke.repository.model.BtyxSendMoneyPendingQueueModel copy$default(com.yunke.repository.model.BtyxSendMoneyPendingQueueModel p16, String p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, int p26, double p27, String p29, int p30, int p31, java.util.List p32, int p33, Object p34)
    {
        int v2_1;
        if ((p33 & 1) == 0) {
            v2_1 = p17;
        } else {
            v2_1 = p16.id;
        }
        String v3_1;
        if ((p33 & 2) == 0) {
            v3_1 = p18;
        } else {
            v3_1 = p16.userWxId;
        }
        String v4_1;
        if ((p33 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = p16.userWxAlias;
        }
        String v5_1;
        if ((p33 & 8) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = p16.userWxNickName;
        }
        String v6_1;
        if ((p33 & 16) == 0) {
            v6_1 = p21;
        } else {
            v6_1 = p16.inviterWxId;
        }
        String v7_1;
        if ((p33 & 32) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = p16.inviterWxAlias;
        }
        String v8_1;
        if ((p33 & 64) == 0) {
            v8_1 = p23;
        } else {
            v8_1 = p16.inviterWxNickName;
        }
        String v9_1;
        if ((p33 & 128) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = p16.groupId;
        }
        String v10_1;
        if ((p33 & 256) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = p16.groupName;
        }
        int v11_1;
        if ((p33 & 512) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = p16.queueType;
        }
        double v12_1;
        if ((p33 & 1024) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = p16.redPacketAmount;
        }
        String v14_1;
        if ((p33 & 2048) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = p16.phraseryGroupId;
        }
        int v15_1;
        if ((p33 & 4096) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = p16.triggerCount;
        }
        int v2_3;
        if ((p33 & 8192) == 0) {
            v2_3 = p31;
        } else {
            v2_3 = p16.status;
        }
        java.util.List v33_1;
        if ((p33 & 16384) == 0) {
            v33_1 = p32;
        } else {
            v33_1 = p16.phraseryMsgs;
        }
        return p16.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v14_1, v15_1, v2_3, v33_1);
    }

    public final String component1()
    {
        return this.id;
    }

    public final int component10()
    {
        return this.queueType;
    }

    public final double component11()
    {
        return this.redPacketAmount;
    }

    public final String component12()
    {
        return this.phraseryGroupId;
    }

    public final int component13()
    {
        return this.triggerCount;
    }

    public final int component14()
    {
        return this.status;
    }

    public final java.util.List component15()
    {
        return this.phraseryMsgs;
    }

    public final String component2()
    {
        return this.userWxId;
    }

    public final String component3()
    {
        return this.userWxAlias;
    }

    public final String component4()
    {
        return this.userWxNickName;
    }

    public final String component5()
    {
        return this.inviterWxId;
    }

    public final String component6()
    {
        return this.inviterWxAlias;
    }

    public final String component7()
    {
        return this.inviterWxNickName;
    }

    public final String component8()
    {
        return this.groupId;
    }

    public final String component9()
    {
        return this.groupName;
    }

    public final com.yunke.repository.model.BtyxSendMoneyPendingQueueModel copy(String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, int p28, double p29, String p31, int p32, int p33, java.util.List p34)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "userWxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "userWxAlias");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "userWxNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "inviterWxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "inviterWxAlias");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "inviterWxNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "groupId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "groupName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "phraseryGroupId");
        return new com.yunke.repository.model.BtyxSendMoneyPendingQueueModel(p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p31, p32, p33, p34);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.repository.model.BtyxSendMoneyPendingQueueModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) p8).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userWxId, ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) p8).userWxId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.userWxAlias, ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) p8).userWxAlias)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.userWxNickName, ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) p8).userWxNickName)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.inviterWxId, ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) p8).inviterWxId)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.inviterWxAlias, ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) p8).inviterWxAlias)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.inviterWxNickName, ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) p8).inviterWxNickName)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupId, ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) p8).groupId)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupName, ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) p8).groupName)) {
                                                    if (this.queueType == ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) p8).queueType) {
                                                        if (Double.compare(this.redPacketAmount, ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) p8).redPacketAmount) == 0) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.phraseryGroupId, ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) p8).phraseryGroupId)) {
                                                                if (this.triggerCount == ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) p8).triggerCount) {
                                                                    if (this.status == ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) p8).status) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.phraseryMsgs, ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) p8).phraseryMsgs)) {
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

    public final String getInviterWxAlias()
    {
        return this.inviterWxAlias;
    }

    public final String getInviterWxId()
    {
        return this.inviterWxId;
    }

    public final String getInviterWxNickName()
    {
        return this.inviterWxNickName;
    }

    public final String getPhraseryGroupId()
    {
        return this.phraseryGroupId;
    }

    public final java.util.List getPhraseryMsgs()
    {
        return this.phraseryMsgs;
    }

    public final int getQueueType()
    {
        return this.queueType;
    }

    public final double getRedPacketAmount()
    {
        return this.redPacketAmount;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public final int getTriggerCount()
    {
        return this.triggerCount;
    }

    public final String getUserWxAlias()
    {
        return this.userWxAlias;
    }

    public final String getUserWxId()
    {
        return this.userWxId;
    }

    public final String getUserWxNickName()
    {
        return this.userWxNickName;
    }

    public int hashCode()
    {
        int v1_26;
        int v0_26 = (((((((((((((((((((((((((((this.id.hashCode() * 31) + this.userWxId.hashCode()) * 31) + this.userWxAlias.hashCode()) * 31) + this.userWxNickName.hashCode()) * 31) + this.inviterWxId.hashCode()) * 31) + this.inviterWxAlias.hashCode()) * 31) + this.inviterWxNickName.hashCode()) * 31) + this.groupId.hashCode()) * 31) + this.groupName.hashCode()) * 31) + Integer.hashCode(this.queueType)) * 31) + Double.hashCode(this.redPacketAmount)) * 31) + this.phraseryGroupId.hashCode()) * 31) + Integer.hashCode(this.triggerCount)) * 31) + Integer.hashCode(this.status)) * 31);
        int v1_25 = this.phraseryMsgs;
        if (v1_25 != 0) {
            v1_26 = v1_25.hashCode();
        } else {
            v1_26 = 0;
        }
        return (v0_26 + v1_26);
    }

    public final void setGroupId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.groupId = p2;
        return;
    }

    public final void setGroupName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.groupName = p2;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setInviterWxAlias(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.inviterWxAlias = p2;
        return;
    }

    public final void setInviterWxId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.inviterWxId = p2;
        return;
    }

    public final void setInviterWxNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.inviterWxNickName = p2;
        return;
    }

    public final void setPhraseryGroupId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.phraseryGroupId = p2;
        return;
    }

    public final void setPhraseryMsgs(java.util.List p1)
    {
        this.phraseryMsgs = p1;
        return;
    }

    public final void setQueueType(int p1)
    {
        this.queueType = p1;
        return;
    }

    public final void setRedPacketAmount(double p1)
    {
        this.redPacketAmount = p1;
        return;
    }

    public final void setStatus(int p1)
    {
        this.status = p1;
        return;
    }

    public final void setTriggerCount(int p1)
    {
        this.triggerCount = p1;
        return;
    }

    public final void setUserWxAlias(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.userWxAlias = p2;
        return;
    }

    public final void setUserWxId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.userWxId = p2;
        return;
    }

    public final void setUserWxNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.userWxNickName = p2;
        return;
    }

    public String toString()
    {
        String v1_0 = this.id;
        String v2 = this.userWxId;
        String v3 = this.userWxAlias;
        String v4 = this.userWxNickName;
        String v5 = this.inviterWxId;
        String v6 = this.inviterWxAlias;
        String v7 = this.inviterWxNickName;
        String v8 = this.groupId;
        String v9 = this.groupName;
        int v10 = this.queueType;
        double v11 = this.redPacketAmount;
        String v13 = this.phraseryGroupId;
        int v14 = this.triggerCount;
        int v16 = this.status;
        String v15_1 = this.phraseryMsgs;
        String v0_2 = new StringBuilder();
        java.util.List v17 = v15_1;
        v0_2.append("BtyxSendMoneyPendingQueueModel(id=");
        v0_2.append(v1_0);
        v0_2.append(", userWxId=");
        v0_2.append(v2);
        v0_2.append(", userWxAlias=");
        v0_2.append(v3);
        v0_2.append(", userWxNickName=");
        v0_2.append(v4);
        v0_2.append(", inviterWxId=");
        v0_2.append(v5);
        v0_2.append(", inviterWxAlias=");
        v0_2.append(v6);
        v0_2.append(", inviterWxNickName=");
        v0_2.append(v7);
        v0_2.append(", groupId=");
        v0_2.append(v8);
        v0_2.append(", groupName=");
        v0_2.append(v9);
        v0_2.append(", queueType=");
        v0_2.append(v10);
        v0_2.append(", redPacketAmount=");
        v0_2.append(v11);
        v0_2.append(", phraseryGroupId=");
        v0_2.append(v13);
        v0_2.append(", triggerCount=");
        v0_2.append(v14);
        v0_2.append(", status=");
        v0_2.append(v16);
        v0_2.append(", phraseryMsgs=");
        v0_2.append(v17);
        v0_2.append(")");
        return v0_2.toString();
    }
}
