package com.yunke.api.rpa.model;
public final class KeywordRule implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final java.util.List interactions;
    private int replayTextIndex;
    private int replayVoiceIndex;
    private final String replyType;
    private int triggerCoolDownTime;
    private final String triggerMatch;

    static KeywordRule()
    {
        com.yunke.api.rpa.model.KeywordRule.CREATOR = new com.yunke.api.rpa.model.KeywordRule$Creator();
        return;
    }

    public KeywordRule(int p2, String p3, String p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "replyType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "interactions");
        this.triggerCoolDownTime = p2;
        this.triggerMatch = p3;
        this.replyType = p4;
        this.interactions = p5;
        this.replayTextIndex = -1;
        this.replayVoiceIndex = -1;
        return;
    }

    public static synthetic com.yunke.api.rpa.model.KeywordRule copy$default(com.yunke.api.rpa.model.KeywordRule p0, int p1, String p2, String p3, java.util.List p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.triggerCoolDownTime;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.triggerMatch;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.replyType;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.interactions;
        }
        return p0.copy(p1, p2, p3, p4);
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

    public final String component2()
    {
        return this.triggerMatch;
    }

    public final String component3()
    {
        return this.replyType;
    }

    public final java.util.List component4()
    {
        return this.interactions;
    }

    public final com.yunke.api.rpa.model.KeywordRule copy(int p1, String p2, String p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "replyType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "interactions");
        com.yunke.api.rpa.model.KeywordRule v0_2 = new com.yunke.api.rpa.model.KeywordRule;
        v0_2(p1, p2, p3, p4);
        return v0_2;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.rpa.model.KeywordRule)) {
                if (this.triggerCoolDownTime == ((com.yunke.api.rpa.model.KeywordRule) p5).triggerCoolDownTime) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.triggerMatch, ((com.yunke.api.rpa.model.KeywordRule) p5).triggerMatch)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyType, ((com.yunke.api.rpa.model.KeywordRule) p5).replyType)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.interactions, ((com.yunke.api.rpa.model.KeywordRule) p5).interactions)) {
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
            return 1;
        }
    }

    public final java.util.List getInteractions()
    {
        return this.interactions;
    }

    public final com.yunke.api.live.model.InteractionReplyDetail getNextTextReply(com.yunke.api.rpa.model.ReplyDetail p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "replyDetail");
        kotlin.random.Random$Default v0_5 = p4.getTextList();
        if ((v0_5 != null) && (!v0_5.isEmpty())) {
            if (!this.playInSequence()) {
                com.yunke.api.live.model.InteractionReplyDetail v3_1 = p4.getTextList();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
                int v4_1 = p4.getTextList();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1);
                return ((com.yunke.api.live.model.InteractionReplyDetail) v3_1.get(kotlin.random.Random.Default.nextInt(v4_1.size())));
            } else {
                kotlin.random.Random$Default v0_4 = (this.replayTextIndex + 1);
                this.replayTextIndex = v0_4;
                int v2_0 = p4.getTextList();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_0);
                this.replayTextIndex = (v0_4 % v2_0.size());
                int v4_4 = p4.getTextList();
                if (v4_4 == 0) {
                    return 0;
                } else {
                    return ((com.yunke.api.live.model.InteractionReplyDetail) v4_4.get(this.replayTextIndex));
                }
            }
        } else {
            return 0;
        }
    }

    public final com.yunke.api.live.model.InteractionReplyDetail getNextVoiceReply(com.yunke.api.rpa.model.ReplyDetail p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "replyDetail");
        kotlin.random.Random$Default v0_5 = p4.getVoiceList();
        if ((v0_5 != null) && (!v0_5.isEmpty())) {
            if (!this.playInSequence()) {
                com.yunke.api.live.model.InteractionReplyDetail v3_1 = p4.getVoiceList();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
                int v4_1 = p4.getVoiceList();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1);
                return ((com.yunke.api.live.model.InteractionReplyDetail) v3_1.get(kotlin.random.Random.Default.nextInt(v4_1.size())));
            } else {
                kotlin.random.Random$Default v0_4 = (this.replayVoiceIndex + 1);
                this.replayVoiceIndex = v0_4;
                int v2_0 = p4.getVoiceList();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_0);
                this.replayVoiceIndex = (v0_4 % v2_0.size());
                int v4_4 = p4.getVoiceList();
                if (v4_4 == 0) {
                    return 0;
                } else {
                    return ((com.yunke.api.live.model.InteractionReplyDetail) v4_4.get(this.replayVoiceIndex));
                }
            }
        } else {
            return 0;
        }
    }

    public final int getReplayTextIndex()
    {
        return this.replayTextIndex;
    }

    public final int getReplayVoiceIndex()
    {
        return this.replayVoiceIndex;
    }

    public final String getReplyType()
    {
        return this.replyType;
    }

    public final int getTriggerCoolDownTime()
    {
        return this.triggerCoolDownTime;
    }

    public final String getTriggerMatch()
    {
        return this.triggerMatch;
    }

    public int hashCode()
    {
        int v1_3;
        int v0_6 = (Integer.hashCode(this.triggerCoolDownTime) * 31);
        int v1_2 = this.triggerMatch;
        if (v1_2 != 0) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        return (((((v0_6 + v1_3) * 31) + this.replyType.hashCode()) * 31) + this.interactions.hashCode());
    }

    public final boolean isKeywordMatchAccurate()
    {
        return kotlin.jvm.internal.Intrinsics.areEqual(this.triggerMatch, "exact");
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
        String v3_1 = this.triggerMatch;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("KeywordRule(triggerCoolDownTime=");
        v1_1.append(v0_0);
        v1_1.append(", triggerMatch=");
        v1_1.append(v3_1);
        v1_1.append(" )");
        return v1_1.toString();
    }

    public void writeToParcel(android.os.Parcel p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "out");
        p2.writeInt(this.triggerCoolDownTime);
        p2.writeString(this.triggerMatch);
        p2.writeString(this.replyType);
        java.util.Iterator v1_2 = this.interactions;
        p2.writeInt(v1_2.size());
        java.util.Iterator v1_1 = v1_2.iterator();
        while (v1_1.hasNext()) {
            ((com.yunke.api.live.model.InteractionActionDetail) v1_1.next()).writeToParcel(p2, p3);
        }
        return;
    }
}
