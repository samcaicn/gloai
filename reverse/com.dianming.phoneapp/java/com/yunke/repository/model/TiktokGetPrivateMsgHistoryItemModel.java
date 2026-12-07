package com.yunke.repository.model;
public final class TiktokGetPrivateMsgHistoryItemModel {
    private String content;
    private String fileName;
    private String groupMemberCompanyName;
    private String groupMemberId;
    private String groupMemberNickName;
    private String isSender;
    private String istoSend;
    private String messageId;
    private String msgCreateTime;
    private String quoteInfo;
    private String quoteMessageNickName;
    private String quoteMsgId;
    private String role;
    private String time;
    private String type;
    private String videoName;

    public TiktokGetPrivateMsgHistoryItemModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
        return;
    }

    public TiktokGetPrivateMsgHistoryItemModel(String p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "time");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "role");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "videoName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "groupMemberNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "groupMemberCompanyName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "groupMemberId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "quoteMessageNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "quoteInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "istoSend");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "messageId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "quoteMsgId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "isSender");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "msgCreateTime");
        com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v0_16 = ;
v0_16.type = p17;
        v0_16.content = p18;
        v0_16.time = p19;
        v0_16.role = p20;
        v0_16.videoName = p21;
        v0_16.groupMemberNickName = p22;
        v0_16.groupMemberCompanyName = p23;
        v0_16.groupMemberId = p24;
        v0_16.quoteMessageNickName = p25;
        v0_16.quoteInfo = p26;
        v0_16.istoSend = p27;
        v0_16.messageId = p28;
        v0_16.quoteMsgId = p29;
        v0_16.fileName = p30;
        v0_16.isSender = p31;
        v0_16.msgCreateTime = p32;
        return;
    }

    public synthetic TiktokGetPrivateMsgHistoryItemModel(String p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, int p33, kotlin.jvm.internal.DefaultConstructorMarker p34)
    {
        int v1_1;
        if ((p33 & 1) == 0) {
            v1_1 = p17;
        } else {
            v1_1 = "1";
        }
        String v2_1;
        if ((p33 & 2) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = "";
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
        String v11_1;
        if ((p33 & 512) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = "";
        }
        String v12_1;
        String v13 = "0";
        if ((p33 & 1024) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = "0";
        }
        String v14_1;
        if ((p33 & 2048) == 0) {
            v14_1 = p28;
        } else {
            v14_1 = "";
        }
        String v15_1;
        if ((p33 & 4096) == 0) {
            v15_1 = p29;
        } else {
            v15_1 = "";
        }
        int v1_3;
        if ((p33 & 8192) == 0) {
            v1_3 = p30;
        } else {
            v1_3 = "";
        }
        if ((p33 & 16384) == 0) {
            v13 = p31;
        }
        String v33_1;
        if ((p33 & 32768) == 0) {
            v33_1 = p32;
        } else {
            v33_1 = "";
        }
        this(v1_1, v2_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v14_1, v15_1, v1_3, v13, v33_1);
        return;
    }

    public static synthetic com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel copy$default(com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, int p34, Object p35)
    {
        String v2_1;
        if ((p34 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.type;
        }
        String v3_1;
        if ((p34 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.content;
        }
        String v4_1;
        if ((p34 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.time;
        }
        String v5_1;
        if ((p34 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.role;
        }
        String v6_1;
        if ((p34 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.videoName;
        }
        String v7_1;
        if ((p34 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.groupMemberNickName;
        }
        String v8_1;
        if ((p34 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.groupMemberCompanyName;
        }
        String v9_1;
        if ((p34 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.groupMemberId;
        }
        String v10_1;
        if ((p34 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.quoteMessageNickName;
        }
        String v11_1;
        if ((p34 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.quoteInfo;
        }
        String v12_1;
        if ((p34 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.istoSend;
        }
        String v13_1;
        if ((p34 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.messageId;
        }
        String v14_1;
        if ((p34 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.quoteMsgId;
        }
        String v15_1;
        if ((p34 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.fileName;
        }
        String v2_3;
        if ((p34 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.isSender;
        }
        String v34_1;
        if ((p34 & 32768) == 0) {
            v34_1 = p33;
        } else {
            v34_1 = p17.msgCreateTime;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v34_1);
    }

    public final String component1()
    {
        return this.type;
    }

    public final String component10()
    {
        return this.quoteInfo;
    }

    public final String component11()
    {
        return this.istoSend;
    }

    public final String component12()
    {
        return this.messageId;
    }

    public final String component13()
    {
        return this.quoteMsgId;
    }

    public final String component14()
    {
        return this.fileName;
    }

    public final String component15()
    {
        return this.isSender;
    }

    public final String component16()
    {
        return this.msgCreateTime;
    }

    public final String component2()
    {
        return this.content;
    }

    public final String component3()
    {
        return this.time;
    }

    public final String component4()
    {
        return this.role;
    }

    public final String component5()
    {
        return this.videoName;
    }

    public final String component6()
    {
        return this.groupMemberNickName;
    }

    public final String component7()
    {
        return this.groupMemberCompanyName;
    }

    public final String component8()
    {
        return this.groupMemberId;
    }

    public final String component9()
    {
        return this.quoteMessageNickName;
    }

    public final com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel copy(String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, String p34)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "time");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "role");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "videoName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "groupMemberNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "groupMemberCompanyName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "groupMemberId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "quoteMessageNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "quoteInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "istoSend");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "messageId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "quoteMsgId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "isSender");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "msgCreateTime");
        return new com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel(p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) p5).type)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) p5).content)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.time, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) p5).time)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.role, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) p5).role)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.videoName, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) p5).videoName)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupMemberNickName, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) p5).groupMemberNickName)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupMemberCompanyName, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) p5).groupMemberCompanyName)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupMemberId, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) p5).groupMemberId)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.quoteMessageNickName, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) p5).quoteMessageNickName)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.quoteInfo, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) p5).quoteInfo)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.istoSend, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) p5).istoSend)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.messageId, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) p5).messageId)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.quoteMsgId, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) p5).quoteMsgId)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.fileName, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) p5).fileName)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.isSender, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) p5).isSender)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgCreateTime, ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) p5).msgCreateTime)) {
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

    public final String getContent()
    {
        return this.content;
    }

    public final String getFileName()
    {
        return this.fileName;
    }

    public final String getGroupMemberCompanyName()
    {
        return this.groupMemberCompanyName;
    }

    public final String getGroupMemberId()
    {
        return this.groupMemberId;
    }

    public final String getGroupMemberNickName()
    {
        return this.groupMemberNickName;
    }

    public final String getIstoSend()
    {
        return this.istoSend;
    }

    public final String getMessageId()
    {
        return this.messageId;
    }

    public final String getMsgCreateTime()
    {
        return this.msgCreateTime;
    }

    public final String getQuoteInfo()
    {
        return this.quoteInfo;
    }

    public final String getQuoteMessageNickName()
    {
        return this.quoteMessageNickName;
    }

    public final String getQuoteMsgId()
    {
        return this.quoteMsgId;
    }

    public final String getRole()
    {
        return this.role;
    }

    public final String getTime()
    {
        return this.time;
    }

    public final String getType()
    {
        return this.type;
    }

    public final String getVideoName()
    {
        return this.videoName;
    }

    public int hashCode()
    {
        return ((((((((((((((((((((((((((((((this.type.hashCode() * 31) + this.content.hashCode()) * 31) + this.time.hashCode()) * 31) + this.role.hashCode()) * 31) + this.videoName.hashCode()) * 31) + this.groupMemberNickName.hashCode()) * 31) + this.groupMemberCompanyName.hashCode()) * 31) + this.groupMemberId.hashCode()) * 31) + this.quoteMessageNickName.hashCode()) * 31) + this.quoteInfo.hashCode()) * 31) + this.istoSend.hashCode()) * 31) + this.messageId.hashCode()) * 31) + this.quoteMsgId.hashCode()) * 31) + this.fileName.hashCode()) * 31) + this.isSender.hashCode()) * 31) + this.msgCreateTime.hashCode());
    }

    public final String isSender()
    {
        return this.isSender;
    }

    public final void setContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.content = p2;
        return;
    }

    public final void setFileName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.fileName = p2;
        return;
    }

    public final void setGroupMemberCompanyName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.groupMemberCompanyName = p2;
        return;
    }

    public final void setGroupMemberId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.groupMemberId = p2;
        return;
    }

    public final void setGroupMemberNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.groupMemberNickName = p2;
        return;
    }

    public final void setIstoSend(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.istoSend = p2;
        return;
    }

    public final void setMessageId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.messageId = p2;
        return;
    }

    public final void setMsgCreateTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.msgCreateTime = p2;
        return;
    }

    public final void setQuoteInfo(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.quoteInfo = p2;
        return;
    }

    public final void setQuoteMessageNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.quoteMessageNickName = p2;
        return;
    }

    public final void setQuoteMsgId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.quoteMsgId = p2;
        return;
    }

    public final void setRole(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.role = p2;
        return;
    }

    public final void setSender(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.isSender = p2;
        return;
    }

    public final void setTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.time = p2;
        return;
    }

    public final void setType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.type = p2;
        return;
    }

    public final void setVideoName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.videoName = p2;
        return;
    }

    public String toString()
    {
        String v1_0 = this.type;
        String v2 = this.content;
        String v3 = this.time;
        String v4 = this.role;
        String v5 = this.videoName;
        String v6 = this.groupMemberNickName;
        String v7 = this.groupMemberCompanyName;
        String v8 = this.groupMemberId;
        String v9 = this.quoteMessageNickName;
        String v10 = this.quoteInfo;
        String v11 = this.istoSend;
        String v12 = this.messageId;
        String v13 = this.quoteMsgId;
        String v14 = this.fileName;
        String v16 = this.isSender;
        String v15_1 = this.msgCreateTime;
        String v0_2 = new StringBuilder();
        String v17 = v15_1;
        v0_2.append("TiktokGetPrivateMsgHistoryItemModel(type=");
        v0_2.append(v1_0);
        v0_2.append(", content=");
        v0_2.append(v2);
        v0_2.append(", time=");
        v0_2.append(v3);
        v0_2.append(", role=");
        v0_2.append(v4);
        v0_2.append(", videoName=");
        v0_2.append(v5);
        v0_2.append(", groupMemberNickName=");
        v0_2.append(v6);
        v0_2.append(", groupMemberCompanyName=");
        v0_2.append(v7);
        v0_2.append(", groupMemberId=");
        v0_2.append(v8);
        v0_2.append(", quoteMessageNickName=");
        v0_2.append(v9);
        v0_2.append(", quoteInfo=");
        v0_2.append(v10);
        v0_2.append(", istoSend=");
        v0_2.append(v11);
        v0_2.append(", messageId=");
        v0_2.append(v12);
        v0_2.append(", quoteMsgId=");
        v0_2.append(v13);
        v0_2.append(", fileName=");
        v0_2.append(v14);
        v0_2.append(", isSender=");
        v0_2.append(v16);
        v0_2.append(", msgCreateTime=");
        v0_2.append(v17);
        v0_2.append(")");
        return v0_2.toString();
    }
}
