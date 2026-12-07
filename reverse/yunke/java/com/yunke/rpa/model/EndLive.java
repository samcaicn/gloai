package com.yunke.rpa.model;
public final class EndLive {
    private final String audienceCount;
    private final String dealMoney;
    private final String dealOrderCount;
    private final String followCount;
    private final String giftGivers;
    private final String likeCount;
    private final String taskId;
    private final String viewDuration;
    private final String virtualGifts;

    public EndLive(String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskId");
        this.taskId = p2;
        this.followCount = p3;
        this.viewDuration = p4;
        this.giftGivers = p5;
        this.virtualGifts = p6;
        this.audienceCount = p7;
        this.likeCount = p8;
        this.dealOrderCount = p9;
        this.dealMoney = p10;
        return;
    }

    public synthetic EndLive(String p12, String p13, String p14, String p15, String p16, String p17, String p18, String p19, String p20, int p21, kotlin.jvm.internal.DefaultConstructorMarker p22)
    {
        String v10;
        if ((p21 & 256) == 0) {
            v10 = p20;
        } else {
            v10 = 0;
        }
        this(p12, p13, p14, p15, p16, p17, p18, p19, v10);
        return;
    }

    public static synthetic com.yunke.rpa.model.EndLive copy$default(com.yunke.rpa.model.EndLive p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.taskId;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.followCount;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.viewDuration;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.giftGivers;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.virtualGifts;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.audienceCount;
        }
        if ((p10 & 64) != 0) {
            p7 = p0.likeCount;
        }
        if ((p10 & 128) != 0) {
            p8 = p0.dealOrderCount;
        }
        if ((p10 & 256) != 0) {
            p9 = p0.dealMoney;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public final String component1()
    {
        return this.taskId;
    }

    public final String component2()
    {
        return this.followCount;
    }

    public final String component3()
    {
        return this.viewDuration;
    }

    public final String component4()
    {
        return this.giftGivers;
    }

    public final String component5()
    {
        return this.virtualGifts;
    }

    public final String component6()
    {
        return this.audienceCount;
    }

    public final String component7()
    {
        return this.likeCount;
    }

    public final String component8()
    {
        return this.dealOrderCount;
    }

    public final String component9()
    {
        return this.dealMoney;
    }

    public final com.yunke.rpa.model.EndLive copy(String p11, String p12, String p13, String p14, String p15, String p16, String p17, String p18, String p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "taskId");
        return new com.yunke.rpa.model.EndLive(p11, p12, p13, p14, p15, p16, p17, p18, p19);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.rpa.model.EndLive)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskId, ((com.yunke.rpa.model.EndLive) p5).taskId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.followCount, ((com.yunke.rpa.model.EndLive) p5).followCount)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.viewDuration, ((com.yunke.rpa.model.EndLive) p5).viewDuration)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.giftGivers, ((com.yunke.rpa.model.EndLive) p5).giftGivers)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.virtualGifts, ((com.yunke.rpa.model.EndLive) p5).virtualGifts)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.audienceCount, ((com.yunke.rpa.model.EndLive) p5).audienceCount)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.likeCount, ((com.yunke.rpa.model.EndLive) p5).likeCount)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.dealOrderCount, ((com.yunke.rpa.model.EndLive) p5).dealOrderCount)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.dealMoney, ((com.yunke.rpa.model.EndLive) p5).dealMoney)) {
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

    public final String getAudienceCount()
    {
        return this.audienceCount;
    }

    public final String getDealMoney()
    {
        return this.dealMoney;
    }

    public final String getDealOrderCount()
    {
        return this.dealOrderCount;
    }

    public final String getFollowCount()
    {
        return this.followCount;
    }

    public final String getGiftGivers()
    {
        return this.giftGivers;
    }

    public final String getLikeCount()
    {
        return this.likeCount;
    }

    public final String getTaskId()
    {
        return this.taskId;
    }

    public final String getViewDuration()
    {
        return this.viewDuration;
    }

    public final String getVirtualGifts()
    {
        return this.virtualGifts;
    }

    public int hashCode()
    {
        int v1_13;
        int v0_8 = (this.taskId.hashCode() * 31);
        int v1_8 = this.followCount;
        int v2 = 0;
        if (v1_8 != 0) {
            v1_13 = v1_8.hashCode();
        } else {
            v1_13 = 0;
        }
        int v1_1;
        int v0_2 = ((v0_8 + v1_13) * 31);
        int v1_0 = this.viewDuration;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        int v1_3;
        int v0_4 = ((v0_2 + v1_1) * 31);
        int v1_2 = this.giftGivers;
        if (v1_2 != 0) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        int v1_5;
        int v0_7 = ((v0_4 + v1_3) * 31);
        int v1_4 = this.virtualGifts;
        if (v1_4 != 0) {
            v1_5 = v1_4.hashCode();
        } else {
            v1_5 = 0;
        }
        int v1_7;
        int v0_10 = ((v0_7 + v1_5) * 31);
        int v1_6 = this.audienceCount;
        if (v1_6 != 0) {
            v1_7 = v1_6.hashCode();
        } else {
            v1_7 = 0;
        }
        int v1_10;
        int v0_12 = ((v0_10 + v1_7) * 31);
        int v1_9 = this.likeCount;
        if (v1_9 != 0) {
            v1_10 = v1_9.hashCode();
        } else {
            v1_10 = 0;
        }
        int v1_12;
        int v0_14 = ((v0_12 + v1_10) * 31);
        int v1_11 = this.dealOrderCount;
        if (v1_11 != 0) {
            v1_12 = v1_11.hashCode();
        } else {
            v1_12 = 0;
        }
        int v0_16 = ((v0_14 + v1_12) * 31);
        String v3_1 = this.dealMoney;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_16 + v2);
    }

    public String toString()
    {
        String v0_0 = this.taskId;
        String v1 = this.followCount;
        String v2 = this.viewDuration;
        String v3 = this.giftGivers;
        String v4 = this.virtualGifts;
        String v5 = this.audienceCount;
        String v6 = this.likeCount;
        String v7 = this.dealOrderCount;
        String v10_3 = this.dealMoney;
        StringBuilder v8_0 = new StringBuilder();
        v8_0.append("EndLive(taskId=");
        v8_0.append(v0_0);
        v8_0.append(", followCount=");
        v8_0.append(v1);
        v8_0.append(", viewDuration=");
        v8_0.append(v2);
        v8_0.append(", giftGivers=");
        v8_0.append(v3);
        v8_0.append(", virtualGifts=");
        v8_0.append(v4);
        v8_0.append(", audienceCount=");
        v8_0.append(v5);
        v8_0.append(", likeCount=");
        v8_0.append(v6);
        v8_0.append(", dealOrderCount=");
        v8_0.append(v7);
        v8_0.append(", dealMoney=");
        v8_0.append(v10_3);
        v8_0.append(")");
        return v8_0.toString();
    }
}
