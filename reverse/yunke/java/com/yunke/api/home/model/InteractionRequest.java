package com.yunke.api.home.model;
public final class InteractionRequest implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final java.util.List interactions;
    private final String replyType;
    private final String ruleKey;
    private final int status;
    private final int triggerCoolDownTime;
    private final String triggerMatch;
    private final int triggerMaxNum;
    private final int triggerNum;

    static InteractionRequest()
    {
        com.yunke.api.home.model.InteractionRequest.CREATOR = new com.yunke.api.home.model.InteractionRequest$Creator();
        return;
    }

    public InteractionRequest(String p2, String p3, int p4, int p5, int p6, String p7, int p8, java.util.List p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "ruleKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "replyType");
        this.ruleKey = p2;
        this.triggerMatch = p3;
        this.triggerCoolDownTime = p4;
        this.triggerNum = p5;
        this.triggerMaxNum = p6;
        this.replyType = p7;
        this.status = p8;
        this.interactions = p9;
        return;
    }

    public synthetic InteractionRequest(String p1, String p2, int p3, int p4, int p5, String p6, int p7, java.util.List p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 16) != 0) {
            p5 = p4;
        }
        this(p1, p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public static synthetic com.yunke.api.home.model.InteractionRequest copy$default(com.yunke.api.home.model.InteractionRequest p0, String p1, String p2, int p3, int p4, int p5, String p6, int p7, java.util.List p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.ruleKey;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.triggerMatch;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.triggerCoolDownTime;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.triggerNum;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.triggerMaxNum;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.replyType;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.status;
        }
        if ((p9 & 128) != 0) {
            p8 = p0.interactions;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8);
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

    public final int component5()
    {
        return this.triggerMaxNum;
    }

    public final String component6()
    {
        return this.replyType;
    }

    public final int component7()
    {
        return this.status;
    }

    public final java.util.List component8()
    {
        return this.interactions;
    }

    public final com.yunke.api.home.model.InteractionRequest copy(String p10, String p11, int p12, int p13, int p14, String p15, int p16, java.util.List p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "ruleKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "replyType");
        return new com.yunke.api.home.model.InteractionRequest(p10, p11, p12, p13, p14, p15, p16, p17);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.home.model.InteractionRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.ruleKey, ((com.yunke.api.home.model.InteractionRequest) p5).ruleKey)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.triggerMatch, ((com.yunke.api.home.model.InteractionRequest) p5).triggerMatch)) {
                        if (this.triggerCoolDownTime == ((com.yunke.api.home.model.InteractionRequest) p5).triggerCoolDownTime) {
                            if (this.triggerNum == ((com.yunke.api.home.model.InteractionRequest) p5).triggerNum) {
                                if (this.triggerMaxNum == ((com.yunke.api.home.model.InteractionRequest) p5).triggerMaxNum) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyType, ((com.yunke.api.home.model.InteractionRequest) p5).replyType)) {
                                        if (this.status == ((com.yunke.api.home.model.InteractionRequest) p5).status) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.interactions, ((com.yunke.api.home.model.InteractionRequest) p5).interactions)) {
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
        int v1_11;
        int v0_10 = (this.ruleKey.hashCode() * 31);
        int v1_10 = this.triggerMatch;
        int v2 = 0;
        if (v1_10 != 0) {
            v1_11 = v1_10.hashCode();
        } else {
            v1_11 = 0;
        }
        int v0_14 = ((((((((((((v0_10 + v1_11) * 31) + Integer.hashCode(this.triggerCoolDownTime)) * 31) + Integer.hashCode(this.triggerNum)) * 31) + Integer.hashCode(this.triggerMaxNum)) * 31) + this.replyType.hashCode()) * 31) + Integer.hashCode(this.status)) * 31);
        java.util.List v3_1 = this.interactions;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_14 + v2);
    }

    public String toString()
    {
        String v0_0 = this.ruleKey;
        String v1 = this.triggerMatch;
        int v2 = this.triggerCoolDownTime;
        int v3 = this.triggerNum;
        int v4 = this.triggerMaxNum;
        String v5 = this.replyType;
        int v6 = this.status;
        String v9_3 = this.interactions;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("InteractionRequest(ruleKey=");
        v7_1.append(v0_0);
        v7_1.append(", triggerMatch=");
        v7_1.append(v1);
        v7_1.append(", triggerCoolDownTime=");
        v7_1.append(v2);
        v7_1.append(", triggerNum=");
        v7_1.append(v3);
        v7_1.append(", triggerMaxNum=");
        v7_1.append(v4);
        v7_1.append(", replyType=");
        v7_1.append(v5);
        v7_1.append(", status=");
        v7_1.append(v6);
        v7_1.append(", interactions=");
        v7_1.append(v9_3);
        v7_1.append(")");
        return v7_1.toString();
    }

    public void writeToParcel(android.os.Parcel p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "out");
        p2.writeString(this.ruleKey);
        p2.writeString(this.triggerMatch);
        p2.writeInt(this.triggerCoolDownTime);
        p2.writeInt(this.triggerNum);
        p2.writeInt(this.triggerMaxNum);
        p2.writeString(this.replyType);
        p2.writeInt(this.status);
        java.util.Iterator v1_1 = this.interactions;
        if (v1_1 != null) {
            p2.writeInt(1);
            p2.writeInt(v1_1.size());
            java.util.Iterator v1_2 = v1_1.iterator();
            while (v1_2.hasNext()) {
                ((com.yunke.api.home.model.InteractionId) v1_2.next()).writeToParcel(p2, p3);
            }
            return;
        } else {
            p2.writeInt(0);
            return;
        }
    }
}
