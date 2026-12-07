package com.yunke.api.rpa.model;
public final class CommonInteractionRule implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private int replayTextIndex;
    private int replayVoiceIndex;
    private final com.yunke.api.rpa.model.ReplyDetail replyDetail;
    private final String replyType;
    private int triggerCoolDownTime;
    private final int triggerMaxNum;
    private final int triggerNum;

    static CommonInteractionRule()
    {
        com.yunke.api.rpa.model.CommonInteractionRule.CREATOR = new com.yunke.api.rpa.model.CommonInteractionRule$Creator();
        return;
    }

    public CommonInteractionRule(int p2, int p3, int p4, String p5, com.yunke.api.rpa.model.ReplyDetail p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "replyType");
        this.triggerCoolDownTime = p2;
        this.triggerNum = p3;
        this.triggerMaxNum = p4;
        this.replyType = p5;
        this.replyDetail = p6;
        this.replayTextIndex = -1;
        this.replayVoiceIndex = -1;
        return;
    }

    public static synthetic com.yunke.api.rpa.model.CommonInteractionRule copy$default(com.yunke.api.rpa.model.CommonInteractionRule p0, int p1, int p2, int p3, String p4, com.yunke.api.rpa.model.ReplyDetail p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.triggerCoolDownTime;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.triggerNum;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.triggerMaxNum;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.replyType;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.replyDetail;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public static synthetic void getReplayTextIndex$annotations()
    {
        return;
    }

    public static synthetic void getReplayVoiceIndex$annotations()
    {
        return;
    }

    private final boolean playInSequence()
    {
        return kotlin.jvm.internal.Intrinsics.areEqual(this.replyType, "one_by_one");
    }

    public final int component1()
    {
        return this.triggerCoolDownTime;
    }

    public final int component2()
    {
        return this.triggerNum;
    }

    public final int component3()
    {
        return this.triggerMaxNum;
    }

    public final String component4()
    {
        return this.replyType;
    }

    public final com.yunke.api.rpa.model.ReplyDetail component5()
    {
        return this.replyDetail;
    }

    public final com.yunke.api.rpa.model.CommonInteractionRule copy(int p7, int p8, int p9, String p10, com.yunke.api.rpa.model.ReplyDetail p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "replyType");
        return new com.yunke.api.rpa.model.CommonInteractionRule(p7, p8, p9, p10, p11);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.rpa.model.CommonInteractionRule)) {
                if (this.triggerCoolDownTime == ((com.yunke.api.rpa.model.CommonInteractionRule) p5).triggerCoolDownTime) {
                    if (this.triggerNum == ((com.yunke.api.rpa.model.CommonInteractionRule) p5).triggerNum) {
                        if (this.triggerMaxNum == ((com.yunke.api.rpa.model.CommonInteractionRule) p5).triggerMaxNum) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyType, ((com.yunke.api.rpa.model.CommonInteractionRule) p5).replyType)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyDetail, ((com.yunke.api.rpa.model.CommonInteractionRule) p5).replyDetail)) {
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
            return 1;
        }
    }

    public final com.yunke.api.live.model.InteractionReplyDetail getNextTextReply()
    {
        java.util.List v0_0 = this.replyDetail;
        if (v0_0 != null) {
            java.util.List v0_7 = v0_0.getTextList();
            if ((v0_7 != null) && (!v0_7.isEmpty())) {
                if (!this.playInSequence()) {
                    java.util.List v0_3 = this.replyDetail.getTextList();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
                    com.yunke.api.live.model.InteractionReplyDetail v3_2 = this.replyDetail.getTextList();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v3_2);
                    return ((com.yunke.api.live.model.InteractionReplyDetail) v0_3.get(kotlin.random.Random.Default.nextInt(v3_2.size())));
                } else {
                    java.util.List v0_5 = (this.replayTextIndex + 1);
                    this.replayTextIndex = v0_5;
                    int v2_1 = this.replyDetail.getTextList();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
                    this.replayTextIndex = (v0_5 % v2_1.size());
                    java.util.List v0_9 = this.replyDetail.getTextList();
                    if (v0_9 == null) {
                        return 0;
                    } else {
                        return ((com.yunke.api.live.model.InteractionReplyDetail) v0_9.get(this.replayTextIndex));
                    }
                }
            }
        }
        return 0;
    }

    public final com.yunke.api.live.model.InteractionReplyDetail getNextVoiceReply()
    {
        java.util.List v0_0 = this.replyDetail;
        if (v0_0 != null) {
            java.util.List v0_7 = v0_0.getVoiceList();
            if ((v0_7 != null) && (!v0_7.isEmpty())) {
                if (!this.playInSequence()) {
                    java.util.List v0_3 = this.replyDetail.getVoiceList();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
                    com.yunke.api.live.model.InteractionReplyDetail v3_2 = this.replyDetail.getVoiceList();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v3_2);
                    return ((com.yunke.api.live.model.InteractionReplyDetail) v0_3.get(kotlin.random.Random.Default.nextInt(v3_2.size())));
                } else {
                    java.util.List v0_5 = (this.replayVoiceIndex + 1);
                    this.replayVoiceIndex = v0_5;
                    int v2_1 = this.replyDetail.getVoiceList();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
                    this.replayVoiceIndex = (v0_5 % v2_1.size());
                    java.util.List v0_9 = this.replyDetail.getVoiceList();
                    if (v0_9 == null) {
                        return 0;
                    } else {
                        return ((com.yunke.api.live.model.InteractionReplyDetail) v0_9.get(this.replayVoiceIndex));
                    }
                }
            }
        }
        return 0;
    }

    public final int getReplayTextIndex()
    {
        return this.replayTextIndex;
    }

    public final int getReplayVoiceIndex()
    {
        return this.replayVoiceIndex;
    }

    public final com.yunke.api.rpa.model.ReplyDetail getReplyDetail()
    {
        return this.replyDetail;
    }

    public final String getReplyType()
    {
        return this.replyType;
    }

    public final int getTriggerCoolDownTime()
    {
        return this.triggerCoolDownTime;
    }

    public final int getTriggerMaxNum()
    {
        return this.triggerMaxNum;
    }

    public final int getTriggerNum()
    {
        return this.triggerNum;
    }

    public int hashCode()
    {
        int v2_2;
        int v0_4 = (((((((Integer.hashCode(this.triggerCoolDownTime) * 31) + Integer.hashCode(this.triggerNum)) * 31) + Integer.hashCode(this.triggerMaxNum)) * 31) + this.replyType.hashCode()) * 31);
        int v2_1 = this.replyDetail;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        return (v0_4 + v2_2);
    }

    public final void setReplayTextIndex(int p1)
    {
        this.replayTextIndex = p1;
        return;
    }

    public final void setReplayVoiceIndex(int p1)
    {
        this.replayVoiceIndex = p1;
        return;
    }

    public final void setTriggerCoolDownTime(int p1)
    {
        this.triggerCoolDownTime = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.triggerCoolDownTime;
        int v1 = this.triggerNum;
        int v2 = this.triggerMaxNum;
        String v3 = this.replyType;
        String v6_3 = this.replyDetail;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("CommonInteractionRule(triggerCoolDownTime=");
        v4_1.append(v0_0);
        v4_1.append(", triggerNum=");
        v4_1.append(v1);
        v4_1.append(", triggerMaxNum=");
        v4_1.append(v2);
        v4_1.append(", replyType=");
        v4_1.append(v3);
        v4_1.append(", replyDetail=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }

    public void writeToParcel(android.os.Parcel p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "out");
        p2.writeInt(this.triggerCoolDownTime);
        p2.writeInt(this.triggerNum);
        p2.writeInt(this.triggerMaxNum);
        p2.writeString(this.replyType);
        int v1_1 = this.replyDetail;
        if (v1_1 != 0) {
            p2.writeInt(1);
            v1_1.writeToParcel(p2, p3);
            return;
        } else {
            p2.writeInt(0);
            return;
        }
    }
}
