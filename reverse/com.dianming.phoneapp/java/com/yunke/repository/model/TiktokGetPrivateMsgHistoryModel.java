package com.yunke.repository.model;
public final class TiktokGetPrivateMsgHistoryModel {
    private java.util.List chatRecords;
    private String cusWxId;
    private int dialogType;
    private boolean isMoto;
    private String mineGroupNickName;
    private String roomNameInfo;
    private int roundNum;
    private String taskKey;
    private String taskType;
    private String thirdFriendId;
    private String thirdFriendNickName;
    private String thirdUserId;
    private String thirdUserNickName;
    private String type;
    private java.util.List unreads;
    private String userWxId;

    public TiktokGetPrivateMsgHistoryModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
        return;
    }

    public TiktokGetPrivateMsgHistoryModel(String p13, String p14, String p15, String p16, String p17, String p18, String p19, String p20, String p21, String p22, int p23, String p24, boolean p25, java.util.List p26, java.util.List p27, int p28)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "taskType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "thirdFriendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "cusWxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "userWxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "thirdFriendNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "roomNameInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "mineGroupNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "thirdUserNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "unreads");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "chatRecords");
        this.type = p13;
        this.taskType = p14;
        this.taskKey = p15;
        this.thirdFriendId = p16;
        this.cusWxId = p17;
        this.userWxId = p18;
        this.thirdFriendNickName = p19;
        this.thirdUserId = p20;
        this.roomNameInfo = p21;
        this.mineGroupNickName = p22;
        this.dialogType = p23;
        this.thirdUserNickName = p24;
        this.isMoto = p25;
        this.unreads = p26;
        this.chatRecords = p27;
        this.roundNum = p28;
        return;
    }

    public synthetic TiktokGetPrivateMsgHistoryModel(String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, int p28, String p29, boolean p30, java.util.List p31, java.util.List p32, int p33, int p34, kotlin.jvm.internal.DefaultConstructorMarker p35)
    {
        String v1_1;
        if ((p34 & 1) == 0) {
            v1_1 = p18;
        } else {
            v1_1 = "message_reply_tiktok";
        }
        String v2_1;
        String v3 = "";
        if ((p34 & 2) == 0) {
            v2_1 = p19;
        } else {
            v2_1 = "";
        }
        String v4_1;
        if ((p34 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = "";
        }
        String v5_1;
        if ((p34 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = "";
        }
        String v6_1;
        if ((p34 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = "";
        }
        String v7_1;
        if ((p34 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = "";
        }
        String v8_1;
        if ((p34 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = "";
        }
        String v9_1;
        if ((p34 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = "";
        }
        String v10_1;
        if ((p34 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = "";
        }
        String v11_1;
        if ((p34 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = "";
        }
        int v12_1;
        if ((p34 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = 1;
        }
        if ((p34 & 2048) == 0) {
            v3 = p29;
        }
        boolean v13_2;
        if ((p34 & 4096) == 0) {
            v13_2 = p30;
        } else {
            v13_2 = 0;
        }
        java.util.List v14_1;
        if ((p34 & 8192) == 0) {
            v14_1 = p31;
        } else {
            v14_1 = new java.util.ArrayList();
        }
        java.util.List v15_1;
        if ((p34 & 16384) == 0) {
            v15_1 = p32;
        } else {
            v15_1 = new java.util.ArrayList();
        }
        int v34_1;
        if ((p34 & 32768) == 0) {
            v34_1 = p33;
        } else {
            v34_1 = -1;
        }
        this(v1_1, v2_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v3, v13_2, v14_1, v15_1, v34_1);
        return;
    }

    public static synthetic com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel copy$default(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, int p28, String p29, boolean p30, java.util.List p31, java.util.List p32, int p33, int p34, Object p35)
    {
        java.util.List v2_1;
        if ((p34 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.type;
        }
        String v3_1;
        if ((p34 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.taskType;
        }
        String v4_1;
        if ((p34 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.taskKey;
        }
        String v5_1;
        if ((p34 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.thirdFriendId;
        }
        String v6_1;
        if ((p34 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.cusWxId;
        }
        String v7_1;
        if ((p34 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.userWxId;
        }
        String v8_1;
        if ((p34 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.thirdFriendNickName;
        }
        String v9_1;
        if ((p34 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.thirdUserId;
        }
        String v10_1;
        if ((p34 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.roomNameInfo;
        }
        String v11_1;
        if ((p34 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.mineGroupNickName;
        }
        int v12_1;
        if ((p34 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.dialogType;
        }
        String v13_1;
        if ((p34 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.thirdUserNickName;
        }
        boolean v14_1;
        if ((p34 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.isMoto;
        }
        java.util.List v15_1;
        if ((p34 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.unreads;
        }
        java.util.List v2_3;
        if ((p34 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.chatRecords;
        }
        int v34_1;
        if ((p34 & 32768) == 0) {
            v34_1 = p33;
        } else {
            v34_1 = p17.roundNum;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v34_1);
    }

    public final String component1()
    {
        return this.type;
    }

    public final String component10()
    {
        return this.mineGroupNickName;
    }

    public final int component11()
    {
        return this.dialogType;
    }

    public final String component12()
    {
        return this.thirdUserNickName;
    }

    public final boolean component13()
    {
        return this.isMoto;
    }

    public final java.util.List component14()
    {
        return this.unreads;
    }

    public final java.util.List component15()
    {
        return this.chatRecords;
    }

    public final int component16()
    {
        return this.roundNum;
    }

    public final String component2()
    {
        return this.taskType;
    }

    public final String component3()
    {
        return this.taskKey;
    }

    public final String component4()
    {
        return this.thirdFriendId;
    }

    public final String component5()
    {
        return this.cusWxId;
    }

    public final String component6()
    {
        return this.userWxId;
    }

    public final String component7()
    {
        return this.thirdFriendNickName;
    }

    public final String component8()
    {
        return this.thirdUserId;
    }

    public final String component9()
    {
        return this.roomNameInfo;
    }

    public final com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel copy(String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, int p29, String p30, boolean p31, java.util.List p32, java.util.List p33, int p34)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "taskType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "thirdFriendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "cusWxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "userWxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "thirdFriendNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "roomNameInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "mineGroupNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "thirdUserNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "unreads");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "chatRecords");
        return new com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel(p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) p5).type)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskType, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) p5).taskType)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskKey, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) p5).taskKey)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendId, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) p5).thirdFriendId)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.cusWxId, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) p5).cusWxId)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userWxId, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) p5).userWxId)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendNickName, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) p5).thirdFriendNickName)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserId, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) p5).thirdUserId)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.roomNameInfo, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) p5).roomNameInfo)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.mineGroupNickName, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) p5).mineGroupNickName)) {
                                                        if (this.dialogType == ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) p5).dialogType) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserNickName, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) p5).thirdUserNickName)) {
                                                                if (this.isMoto == ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) p5).isMoto) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.unreads, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) p5).unreads)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.chatRecords, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) p5).chatRecords)) {
                                                                            if (this.roundNum == ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) p5).roundNum) {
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
            return 1;
        }
    }

    public final java.util.List getChatRecords()
    {
        return this.chatRecords;
    }

    public final String getCusWxId()
    {
        return this.cusWxId;
    }

    public final int getDialogType()
    {
        return this.dialogType;
    }

    public final String getMineGroupNickName()
    {
        return this.mineGroupNickName;
    }

    public final String getRoomNameInfo()
    {
        return this.roomNameInfo;
    }

    public final int getRoundNum()
    {
        return this.roundNum;
    }

    public final String getTaskKey()
    {
        return this.taskKey;
    }

    public final String getTaskType()
    {
        return this.taskType;
    }

    public final String getThirdFriendId()
    {
        return this.thirdFriendId;
    }

    public final String getThirdFriendNickName()
    {
        return this.thirdFriendNickName;
    }

    public final String getThirdUserId()
    {
        return this.thirdUserId;
    }

    public final String getThirdUserNickName()
    {
        return this.thirdUserNickName;
    }

    public final String getType()
    {
        return this.type;
    }

    public final java.util.List getUnreads()
    {
        return this.unreads;
    }

    public final String getUserWxId()
    {
        return this.userWxId;
    }

    public int hashCode()
    {
        int v0_21 = ((((((((((((((((((((((this.type.hashCode() * 31) + this.taskType.hashCode()) * 31) + this.taskKey.hashCode()) * 31) + this.thirdFriendId.hashCode()) * 31) + this.cusWxId.hashCode()) * 31) + this.userWxId.hashCode()) * 31) + this.thirdFriendNickName.hashCode()) * 31) + this.thirdUserId.hashCode()) * 31) + this.roomNameInfo.hashCode()) * 31) + this.mineGroupNickName.hashCode()) * 31) + Integer.hashCode(this.dialogType)) * 31) + this.thirdUserNickName.hashCode());
        int v1_20 = this.isMoto;
        if (v1_20 != 0) {
            v1_20 = 1;
        }
        return ((((((((v0_21 * 31) + v1_20) * 31) + this.unreads.hashCode()) * 31) + this.chatRecords.hashCode()) * 31) + Integer.hashCode(this.roundNum));
    }

    public final boolean isMoto()
    {
        return this.isMoto;
    }

    public final void setChatRecords(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.chatRecords = p2;
        return;
    }

    public final void setCusWxId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.cusWxId = p2;
        return;
    }

    public final void setDialogType(int p1)
    {
        this.dialogType = p1;
        return;
    }

    public final void setMineGroupNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.mineGroupNickName = p2;
        return;
    }

    public final void setMoto(boolean p1)
    {
        this.isMoto = p1;
        return;
    }

    public final void setRoomNameInfo(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.roomNameInfo = p2;
        return;
    }

    public final void setRoundNum(int p1)
    {
        this.roundNum = p1;
        return;
    }

    public final void setTaskKey(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskKey = p2;
        return;
    }

    public final void setTaskType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskType = p2;
        return;
    }

    public final void setThirdFriendId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdFriendId = p2;
        return;
    }

    public final void setThirdFriendNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdFriendNickName = p2;
        return;
    }

    public final void setThirdUserId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdUserId = p2;
        return;
    }

    public final void setThirdUserNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdUserNickName = p2;
        return;
    }

    public final void setType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.type = p2;
        return;
    }

    public final void setUnreads(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.unreads = p2;
        return;
    }

    public final void setUserWxId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.userWxId = p2;
        return;
    }

    public String toString()
    {
        String v1_0 = this.type;
        String v2 = this.taskType;
        String v3 = this.taskKey;
        String v4 = this.thirdFriendId;
        String v5 = this.cusWxId;
        String v6 = this.userWxId;
        String v7 = this.thirdFriendNickName;
        String v8 = this.thirdUserId;
        String v9 = this.roomNameInfo;
        String v10 = this.mineGroupNickName;
        int v11 = this.dialogType;
        String v12 = this.thirdUserNickName;
        boolean v13 = this.isMoto;
        java.util.List v14 = this.unreads;
        java.util.List v16 = this.chatRecords;
        String v15_1 = this.roundNum;
        String v0_2 = new StringBuilder();
        int v17 = v15_1;
        v0_2.append("TiktokGetPrivateMsgHistoryModel(type=");
        v0_2.append(v1_0);
        v0_2.append(", taskType=");
        v0_2.append(v2);
        v0_2.append(", taskKey=");
        v0_2.append(v3);
        v0_2.append(", thirdFriendId=");
        v0_2.append(v4);
        v0_2.append(", cusWxId=");
        v0_2.append(v5);
        v0_2.append(", userWxId=");
        v0_2.append(v6);
        v0_2.append(", thirdFriendNickName=");
        v0_2.append(v7);
        v0_2.append(", thirdUserId=");
        v0_2.append(v8);
        v0_2.append(", roomNameInfo=");
        v0_2.append(v9);
        v0_2.append(", mineGroupNickName=");
        v0_2.append(v10);
        v0_2.append(", dialogType=");
        v0_2.append(v11);
        v0_2.append(", thirdUserNickName=");
        v0_2.append(v12);
        v0_2.append(", isMoto=");
        v0_2.append(v13);
        v0_2.append(", unreads=");
        v0_2.append(v14);
        v0_2.append(", chatRecords=");
        v0_2.append(v16);
        v0_2.append(", roundNum=");
        v0_2.append(v17);
        v0_2.append(")");
        return v0_2.toString();
    }
}
