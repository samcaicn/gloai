package com.yunke.repository.model;
public final class WeChatGrowthTaskModel {
    private int friendCircleType;
    private String labels;
    private String sendMsg;
    private int sendMsgType;
    private int startTime;
    private String type;
    private int videoType;

    public WeChatGrowthTaskModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public WeChatGrowthTaskModel(String p2, int p3, int p4, int p5, String p6, int p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "sendMsg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "labels");
        this.type = p2;
        this.videoType = p3;
        this.friendCircleType = p4;
        this.sendMsgType = p5;
        this.sendMsg = p6;
        this.startTime = p7;
        this.labels = p8;
        return;
    }

    public synthetic WeChatGrowthTaskModel(String p3, int p4, int p5, int p6, String p7, int p8, String p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 1) != 0) {
            p3 = "";
        }
        if ((p10 & 2) != 0) {
            p4 = 1;
        }
        if ((p10 & 4) != 0) {
            p5 = 1;
        }
        if ((p10 & 8) != 0) {
            p6 = 0;
        }
        if ((p10 & 16) != 0) {
            p7 = "";
        }
        if ((p10 & 32) != 0) {
            p8 = 0;
        }
        String v10_2;
        if ((p10 & 64) == 0) {
            v10_2 = p9;
        } else {
            v10_2 = "";
        }
        this(p3, p4, p5, p6, p7, p8, v10_2);
        return;
    }

    public static synthetic com.yunke.repository.model.WeChatGrowthTaskModel copy$default(com.yunke.repository.model.WeChatGrowthTaskModel p0, String p1, int p2, int p3, int p4, String p5, int p6, String p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.type;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.videoType;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.friendCircleType;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.sendMsgType;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.sendMsg;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.startTime;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.labels;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.type;
    }

    public final int component2()
    {
        return this.videoType;
    }

    public final int component3()
    {
        return this.friendCircleType;
    }

    public final int component4()
    {
        return this.sendMsgType;
    }

    public final String component5()
    {
        return this.sendMsg;
    }

    public final int component6()
    {
        return this.startTime;
    }

    public final String component7()
    {
        return this.labels;
    }

    public final com.yunke.repository.model.WeChatGrowthTaskModel copy(String p10, int p11, int p12, int p13, String p14, int p15, String p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "sendMsg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "labels");
        return new com.yunke.repository.model.WeChatGrowthTaskModel(p10, p11, p12, p13, p14, p15, p16);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.WeChatGrowthTaskModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.repository.model.WeChatGrowthTaskModel) p5).type)) {
                    if (this.videoType == ((com.yunke.repository.model.WeChatGrowthTaskModel) p5).videoType) {
                        if (this.friendCircleType == ((com.yunke.repository.model.WeChatGrowthTaskModel) p5).friendCircleType) {
                            if (this.sendMsgType == ((com.yunke.repository.model.WeChatGrowthTaskModel) p5).sendMsgType) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.sendMsg, ((com.yunke.repository.model.WeChatGrowthTaskModel) p5).sendMsg)) {
                                    if (this.startTime == ((com.yunke.repository.model.WeChatGrowthTaskModel) p5).startTime) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.labels, ((com.yunke.repository.model.WeChatGrowthTaskModel) p5).labels)) {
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
            return 1;
        }
    }

    public final int getFriendCircleType()
    {
        return this.friendCircleType;
    }

    public final String getLabels()
    {
        return this.labels;
    }

    public final String getSendMsg()
    {
        return this.sendMsg;
    }

    public final int getSendMsgType()
    {
        return this.sendMsgType;
    }

    public final int getStartTime()
    {
        return this.startTime;
    }

    public final String getType()
    {
        return this.type;
    }

    public final int getVideoType()
    {
        return this.videoType;
    }

    public int hashCode()
    {
        return ((((((((((((this.type.hashCode() * 31) + Integer.hashCode(this.videoType)) * 31) + Integer.hashCode(this.friendCircleType)) * 31) + Integer.hashCode(this.sendMsgType)) * 31) + this.sendMsg.hashCode()) * 31) + Integer.hashCode(this.startTime)) * 31) + this.labels.hashCode());
    }

    public final void setFriendCircleType(int p1)
    {
        this.friendCircleType = p1;
        return;
    }

    public final void setLabels(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.labels = p2;
        return;
    }

    public final void setSendMsg(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.sendMsg = p2;
        return;
    }

    public final void setSendMsgType(int p1)
    {
        this.sendMsgType = p1;
        return;
    }

    public final void setStartTime(int p1)
    {
        this.startTime = p1;
        return;
    }

    public final void setType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.type = p2;
        return;
    }

    public final void setVideoType(int p1)
    {
        this.videoType = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.type;
        int v1 = this.videoType;
        int v2 = this.friendCircleType;
        int v3 = this.sendMsgType;
        String v4 = this.sendMsg;
        int v5 = this.startTime;
        String v6 = this.labels;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("WeChatGrowthTaskModel(type=");
        v7_1.append(v0_0);
        v7_1.append(", videoType=");
        v7_1.append(v1);
        v7_1.append(", friendCircleType=");
        v7_1.append(v2);
        v7_1.append(", sendMsgType=");
        v7_1.append(v3);
        v7_1.append(", sendMsg=");
        v7_1.append(v4);
        v7_1.append(", startTime=");
        v7_1.append(v5);
        v7_1.append(", labels=");
        v7_1.append(v6);
        v7_1.append(")");
        return v7_1.toString();
    }
}
