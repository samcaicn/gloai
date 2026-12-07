package com.yunke.api.live.model;
public final class InteractionStrategyResponse {
    private final String replyType;
    private final String ruleKey;
    private final int status;
    private final int triggerCoolDownTime;
    private final String triggerMatch;
    private final int triggerNum;

    public InteractionStrategyResponse(String p2, String p3, int p4, int p5, String p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "ruleKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "replyType");
        this.ruleKey = p2;
        this.triggerMatch = p3;
        this.triggerCoolDownTime = p4;
        this.triggerNum = p5;
        this.replyType = p6;
        this.status = p7;
        return;
    }

    public static synthetic com.yunke.api.live.model.InteractionStrategyResponse copy$default(com.yunke.api.live.model.InteractionStrategyResponse p0, String p1, String p2, int p3, int p4, String p5, int p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.ruleKey;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.triggerMatch;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.triggerCoolDownTime;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.triggerNum;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.replyType;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.status;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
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

    public final com.yunke.api.live.model.InteractionStrategyResponse copy(String p8, String p9, int p10, int p11, String p12, int p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "ruleKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "replyType");
        return new com.yunke.api.live.model.InteractionStrategyResponse(p8, p9, p10, p11, p12, p13);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.InteractionStrategyResponse)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.ruleKey, ((com.yunke.api.live.model.InteractionStrategyResponse) p5).ruleKey)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.triggerMatch, ((com.yunke.api.live.model.InteractionStrategyResponse) p5).triggerMatch)) {
                        if (this.triggerCoolDownTime == ((com.yunke.api.live.model.InteractionStrategyResponse) p5).triggerCoolDownTime) {
                            if (this.triggerNum == ((com.yunke.api.live.model.InteractionStrategyResponse) p5).triggerNum) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyType, ((com.yunke.api.live.model.InteractionStrategyResponse) p5).replyType)) {
                                    if (this.status == ((com.yunke.api.live.model.InteractionStrategyResponse) p5).status) {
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
            return 1;
        }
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
        int v1_7;
        int v0_10 = (this.ruleKey.hashCode() * 31);
        int v1_6 = this.triggerMatch;
        if (v1_6 != 0) {
            v1_7 = v1_6.hashCode();
        } else {
            v1_7 = 0;
        }
        return (((((((((v0_10 + v1_7) * 31) + Integer.hashCode(this.triggerCoolDownTime)) * 31) + Integer.hashCode(this.triggerNum)) * 31) + this.replyType.hashCode()) * 31) + Integer.hashCode(this.status));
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
        String v7_3 = this.status;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("InteractionStrategyResponse(ruleKey=");
        v5_1.append(v0_0);
        v5_1.append(", triggerMatch=");
        v5_1.append(v1);
        v5_1.append(", triggerCoolDownTime=");
        v5_1.append(v2);
        v5_1.append(", triggerNum=");
        v5_1.append(v3);
        v5_1.append(", replyType=");
        v5_1.append(v4);
        v5_1.append(", status=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }
}
