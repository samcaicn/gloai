package com.yunke.home.model.vo;
public final class NewInteractiveStrategyVO {
    private String aiLanguage;
    private int aiNumberPersonCommentTime;
    private int aiNumberPersonLiveTime;
    private boolean aiNumberPersonSwitch;
    private boolean liveTimerInteractiveSwitch;
    private int liveTimerInteractiveTime;
    private int liveTimerMultiType;

    public NewInteractiveStrategyVO()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public NewInteractiveStrategyVO(boolean p2, int p3, int p4, boolean p5, int p6, int p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "aiLanguage");
        this.liveTimerInteractiveSwitch = p2;
        this.liveTimerMultiType = p3;
        this.liveTimerInteractiveTime = p4;
        this.aiNumberPersonSwitch = p5;
        this.aiNumberPersonCommentTime = p6;
        this.aiNumberPersonLiveTime = p7;
        this.aiLanguage = p8;
        return;
    }

    public synthetic NewInteractiveStrategyVO(boolean p2, int p3, int p4, boolean p5, int p6, int p7, String p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 1) != 0) {
            p2 = 1;
        }
        if ((p9 & 2) != 0) {
            p3 = 0;
        }
        if ((p9 & 4) != 0) {
            p4 = 5;
        }
        if ((p9 & 8) != 0) {
            p5 = 0;
        }
        if ((p9 & 16) != 0) {
            p6 = -1;
        }
        if ((p9 & 32) != 0) {
            p7 = -1;
        }
        if ((p9 & 64) != 0) {
            p8 = "中文";
        }
        this(p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public static synthetic com.yunke.home.model.vo.NewInteractiveStrategyVO copy$default(com.yunke.home.model.vo.NewInteractiveStrategyVO p0, boolean p1, int p2, int p3, boolean p4, int p5, int p6, String p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.liveTimerInteractiveSwitch;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.liveTimerMultiType;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.liveTimerInteractiveTime;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.aiNumberPersonSwitch;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.aiNumberPersonCommentTime;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.aiNumberPersonLiveTime;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.aiLanguage;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final boolean component1()
    {
        return this.liveTimerInteractiveSwitch;
    }

    public final int component2()
    {
        return this.liveTimerMultiType;
    }

    public final int component3()
    {
        return this.liveTimerInteractiveTime;
    }

    public final boolean component4()
    {
        return this.aiNumberPersonSwitch;
    }

    public final int component5()
    {
        return this.aiNumberPersonCommentTime;
    }

    public final int component6()
    {
        return this.aiNumberPersonLiveTime;
    }

    public final String component7()
    {
        return this.aiLanguage;
    }

    public final com.yunke.home.model.vo.NewInteractiveStrategyVO copy(boolean p9, int p10, int p11, boolean p12, int p13, int p14, String p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "aiLanguage");
        return new com.yunke.home.model.vo.NewInteractiveStrategyVO(p9, p10, p11, p12, p13, p14, p15);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.NewInteractiveStrategyVO)) {
                if (this.liveTimerInteractiveSwitch == ((com.yunke.home.model.vo.NewInteractiveStrategyVO) p5).liveTimerInteractiveSwitch) {
                    if (this.liveTimerMultiType == ((com.yunke.home.model.vo.NewInteractiveStrategyVO) p5).liveTimerMultiType) {
                        if (this.liveTimerInteractiveTime == ((com.yunke.home.model.vo.NewInteractiveStrategyVO) p5).liveTimerInteractiveTime) {
                            if (this.aiNumberPersonSwitch == ((com.yunke.home.model.vo.NewInteractiveStrategyVO) p5).aiNumberPersonSwitch) {
                                if (this.aiNumberPersonCommentTime == ((com.yunke.home.model.vo.NewInteractiveStrategyVO) p5).aiNumberPersonCommentTime) {
                                    if (this.aiNumberPersonLiveTime == ((com.yunke.home.model.vo.NewInteractiveStrategyVO) p5).aiNumberPersonLiveTime) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.aiLanguage, ((com.yunke.home.model.vo.NewInteractiveStrategyVO) p5).aiLanguage)) {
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

    public final boolean getLiveTimerInteractiveSwitch()
    {
        return this.liveTimerInteractiveSwitch;
    }

    public final int getLiveTimerInteractiveTime()
    {
        return this.liveTimerInteractiveTime;
    }

    public final int getLiveTimerMultiType()
    {
        return this.liveTimerMultiType;
    }

    public int hashCode()
    {
        return ((((((((((((Boolean.hashCode(this.liveTimerInteractiveSwitch) * 31) + Integer.hashCode(this.liveTimerMultiType)) * 31) + Integer.hashCode(this.liveTimerInteractiveTime)) * 31) + Boolean.hashCode(this.aiNumberPersonSwitch)) * 31) + Integer.hashCode(this.aiNumberPersonCommentTime)) * 31) + Integer.hashCode(this.aiNumberPersonLiveTime)) * 31) + this.aiLanguage.hashCode());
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

    public final void setLiveTimerInteractiveSwitch(boolean p1)
    {
        this.liveTimerInteractiveSwitch = p1;
        return;
    }

    public final void setLiveTimerInteractiveTime(int p1)
    {
        this.liveTimerInteractiveTime = p1;
        return;
    }

    public final void setLiveTimerMultiType(int p1)
    {
        this.liveTimerMultiType = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.liveTimerInteractiveSwitch;
        int v1 = this.liveTimerMultiType;
        int v2 = this.liveTimerInteractiveTime;
        boolean v3 = this.aiNumberPersonSwitch;
        int v4 = this.aiNumberPersonCommentTime;
        int v5 = this.aiNumberPersonLiveTime;
        String v8_3 = this.aiLanguage;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("NewInteractiveStrategyVO(liveTimerInteractiveSwitch=");
        v6_1.append(v0_0);
        v6_1.append(", liveTimerMultiType=");
        v6_1.append(v1);
        v6_1.append(", liveTimerInteractiveTime=");
        v6_1.append(v2);
        v6_1.append(", aiNumberPersonSwitch=");
        v6_1.append(v3);
        v6_1.append(", aiNumberPersonCommentTime=");
        v6_1.append(v4);
        v6_1.append(", aiNumberPersonLiveTime=");
        v6_1.append(v5);
        v6_1.append(", aiLanguage=");
        v6_1.append(v8_3);
        v6_1.append(")");
        return v6_1.toString();
    }
}
