package com.yunke.common.net.entity;
public final class PrivateSendMessageMqttAllEntity {
    private String PushType;
    private String logId;
    private String msgId;
    private String quoteInfo;
    private String quoteMessageCompanyNickName;
    private String quoteMessageNickName;
    private String replyer;
    private String sendCompanyName;
    private String sendName;
    private int status;
    private String text;
    private String thirdFriendId;
    private String thirdFriendNickName;
    private String thirdUserId;
    private String thirdUserNickName;

    public PrivateSendMessageMqttAllEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
        return;
    }

    public PrivateSendMessageMqttAllEntity(String p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, int p26, String p27, String p28, String p29, String p30, String p31)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "PushType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "thirdFriendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "thirdFriendNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "thirdUserNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "logId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "replyer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "msgId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "quoteMessageNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "quoteMessageCompanyNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "quoteInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "sendName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "sendCompanyName");
        com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity v0_1 = ;
v0_1.PushType = p17;
        v0_1.thirdFriendId = p18;
        v0_1.thirdFriendNickName = p19;
        v0_1.thirdUserId = p20;
        v0_1.thirdUserNickName = p21;
        v0_1.logId = p22;
        v0_1.text = p23;
        v0_1.replyer = p24;
        v0_1.msgId = p25;
        v0_1.status = p26;
        v0_1.quoteMessageNickName = p27;
        v0_1.quoteMessageCompanyNickName = p28;
        v0_1.quoteInfo = p29;
        v0_1.sendName = p30;
        v0_1.sendCompanyName = p31;
        return;
    }

    public synthetic PrivateSendMessageMqttAllEntity(String p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, int p26, String p27, String p28, String p29, String p30, String p31, int p32, kotlin.jvm.internal.DefaultConstructorMarker p33)
    {
        String v1_1;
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
        String v4_1;
        if ((p32 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = "";
        }
        String v5_1;
        if ((p32 & 8) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = "";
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
        int v11_1;
        if ((p32 & 512) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = 0;
        }
        String v12_1;
        if ((p32 & 1024) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = "";
        }
        String v13_1;
        if ((p32 & 2048) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = "";
        }
        String v14_1;
        if ((p32 & 4096) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = "";
        }
        String v15_1;
        if ((p32 & 8192) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = "";
        }
        String v32_1;
        if ((p32 & 16384) == 0) {
            v32_1 = p31;
        } else {
            v32_1 = "";
        }
        this(v1_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v32_1);
        return;
    }

    public static synthetic com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity copy$default(com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity p16, String p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, int p26, String p27, String p28, String p29, String p30, String p31, int p32, Object p33)
    {
        String v2_1;
        if ((p32 & 1) == 0) {
            v2_1 = p17;
        } else {
            v2_1 = p16.PushType;
        }
        String v3_1;
        if ((p32 & 2) == 0) {
            v3_1 = p18;
        } else {
            v3_1 = p16.thirdFriendId;
        }
        String v4_1;
        if ((p32 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = p16.thirdFriendNickName;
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
            v6_1 = p16.thirdUserNickName;
        }
        String v7_1;
        if ((p32 & 32) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = p16.logId;
        }
        String v8_1;
        if ((p32 & 64) == 0) {
            v8_1 = p23;
        } else {
            v8_1 = p16.text;
        }
        String v9_1;
        if ((p32 & 128) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = p16.replyer;
        }
        String v10_1;
        if ((p32 & 256) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = p16.msgId;
        }
        int v11_1;
        if ((p32 & 512) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = p16.status;
        }
        String v12_1;
        if ((p32 & 1024) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = p16.quoteMessageNickName;
        }
        String v13_1;
        if ((p32 & 2048) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = p16.quoteMessageCompanyNickName;
        }
        String v14_1;
        if ((p32 & 4096) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = p16.quoteInfo;
        }
        String v15_1;
        if ((p32 & 8192) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = p16.sendName;
        }
        String v32_1;
        if ((p32 & 16384) == 0) {
            v32_1 = p31;
        } else {
            v32_1 = p16.sendCompanyName;
        }
        return p16.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v32_1);
    }

    public final String component1()
    {
        return this.PushType;
    }

    public final int component10()
    {
        return this.status;
    }

    public final String component11()
    {
        return this.quoteMessageNickName;
    }

    public final String component12()
    {
        return this.quoteMessageCompanyNickName;
    }

    public final String component13()
    {
        return this.quoteInfo;
    }

    public final String component14()
    {
        return this.sendName;
    }

    public final String component15()
    {
        return this.sendCompanyName;
    }

    public final String component2()
    {
        return this.thirdFriendId;
    }

    public final String component3()
    {
        return this.thirdFriendNickName;
    }

    public final String component4()
    {
        return this.thirdUserId;
    }

    public final String component5()
    {
        return this.thirdUserNickName;
    }

    public final String component6()
    {
        return this.logId;
    }

    public final String component7()
    {
        return this.text;
    }

    public final String component8()
    {
        return this.replyer;
    }

    public final String component9()
    {
        return this.msgId;
    }

    public final com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity copy(String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, int p27, String p28, String p29, String p30, String p31, String p32)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "PushType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "thirdFriendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "thirdFriendNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "thirdUserNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "logId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "replyer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "msgId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "quoteMessageNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "quoteMessageCompanyNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "quoteInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "sendName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "sendCompanyName");
        return new com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity(p18, p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.PushType, ((com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity) p5).PushType)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendId, ((com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity) p5).thirdFriendId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendNickName, ((com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity) p5).thirdFriendNickName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserId, ((com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity) p5).thirdUserId)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserNickName, ((com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity) p5).thirdUserNickName)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.logId, ((com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity) p5).logId)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.text, ((com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity) p5).text)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyer, ((com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity) p5).replyer)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgId, ((com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity) p5).msgId)) {
                                                    if (this.status == ((com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity) p5).status) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.quoteMessageNickName, ((com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity) p5).quoteMessageNickName)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.quoteMessageCompanyNickName, ((com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity) p5).quoteMessageCompanyNickName)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.quoteInfo, ((com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity) p5).quoteInfo)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.sendName, ((com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity) p5).sendName)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.sendCompanyName, ((com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity) p5).sendCompanyName)) {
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

    public final String getLogId()
    {
        return this.logId;
    }

    public final String getMsgId()
    {
        return this.msgId;
    }

    public final String getPushType()
    {
        return this.PushType;
    }

    public final String getQuoteInfo()
    {
        return this.quoteInfo;
    }

    public final String getQuoteMessageCompanyNickName()
    {
        return this.quoteMessageCompanyNickName;
    }

    public final String getQuoteMessageNickName()
    {
        return this.quoteMessageNickName;
    }

    public final String getReplyer()
    {
        return this.replyer;
    }

    public final String getSendCompanyName()
    {
        return this.sendCompanyName;
    }

    public final String getSendName()
    {
        return this.sendName;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public final String getText()
    {
        return this.text;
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

    public int hashCode()
    {
        return ((((((((((((((((((((((((((((this.PushType.hashCode() * 31) + this.thirdFriendId.hashCode()) * 31) + this.thirdFriendNickName.hashCode()) * 31) + this.thirdUserId.hashCode()) * 31) + this.thirdUserNickName.hashCode()) * 31) + this.logId.hashCode()) * 31) + this.text.hashCode()) * 31) + this.replyer.hashCode()) * 31) + this.msgId.hashCode()) * 31) + Integer.hashCode(this.status)) * 31) + this.quoteMessageNickName.hashCode()) * 31) + this.quoteMessageCompanyNickName.hashCode()) * 31) + this.quoteInfo.hashCode()) * 31) + this.sendName.hashCode()) * 31) + this.sendCompanyName.hashCode());
    }

    public final void setLogId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.logId = p2;
        return;
    }

    public final void setMsgId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.msgId = p2;
        return;
    }

    public final void setPushType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.PushType = p2;
        return;
    }

    public final void setQuoteInfo(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.quoteInfo = p2;
        return;
    }

    public final void setQuoteMessageCompanyNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.quoteMessageCompanyNickName = p2;
        return;
    }

    public final void setQuoteMessageNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.quoteMessageNickName = p2;
        return;
    }

    public final void setReplyer(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.replyer = p2;
        return;
    }

    public final void setSendCompanyName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.sendCompanyName = p2;
        return;
    }

    public final void setSendName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.sendName = p2;
        return;
    }

    public final void setStatus(int p1)
    {
        this.status = p1;
        return;
    }

    public final void setText(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.text = p2;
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

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("PrivateSendMessageMqttAllEntity(PushType=");
        v0_1.append(this.PushType);
        v0_1.append(", thirdFriendId=");
        v0_1.append(this.thirdFriendId);
        v0_1.append(", thirdFriendNickName=");
        v0_1.append(this.thirdFriendNickName);
        v0_1.append(", thirdUserId=");
        v0_1.append(this.thirdUserId);
        v0_1.append(", thirdUserNickName=");
        v0_1.append(this.thirdUserNickName);
        v0_1.append(", logId=");
        v0_1.append(this.logId);
        v0_1.append(", text=");
        v0_1.append(this.text);
        v0_1.append(", replyer=");
        v0_1.append(this.replyer);
        v0_1.append(", msgId=");
        v0_1.append(this.msgId);
        v0_1.append(", status=");
        v0_1.append(this.status);
        v0_1.append(", quoteMessageNickName=");
        v0_1.append(this.quoteMessageNickName);
        v0_1.append(", quoteMessageCompanyNickName=");
        v0_1.append(this.quoteMessageCompanyNickName);
        v0_1.append(", quoteInfo=");
        v0_1.append(this.quoteInfo);
        v0_1.append(", sendName=");
        v0_1.append(this.sendName);
        v0_1.append(", sendCompanyName=");
        v0_1.append(this.sendCompanyName);
        v0_1.append(41);
        return v0_1.toString();
    }
}
