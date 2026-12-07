package com.yunke.api.rpa.model;
public final class InteractionNewRule implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private String aiLanguage;
    private int aiNumberPersonCommentTime;
    private int aiNumberPersonLiveTime;
    private boolean aiNumberPersonSwitch;
    private com.yunke.api.rpa.model.CommonInteractionRule beforeCloseRule;
    private com.yunke.api.rpa.model.KeywordRule danmuRule;
    private com.yunke.api.rpa.model.CommonInteractionRule durationRule;
    private com.yunke.api.rpa.model.CommonInteractionRule enterRule;
    private com.yunke.api.rpa.model.CommonInteractionRule followRule;
    private boolean isRemoteReply;
    private com.yunke.api.rpa.model.CommonInteractionRule likeRule;

    static InteractionNewRule()
    {
        com.yunke.api.rpa.model.InteractionNewRule.CREATOR = new com.yunke.api.rpa.model.InteractionNewRule$Creator();
        return;
    }

    public InteractionNewRule()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
        return;
    }

    public InteractionNewRule(boolean p2, int p3, int p4, String p5, com.yunke.api.rpa.model.KeywordRule p6, com.yunke.api.rpa.model.CommonInteractionRule p7, com.yunke.api.rpa.model.CommonInteractionRule p8, com.yunke.api.rpa.model.CommonInteractionRule p9, com.yunke.api.rpa.model.CommonInteractionRule p10, com.yunke.api.rpa.model.CommonInteractionRule p11, boolean p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "aiLanguage");
        this.aiNumberPersonSwitch = p2;
        this.aiNumberPersonCommentTime = p3;
        this.aiNumberPersonLiveTime = p4;
        this.aiLanguage = p5;
        this.danmuRule = p6;
        this.likeRule = p7;
        this.followRule = p8;
        this.enterRule = p9;
        this.durationRule = p10;
        this.beforeCloseRule = p11;
        this.isRemoteReply = p12;
        return;
    }

    public synthetic InteractionNewRule(boolean p2, int p3, int p4, String p5, com.yunke.api.rpa.model.KeywordRule p6, com.yunke.api.rpa.model.CommonInteractionRule p7, com.yunke.api.rpa.model.CommonInteractionRule p8, com.yunke.api.rpa.model.CommonInteractionRule p9, com.yunke.api.rpa.model.CommonInteractionRule p10, com.yunke.api.rpa.model.CommonInteractionRule p11, boolean p12, int p13, kotlin.jvm.internal.DefaultConstructorMarker p14)
    {
        if ((p13 & 1) != 0) {
            p2 = 0;
        }
        if ((p13 & 2) != 0) {
            p3 = 15;
        }
        if ((p13 & 4) != 0) {
            p4 = 30;
        }
        if ((p13 & 8) != 0) {
            p5 = "中文";
        }
        if ((p13 & 16) != 0) {
            p6 = 0;
        }
        if ((p13 & 32) != 0) {
            p7 = 0;
        }
        if ((p13 & 64) != 0) {
            p8 = 0;
        }
        if ((p13 & 128) != 0) {
            p9 = 0;
        }
        if ((p13 & 256) != 0) {
            p10 = 0;
        }
        if ((p13 & 512) != 0) {
            p11 = 0;
        }
        if ((p13 & 1024) != 0) {
            p12 = 1;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
        return;
    }

    public static synthetic com.yunke.api.rpa.model.InteractionNewRule copy$default(com.yunke.api.rpa.model.InteractionNewRule p0, boolean p1, int p2, int p3, String p4, com.yunke.api.rpa.model.KeywordRule p5, com.yunke.api.rpa.model.CommonInteractionRule p6, com.yunke.api.rpa.model.CommonInteractionRule p7, com.yunke.api.rpa.model.CommonInteractionRule p8, com.yunke.api.rpa.model.CommonInteractionRule p9, com.yunke.api.rpa.model.CommonInteractionRule p10, boolean p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p1 = p0.aiNumberPersonSwitch;
        }
        if ((p12 & 2) != 0) {
            p2 = p0.aiNumberPersonCommentTime;
        }
        if ((p12 & 4) != 0) {
            p3 = p0.aiNumberPersonLiveTime;
        }
        if ((p12 & 8) != 0) {
            p4 = p0.aiLanguage;
        }
        if ((p12 & 16) != 0) {
            p5 = p0.danmuRule;
        }
        if ((p12 & 32) != 0) {
            p6 = p0.likeRule;
        }
        if ((p12 & 64) != 0) {
            p7 = p0.followRule;
        }
        if ((p12 & 128) != 0) {
            p8 = p0.enterRule;
        }
        if ((p12 & 256) != 0) {
            p9 = p0.durationRule;
        }
        if ((p12 & 512) != 0) {
            p10 = p0.beforeCloseRule;
        }
        if ((p12 & 1024) != 0) {
            p11 = p0.isRemoteReply;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public final boolean component1()
    {
        return this.aiNumberPersonSwitch;
    }

    public final com.yunke.api.rpa.model.CommonInteractionRule component10()
    {
        return this.beforeCloseRule;
    }

    public final boolean component11()
    {
        return this.isRemoteReply;
    }

    public final int component2()
    {
        return this.aiNumberPersonCommentTime;
    }

    public final int component3()
    {
        return this.aiNumberPersonLiveTime;
    }

    public final String component4()
    {
        return this.aiLanguage;
    }

    public final com.yunke.api.rpa.model.KeywordRule component5()
    {
        return this.danmuRule;
    }

    public final com.yunke.api.rpa.model.CommonInteractionRule component6()
    {
        return this.likeRule;
    }

    public final com.yunke.api.rpa.model.CommonInteractionRule component7()
    {
        return this.followRule;
    }

    public final com.yunke.api.rpa.model.CommonInteractionRule component8()
    {
        return this.enterRule;
    }

    public final com.yunke.api.rpa.model.CommonInteractionRule component9()
    {
        return this.durationRule;
    }

    public final com.yunke.api.rpa.model.InteractionNewRule copy(boolean p13, int p14, int p15, String p16, com.yunke.api.rpa.model.KeywordRule p17, com.yunke.api.rpa.model.CommonInteractionRule p18, com.yunke.api.rpa.model.CommonInteractionRule p19, com.yunke.api.rpa.model.CommonInteractionRule p20, com.yunke.api.rpa.model.CommonInteractionRule p21, com.yunke.api.rpa.model.CommonInteractionRule p22, boolean p23)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "aiLanguage");
        return new com.yunke.api.rpa.model.InteractionNewRule(p13, p14, p15, p16, p17, p18, p19, p20, p21, p22, p23);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.rpa.model.InteractionNewRule)) {
                if (this.aiNumberPersonSwitch == ((com.yunke.api.rpa.model.InteractionNewRule) p5).aiNumberPersonSwitch) {
                    if (this.aiNumberPersonCommentTime == ((com.yunke.api.rpa.model.InteractionNewRule) p5).aiNumberPersonCommentTime) {
                        if (this.aiNumberPersonLiveTime == ((com.yunke.api.rpa.model.InteractionNewRule) p5).aiNumberPersonLiveTime) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.aiLanguage, ((com.yunke.api.rpa.model.InteractionNewRule) p5).aiLanguage)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.danmuRule, ((com.yunke.api.rpa.model.InteractionNewRule) p5).danmuRule)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.likeRule, ((com.yunke.api.rpa.model.InteractionNewRule) p5).likeRule)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.followRule, ((com.yunke.api.rpa.model.InteractionNewRule) p5).followRule)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.enterRule, ((com.yunke.api.rpa.model.InteractionNewRule) p5).enterRule)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.durationRule, ((com.yunke.api.rpa.model.InteractionNewRule) p5).durationRule)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.beforeCloseRule, ((com.yunke.api.rpa.model.InteractionNewRule) p5).beforeCloseRule)) {
                                                        if (this.isRemoteReply == ((com.yunke.api.rpa.model.InteractionNewRule) p5).isRemoteReply) {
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
            return 1;
        }
    }

    public final String getAiLanguage()
    {
        return this.aiLanguage;
    }

    public final int getAiNumberPersonCommentTime()
    {
        return this.aiNumberPersonCommentTime;
    }

    public final int getAiNumberPersonLiveTime()
    {
        return this.aiNumberPersonLiveTime;
    }

    public final boolean getAiNumberPersonSwitch()
    {
        return this.aiNumberPersonSwitch;
    }

    public final com.yunke.api.rpa.model.CommonInteractionRule getBeforeCloseRule()
    {
        return this.beforeCloseRule;
    }

    public final com.yunke.api.rpa.model.KeywordRule getDanmuRule()
    {
        return this.danmuRule;
    }

    public final com.yunke.api.rpa.model.CommonInteractionRule getDurationRule()
    {
        return this.durationRule;
    }

    public final com.yunke.api.rpa.model.CommonInteractionRule getEnterRule()
    {
        return this.enterRule;
    }

    public final com.yunke.api.rpa.model.CommonInteractionRule getFollowRule()
    {
        return this.followRule;
    }

    public final com.yunke.api.rpa.model.CommonInteractionRule getLikeRule()
    {
        return this.likeRule;
    }

    public int hashCode()
    {
        com.yunke.api.rpa.model.CommonInteractionRule v1_4;
        int v0_4 = (((((((Boolean.hashCode(this.aiNumberPersonSwitch) * 31) + Integer.hashCode(this.aiNumberPersonCommentTime)) * 31) + Integer.hashCode(this.aiNumberPersonLiveTime)) * 31) + this.aiLanguage.hashCode()) * 31);
        com.yunke.api.rpa.model.CommonInteractionRule v1_3 = this.danmuRule;
        int v2 = 0;
        if (v1_3 != null) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        com.yunke.api.rpa.model.CommonInteractionRule v1_6;
        int v0_7 = ((v0_4 + v1_4) * 31);
        com.yunke.api.rpa.model.CommonInteractionRule v1_5 = this.likeRule;
        if (v1_5 != null) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        com.yunke.api.rpa.model.CommonInteractionRule v1_8;
        int v0_10 = ((v0_7 + v1_6) * 31);
        com.yunke.api.rpa.model.CommonInteractionRule v1_7 = this.followRule;
        if (v1_7 != null) {
            v1_8 = v1_7.hashCode();
        } else {
            v1_8 = 0;
        }
        com.yunke.api.rpa.model.CommonInteractionRule v1_11;
        int v0_12 = ((v0_10 + v1_8) * 31);
        com.yunke.api.rpa.model.CommonInteractionRule v1_10 = this.enterRule;
        if (v1_10 != null) {
            v1_11 = v1_10.hashCode();
        } else {
            v1_11 = 0;
        }
        com.yunke.api.rpa.model.CommonInteractionRule v1_13;
        int v0_14 = ((v0_12 + v1_11) * 31);
        com.yunke.api.rpa.model.CommonInteractionRule v1_12 = this.durationRule;
        if (v1_12 != null) {
            v1_13 = v1_12.hashCode();
        } else {
            v1_13 = 0;
        }
        int v0_16 = ((v0_14 + v1_13) * 31);
        com.yunke.api.rpa.model.CommonInteractionRule v1_14 = this.beforeCloseRule;
        if (v1_14 != null) {
            v2 = v1_14.hashCode();
        }
        return (((v0_16 + v2) * 31) + Boolean.hashCode(this.isRemoteReply));
    }

    public final boolean isAIReplyOpen()
    {
        if ((!this.aiNumberPersonSwitch) || (this.aiNumberPersonCommentTime <= 0)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean isAIWarmupOpen()
    {
        if (this.aiNumberPersonSwitch) {
            int v1_1 = this.aiNumberPersonLiveTime;
            if ((v1_1 > 0) && (v1_1 != 2147483647)) {
                return 1;
            }
        }
        return 0;
    }

    public final boolean isRemoteReply()
    {
        return this.isRemoteReply;
    }

    public final void setAiLanguage(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.aiLanguage = p2;
        return;
    }

    public final void setAiNumberPersonCommentTime(int p1)
    {
        this.aiNumberPersonCommentTime = p1;
        return;
    }

    public final void setAiNumberPersonLiveTime(int p1)
    {
        this.aiNumberPersonLiveTime = p1;
        return;
    }

    public final void setAiNumberPersonSwitch(boolean p1)
    {
        this.aiNumberPersonSwitch = p1;
        return;
    }

    public final void setBeforeCloseRule(com.yunke.api.rpa.model.CommonInteractionRule p1)
    {
        this.beforeCloseRule = p1;
        return;
    }

    public final void setDanmuRule(com.yunke.api.rpa.model.KeywordRule p1)
    {
        this.danmuRule = p1;
        return;
    }

    public final void setDurationRule(com.yunke.api.rpa.model.CommonInteractionRule p1)
    {
        this.durationRule = p1;
        return;
    }

    public final void setEnterRule(com.yunke.api.rpa.model.CommonInteractionRule p1)
    {
        this.enterRule = p1;
        return;
    }

    public final void setFollowRule(com.yunke.api.rpa.model.CommonInteractionRule p1)
    {
        this.followRule = p1;
        return;
    }

    public final void setLikeRule(com.yunke.api.rpa.model.CommonInteractionRule p1)
    {
        this.likeRule = p1;
        return;
    }

    public final void setRemoteReply(boolean p1)
    {
        this.isRemoteReply = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.aiNumberPersonSwitch;
        int v1 = this.aiNumberPersonCommentTime;
        int v2 = this.aiNumberPersonLiveTime;
        String v3 = this.aiLanguage;
        com.yunke.api.rpa.model.KeywordRule v4 = this.danmuRule;
        com.yunke.api.rpa.model.CommonInteractionRule v5 = this.likeRule;
        com.yunke.api.rpa.model.CommonInteractionRule v6 = this.followRule;
        com.yunke.api.rpa.model.CommonInteractionRule v7 = this.enterRule;
        com.yunke.api.rpa.model.CommonInteractionRule v8 = this.durationRule;
        com.yunke.api.rpa.model.CommonInteractionRule v9 = this.beforeCloseRule;
        String v12_1 = this.isRemoteReply;
        StringBuilder v10_1 = new StringBuilder();
        v10_1.append("InteractionNewRule(aiNumberPersonSwitch=");
        v10_1.append(v0_0);
        v10_1.append(", aiNumberPersonCommentTime=");
        v10_1.append(v1);
        v10_1.append(", aiNumberPersonLiveTime=");
        v10_1.append(v2);
        v10_1.append(", aiLanguage=");
        v10_1.append(v3);
        v10_1.append(", danmuRule=");
        v10_1.append(v4);
        v10_1.append(", likeRule=");
        v10_1.append(v5);
        v10_1.append(", followRule=");
        v10_1.append(v6);
        v10_1.append(", enterRule=");
        v10_1.append(v7);
        v10_1.append(", durationRule=");
        v10_1.append(v8);
        v10_1.append(", beforeCloseRule=");
        v10_1.append(v9);
        v10_1.append(", isRemoteReply=");
        v10_1.append(v12_1);
        v10_1.append(")");
        return v10_1.toString();
    }

    public void writeToParcel(android.os.Parcel p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "out");
        p4.writeInt(this.aiNumberPersonSwitch);
        p4.writeInt(this.aiNumberPersonCommentTime);
        p4.writeInt(this.aiNumberPersonLiveTime);
        p4.writeString(this.aiLanguage);
        com.yunke.api.rpa.model.CommonInteractionRule v0_1 = this.danmuRule;
        if (v0_1 != null) {
            p4.writeInt(1);
            v0_1.writeToParcel(p4, p5);
        } else {
            p4.writeInt(0);
        }
        com.yunke.api.rpa.model.CommonInteractionRule v0_2 = this.likeRule;
        if (v0_2 != null) {
            p4.writeInt(1);
            v0_2.writeToParcel(p4, p5);
        } else {
            p4.writeInt(0);
        }
        com.yunke.api.rpa.model.CommonInteractionRule v0_4 = this.followRule;
        if (v0_4 != null) {
            p4.writeInt(1);
            v0_4.writeToParcel(p4, p5);
        } else {
            p4.writeInt(0);
        }
        com.yunke.api.rpa.model.CommonInteractionRule v0_5 = this.enterRule;
        if (v0_5 != null) {
            p4.writeInt(1);
            v0_5.writeToParcel(p4, p5);
        } else {
            p4.writeInt(0);
        }
        com.yunke.api.rpa.model.CommonInteractionRule v0_6 = this.durationRule;
        if (v0_6 != null) {
            p4.writeInt(1);
            v0_6.writeToParcel(p4, p5);
        } else {
            p4.writeInt(0);
        }
        com.yunke.api.rpa.model.CommonInteractionRule v0_7 = this.beforeCloseRule;
        if (v0_7 != null) {
            p4.writeInt(1);
            v0_7.writeToParcel(p4, p5);
        } else {
            p4.writeInt(0);
        }
        p4.writeInt(this.isRemoteReply);
        return;
    }
}
