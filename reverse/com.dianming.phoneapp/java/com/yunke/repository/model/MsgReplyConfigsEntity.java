package com.yunke.repository.model;
public final class MsgReplyConfigsEntity implements java.io.Serializable {
    private String contextLines;
    private String groupMsgSplitMode;
    private String groupSetting;
    private String msgType;
    private String occlusionStatus;
    private String platform;
    private String receiveContentType;
    private String sendContentType;
    private String sendInterval;

    public MsgReplyConfigsEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        return;
    }

    public MsgReplyConfigsEntity(String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "msgType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "groupSetting");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "receiveContentType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "sendContentType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "sendInterval");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "occlusionStatus");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "groupMsgSplitMode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "contextLines");
        this.platform = p2;
        this.msgType = p3;
        this.groupSetting = p4;
        this.receiveContentType = p5;
        this.sendContentType = p6;
        this.sendInterval = p7;
        this.occlusionStatus = p8;
        this.groupMsgSplitMode = p9;
        this.contextLines = p10;
        return;
    }

    public synthetic MsgReplyConfigsEntity(String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 1) != 0) {
            p2 = "1";
        }
        if ((p11 & 2) != 0) {
            p3 = "1";
        }
        if ((p11 & 4) != 0) {
            p4 = "2";
        }
        if ((p11 & 8) != 0) {
            p5 = "1";
        }
        if ((p11 & 16) != 0) {
            p6 = "1";
        }
        if ((p11 & 32) != 0) {
            p7 = "1000";
        }
        if ((p11 & 64) != 0) {
            p8 = "0";
        }
        if ((p11 & 128) != 0) {
            p9 = "1";
        }
        if ((p11 & 256) != 0) {
            p10 = "50";
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public static synthetic com.yunke.repository.model.MsgReplyConfigsEntity copy$default(com.yunke.repository.model.MsgReplyConfigsEntity p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.platform;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.msgType;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.groupSetting;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.receiveContentType;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.sendContentType;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.sendInterval;
        }
        if ((p10 & 64) != 0) {
            p7 = p0.occlusionStatus;
        }
        if ((p10 & 128) != 0) {
            p8 = p0.groupMsgSplitMode;
        }
        if ((p10 & 256) != 0) {
            p9 = p0.contextLines;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public final String component1()
    {
        return this.platform;
    }

    public final String component2()
    {
        return this.msgType;
    }

    public final String component3()
    {
        return this.groupSetting;
    }

    public final String component4()
    {
        return this.receiveContentType;
    }

    public final String component5()
    {
        return this.sendContentType;
    }

    public final String component6()
    {
        return this.sendInterval;
    }

    public final String component7()
    {
        return this.occlusionStatus;
    }

    public final String component8()
    {
        return this.groupMsgSplitMode;
    }

    public final String component9()
    {
        return this.contextLines;
    }

    public final com.yunke.repository.model.MsgReplyConfigsEntity copy(String p12, String p13, String p14, String p15, String p16, String p17, String p18, String p19, String p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "msgType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "groupSetting");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "receiveContentType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "sendContentType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "sendInterval");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "occlusionStatus");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "groupMsgSplitMode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "contextLines");
        return new com.yunke.repository.model.MsgReplyConfigsEntity(p12, p13, p14, p15, p16, p17, p18, p19, p20);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.MsgReplyConfigsEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.repository.model.MsgReplyConfigsEntity) p5).platform)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgType, ((com.yunke.repository.model.MsgReplyConfigsEntity) p5).msgType)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupSetting, ((com.yunke.repository.model.MsgReplyConfigsEntity) p5).groupSetting)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.receiveContentType, ((com.yunke.repository.model.MsgReplyConfigsEntity) p5).receiveContentType)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.sendContentType, ((com.yunke.repository.model.MsgReplyConfigsEntity) p5).sendContentType)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.sendInterval, ((com.yunke.repository.model.MsgReplyConfigsEntity) p5).sendInterval)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.occlusionStatus, ((com.yunke.repository.model.MsgReplyConfigsEntity) p5).occlusionStatus)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupMsgSplitMode, ((com.yunke.repository.model.MsgReplyConfigsEntity) p5).groupMsgSplitMode)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.contextLines, ((com.yunke.repository.model.MsgReplyConfigsEntity) p5).contextLines)) {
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
            return 1;
        }
    }

    public final String getContextLines()
    {
        return this.contextLines;
    }

    public final String getGroupMsgSplitMode()
    {
        return this.groupMsgSplitMode;
    }

    public final String getGroupSetting()
    {
        return this.groupSetting;
    }

    public final String getMsgType()
    {
        return this.msgType;
    }

    public final String getOcclusionStatus()
    {
        return this.occlusionStatus;
    }

    public final String getPlatform()
    {
        return this.platform;
    }

    public final String getReceiveContentType()
    {
        return this.receiveContentType;
    }

    public final String getSendContentType()
    {
        return this.sendContentType;
    }

    public final String getSendInterval()
    {
        return this.sendInterval;
    }

    public int hashCode()
    {
        return ((((((((((((((((this.platform.hashCode() * 31) + this.msgType.hashCode()) * 31) + this.groupSetting.hashCode()) * 31) + this.receiveContentType.hashCode()) * 31) + this.sendContentType.hashCode()) * 31) + this.sendInterval.hashCode()) * 31) + this.occlusionStatus.hashCode()) * 31) + this.groupMsgSplitMode.hashCode()) * 31) + this.contextLines.hashCode());
    }

    public final void setContextLines(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.contextLines = p2;
        return;
    }

    public final void setGroupMsgSplitMode(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.groupMsgSplitMode = p2;
        return;
    }

    public final void setGroupSetting(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.groupSetting = p2;
        return;
    }

    public final void setMsgType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.msgType = p2;
        return;
    }

    public final void setOcclusionStatus(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.occlusionStatus = p2;
        return;
    }

    public final void setPlatform(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.platform = p2;
        return;
    }

    public final void setReceiveContentType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.receiveContentType = p2;
        return;
    }

    public final void setSendContentType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.sendContentType = p2;
        return;
    }

    public final void setSendInterval(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.sendInterval = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.platform;
        String v1 = this.msgType;
        String v2 = this.groupSetting;
        String v3 = this.receiveContentType;
        String v4 = this.sendContentType;
        String v5 = this.sendInterval;
        String v6 = this.occlusionStatus;
        String v7 = this.groupMsgSplitMode;
        String v8 = this.contextLines;
        StringBuilder v9_0 = new StringBuilder();
        v9_0.append("MsgReplyConfigsEntity(platform=");
        v9_0.append(v0_0);
        v9_0.append(", msgType=");
        v9_0.append(v1);
        v9_0.append(", groupSetting=");
        v9_0.append(v2);
        v9_0.append(", receiveContentType=");
        v9_0.append(v3);
        v9_0.append(", sendContentType=");
        v9_0.append(v4);
        v9_0.append(", sendInterval=");
        v9_0.append(v5);
        v9_0.append(", occlusionStatus=");
        v9_0.append(v6);
        v9_0.append(", groupMsgSplitMode=");
        v9_0.append(v7);
        v9_0.append(", contextLines=");
        v9_0.append(v8);
        v9_0.append(")");
        return v9_0.toString();
    }
}
