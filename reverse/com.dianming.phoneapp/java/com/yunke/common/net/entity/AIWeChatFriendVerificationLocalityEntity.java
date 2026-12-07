package com.yunke.common.net.entity;
public final class AIWeChatFriendVerificationLocalityEntity {
    private String endTime;
    private long endTimeLong;
    private String friendName;
    private String friendNameEnd;
    private String id;
    private boolean isAutoSend;
    private boolean isRemarksStart;
    private String label;
    private java.util.List msgList;
    private String remarks;
    private String startTime;
    private long startTimeLong;
    private String thirdUserId;
    private String thirdUserName;

    public AIWeChatFriendVerificationLocalityEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16383, 0);
        return;
    }

    public AIWeChatFriendVerificationLocalityEntity(String p9, String p10, String p11, long p12, long p14, String p16, String p17, String p18, String p19, String p20, String p21, boolean p22, boolean p23, java.util.List p24)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "startTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "endTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "remarks");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "friendName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "thirdUserName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "friendNameEnd");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "msgList");
        this.id = p9;
        this.startTime = p10;
        this.endTime = p11;
        this.startTimeLong = p12;
        this.endTimeLong = p14;
        this.label = p16;
        this.remarks = p17;
        this.friendName = p18;
        this.thirdUserId = p19;
        this.thirdUserName = p20;
        this.friendNameEnd = p21;
        this.isRemarksStart = p22;
        this.isAutoSend = p23;
        this.msgList = p24;
        return;
    }

    public synthetic AIWeChatFriendVerificationLocalityEntity(String p17, String p18, String p19, long p20, long p22, String p24, String p25, String p26, String p27, String p28, String p29, boolean p30, boolean p31, java.util.List p32, int p33, kotlin.jvm.internal.DefaultConstructorMarker p34)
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
        long v8;
        long v6 = 0;
        if ((p33 & 8) == 0) {
            v8 = p20;
        } else {
            v8 = 0;
        }
        if ((p33 & 16) == 0) {
            v6 = p22;
        }
        String v5_3;
        if ((p33 & 32) == 0) {
            v5_3 = p24;
        } else {
            v5_3 = "";
        }
        String v10_1;
        if ((p33 & 64) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = "";
        }
        String v11_1;
        if ((p33 & 128) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = "";
        }
        String v12_1;
        if ((p33 & 256) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = "";
        }
        String v13_1;
        if ((p33 & 512) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = "";
        }
        if ((p33 & 1024) == 0) {
            v2 = p29;
        }
        boolean v14_2;
        if ((p33 & 2048) == 0) {
            v14_2 = p30;
        } else {
            v14_2 = 0;
        }
        boolean v15_1;
        if ((p33 & 4096) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = 0;
        }
        java.util.List v33_1;
        if ((p33 & 8192) == 0) {
            v33_1 = p32;
        } else {
            v33_1 = kotlin.collections.CollectionsKt.emptyList();
        }
        this(v1_1, v3_1, v4_1, v8, v6, v5_3, v10_1, v11_1, v12_1, v13_1, v2, v14_2, v15_1, v33_1);
        return;
    }

    public static synthetic com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity copy$default(com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity p16, String p17, String p18, String p19, long p20, long p22, String p24, String p25, String p26, String p27, String p28, String p29, boolean p30, boolean p31, java.util.List p32, int p33, Object p34)
    {
        boolean v2_1;
        if ((p33 & 1) == 0) {
            v2_1 = p17;
        } else {
            v2_1 = p16.id;
        }
        String v3_1;
        if ((p33 & 2) == 0) {
            v3_1 = p18;
        } else {
            v3_1 = p16.startTime;
        }
        String v4_1;
        if ((p33 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = p16.endTime;
        }
        long v5_1;
        if ((p33 & 8) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = p16.startTimeLong;
        }
        long v7_1;
        if ((p33 & 16) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = p16.endTimeLong;
        }
        String v9_1;
        if ((p33 & 32) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = p16.label;
        }
        String v10_1;
        if ((p33 & 64) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = p16.remarks;
        }
        String v11_1;
        if ((p33 & 128) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = p16.friendName;
        }
        String v12_1;
        if ((p33 & 256) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = p16.thirdUserId;
        }
        String v13_1;
        if ((p33 & 512) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = p16.thirdUserName;
        }
        String v14_1;
        if ((p33 & 1024) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = p16.friendNameEnd;
        }
        boolean v15_1;
        if ((p33 & 2048) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = p16.isRemarksStart;
        }
        boolean v2_3;
        if ((p33 & 4096) == 0) {
            v2_3 = p31;
        } else {
            v2_3 = p16.isAutoSend;
        }
        java.util.List v33_1;
        if ((p33 & 8192) == 0) {
            v33_1 = p32;
        } else {
            v33_1 = p16.msgList;
        }
        return p16.copy(v2_1, v3_1, v4_1, v5_1, v7_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v33_1);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.thirdUserName;
    }

    public final String component11()
    {
        return this.friendNameEnd;
    }

    public final boolean component12()
    {
        return this.isRemarksStart;
    }

    public final boolean component13()
    {
        return this.isAutoSend;
    }

    public final java.util.List component14()
    {
        return this.msgList;
    }

    public final String component2()
    {
        return this.startTime;
    }

    public final String component3()
    {
        return this.endTime;
    }

    public final long component4()
    {
        return this.startTimeLong;
    }

    public final long component5()
    {
        return this.endTimeLong;
    }

    public final String component6()
    {
        return this.label;
    }

    public final String component7()
    {
        return this.remarks;
    }

    public final String component8()
    {
        return this.friendName;
    }

    public final String component9()
    {
        return this.thirdUserId;
    }

    public final com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity copy(String p19, String p20, String p21, long p22, long p24, String p26, String p27, String p28, String p29, String p30, String p31, boolean p32, boolean p33, java.util.List p34)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "startTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "endTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "remarks");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "friendName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "thirdUserName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "friendNameEnd");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "msgList");
        return new com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity(p19, p20, p21, p22, p24, p26, p27, p28, p29, p30, p31, p32, p33, p34);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity) p8).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.startTime, ((com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity) p8).startTime)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.endTime, ((com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity) p8).endTime)) {
                            if (this.startTimeLong == ((com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity) p8).startTimeLong) {
                                if (this.endTimeLong == ((com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity) p8).endTimeLong) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.label, ((com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity) p8).label)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.remarks, ((com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity) p8).remarks)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.friendName, ((com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity) p8).friendName)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserId, ((com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity) p8).thirdUserId)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserName, ((com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity) p8).thirdUserName)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.friendNameEnd, ((com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity) p8).friendNameEnd)) {
                                                            if (this.isRemarksStart == ((com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity) p8).isRemarksStart) {
                                                                if (this.isAutoSend == ((com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity) p8).isAutoSend) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgList, ((com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity) p8).msgList)) {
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
            return 1;
        }
    }

    public final String getEndTime()
    {
        return this.endTime;
    }

    public final long getEndTimeLong()
    {
        return this.endTimeLong;
    }

    public final String getFriendName()
    {
        return this.friendName;
    }

    public final String getFriendNameEnd()
    {
        return this.friendNameEnd;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getLabel()
    {
        return this.label;
    }

    public final java.util.List getMsgList()
    {
        return this.msgList;
    }

    public final String getRemarks()
    {
        return this.remarks;
    }

    public final String getStartTime()
    {
        return this.startTime;
    }

    public final long getStartTimeLong()
    {
        return this.startTimeLong;
    }

    public final String getThirdUserId()
    {
        return this.thirdUserId;
    }

    public final String getThirdUserName()
    {
        return this.thirdUserName;
    }

    public int hashCode()
    {
        int v0_19 = ((((((((((((((((((((this.id.hashCode() * 31) + this.startTime.hashCode()) * 31) + this.endTime.hashCode()) * 31) + Long.hashCode(this.startTimeLong)) * 31) + Long.hashCode(this.endTimeLong)) * 31) + this.label.hashCode()) * 31) + this.remarks.hashCode()) * 31) + this.friendName.hashCode()) * 31) + this.thirdUserId.hashCode()) * 31) + this.thirdUserName.hashCode()) * 31) + this.friendNameEnd.hashCode());
        int v1_18 = this.isRemarksStart;
        boolean v2 = 1;
        if (v1_18 != 0) {
            v1_18 = 1;
        }
        int v1_20 = this.isAutoSend;
        if (v1_20 == 0) {
            v2 = v1_20;
        }
        return ((((((v0_19 * 31) + v1_18) * 31) + v2) * 31) + this.msgList.hashCode());
    }

    public final boolean isAutoSend()
    {
        return this.isAutoSend;
    }

    public final boolean isRemarksStart()
    {
        return this.isRemarksStart;
    }

    public final void setAutoSend(boolean p1)
    {
        this.isAutoSend = p1;
        return;
    }

    public final void setEndTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.endTime = p2;
        return;
    }

    public final void setEndTimeLong(long p1)
    {
        this.endTimeLong = p1;
        return;
    }

    public final void setFriendName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.friendName = p2;
        return;
    }

    public final void setFriendNameEnd(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.friendNameEnd = p2;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setLabel(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.label = p2;
        return;
    }

    public final void setMsgList(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.msgList = p2;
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

    public final void setStartTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.startTime = p2;
        return;
    }

    public final void setStartTimeLong(long p1)
    {
        this.startTimeLong = p1;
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

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("AIWeChatFriendVerificationLocalityEntity(id=");
        v0_1.append(this.id);
        v0_1.append(", startTime=");
        v0_1.append(this.startTime);
        v0_1.append(", endTime=");
        v0_1.append(this.endTime);
        v0_1.append(", startTimeLong=");
        v0_1.append(this.startTimeLong);
        v0_1.append(", endTimeLong=");
        v0_1.append(this.endTimeLong);
        v0_1.append(", label=");
        v0_1.append(this.label);
        v0_1.append(", remarks=");
        v0_1.append(this.remarks);
        v0_1.append(", friendName=");
        v0_1.append(this.friendName);
        v0_1.append(", thirdUserId=");
        v0_1.append(this.thirdUserId);
        v0_1.append(", thirdUserName=");
        v0_1.append(this.thirdUserName);
        v0_1.append(", friendNameEnd=");
        v0_1.append(this.friendNameEnd);
        v0_1.append(", isRemarksStart=");
        v0_1.append(this.isRemarksStart);
        v0_1.append(", isAutoSend=");
        v0_1.append(this.isAutoSend);
        v0_1.append(", msgList=");
        v0_1.append(this.msgList);
        v0_1.append(41);
        return v0_1.toString();
    }
}
