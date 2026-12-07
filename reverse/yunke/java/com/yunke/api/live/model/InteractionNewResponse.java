package com.yunke.api.live.model;
public final class InteractionNewResponse implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final java.util.List interactions;
    private final String replyType;
    private final String ruleKey;
    private final int status;
    private final int triggerCoolDownTime;
    private final String triggerMatch;
    private final int triggerNum;

    static InteractionNewResponse()
    {
        com.yunke.api.live.model.InteractionNewResponse.CREATOR = new com.yunke.api.live.model.InteractionNewResponse$Creator();
        return;
    }

    public InteractionNewResponse(String p2, String p3, int p4, int p5, String p6, int p7, java.util.List p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "ruleKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "replyType");
        this.ruleKey = p2;
        this.triggerMatch = p3;
        this.triggerCoolDownTime = p4;
        this.triggerNum = p5;
        this.replyType = p6;
        this.status = p7;
        this.interactions = p8;
        return;
    }

    public static synthetic com.yunke.api.live.model.InteractionNewResponse copy$default(com.yunke.api.live.model.InteractionNewResponse p0, String p1, String p2, int p3, int p4, String p5, int p6, java.util.List p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.ruleKey;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.triggerMatch;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.triggerCoolDownTime;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.triggerNum;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.replyType;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.status;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.interactions;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.ruleKey;
    }

    public final String component2()
    {
        return this.triggerMatch;
    }

    public final int component3()
    {
        return this.triggerCoolDownTime;
    }

    public final int component4()
    {
        return this.triggerNum;
    }

    public final String component5()
    {
        return this.replyType;
    }

    public final int component6()
    {
        return this.status;
    }

    public final java.util.List component7()
    {
        return this.interactions;
    }

    public final com.yunke.api.live.model.InteractionNewResponse copy(String p9, String p10, int p11, int p12, String p13, int p14, java.util.List p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "ruleKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "replyType");
        return new com.yunke.api.live.model.InteractionNewResponse(p9, p10, p11, p12, p13, p14, p15);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.InteractionNewResponse)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.ruleKey, ((com.yunke.api.live.model.InteractionNewResponse) p5).ruleKey)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.triggerMatch, ((com.yunke.api.live.model.InteractionNewResponse) p5).triggerMatch)) {
                        if (this.triggerCoolDownTime == ((com.yunke.api.live.model.InteractionNewResponse) p5).triggerCoolDownTime) {
                            if (this.triggerNum == ((com.yunke.api.live.model.InteractionNewResponse) p5).triggerNum) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyType, ((com.yunke.api.live.model.InteractionNewResponse) p5).replyType)) {
                                    if (this.status == ((com.yunke.api.live.model.InteractionNewResponse) p5).status) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.interactions, ((com.yunke.api.live.model.InteractionNewResponse) p5).interactions)) {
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

    public final java.util.List getInteractions()
    {
        return this.interactions;
    }

    public final String getReplyType()
    {
        return this.replyType;
    }

    public final String getRuleKey()
    {
        return this.ruleKey;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public final int getTriggerCoolDownTime()
    {
        return this.triggerCoolDownTime;
    }

    public final String getTriggerMatch()
    {
        return this.triggerMatch;
    }

    public final int getTriggerNum()
    {
        return this.triggerNum;
    }

    public int hashCode()
    {
        int v1_9;
        int v0_10 = (this.ruleKey.hashCode() * 31);
        int v1_8 = this.triggerMatch;
        int v2 = 0;
        if (v1_8 != 0) {
            v1_9 = v1_8.hashCode();
        } else {
            v1_9 = 0;
        }
        int v0_12 = ((((((((((v0_10 + v1_9) * 31) + Integer.hashCode(this.triggerCoolDownTime)) * 31) + Integer.hashCode(this.triggerNum)) * 31) + this.replyType.hashCode()) * 31) + Integer.hashCode(this.status)) * 31);
        java.util.List v3_1 = this.interactions;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_12 + v2);
    }

    public final boolean isEnable()
    {
        if (this.status != 1) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean isKeywordMatchAccurate()
    {
        return kotlin.jvm.internal.Intrinsics.areEqual(this.triggerMatch, "exact");
    }

    public final boolean playInSequence()
    {
        return kotlin.jvm.internal.Intrinsics.areEqual(this.replyType, "one_by_one");
    }

    public String toString()
    {
        String v0_0 = this.ruleKey;
        String v1 = this.triggerMatch;
        int v2 = this.triggerCoolDownTime;
        int v3 = this.triggerNum;
        String v4 = this.replyType;
        int v5 = this.status;
        String v8_3 = this.interactions;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("InteractionNewResponse(ruleKey=");
        v6_1.append(v0_0);
        v6_1.append(", triggerMatch=");
        v6_1.append(v1);
        v6_1.append(", triggerCoolDownTime=");
        v6_1.append(v2);
        v6_1.append(", triggerNum=");
        v6_1.append(v3);
        v6_1.append(", replyType=");
        v6_1.append(v4);
        v6_1.append(", status=");
        v6_1.append(v5);
        v6_1.append(", interactions=");
        v6_1.append(v8_3);
        v6_1.append(")");
        return v6_1.toString();
    }

    public void writeToParcel(android.os.Parcel p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "out");
        p2.writeString(this.ruleKey);
        p2.writeString(this.triggerMatch);
        p2.writeInt(this.triggerCoolDownTime);
        p2.writeInt(this.triggerNum);
        p2.writeString(this.replyType);
        p2.writeInt(this.status);
        java.util.Iterator v1_1 = this.interactions;
        if (v1_1 != null) {
            p2.writeInt(1);
            p2.writeInt(v1_1.size());
            java.util.Iterator v1_2 = v1_1.iterator();
            while (v1_2.hasNext()) {
                ((com.yunke.api.live.model.InteractionAction) v1_2.next()).writeToParcel(p2, p3);
            }
            return;
        } else {
            p2.writeInt(0);
            return;
        }
    }
}
