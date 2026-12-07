package com.yunke.rpa.model;
public final class LivingData {
    private final Long audienceCount;
    private final Integer commentCount;
    private final Integer commenterCount;
    private final Integer followCount;
    private final Integer hitCommentCount;
    private final Integer hitCommenterCount;
    private final Integer isAnonymous;
    private final Integer likeCount;
    private final Long liveDuration;
    private final long onlineCount;
    private final String taskId;

    public LivingData(String p2, Long p3, Long p4, Integer p5, Integer p6, Integer p7, Integer p8, Integer p9, Integer p10, Integer p11, long p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskId");
        this.taskId = p2;
        this.liveDuration = p3;
        this.audienceCount = p4;
        this.commenterCount = p5;
        this.commentCount = p6;
        this.hitCommenterCount = p7;
        this.hitCommentCount = p8;
        this.likeCount = p9;
        this.followCount = p10;
        this.isAnonymous = p11;
        this.onlineCount = p12;
        return;
    }

    public static synthetic com.yunke.rpa.model.LivingData copy$default(com.yunke.rpa.model.LivingData p0, String p1, Long p2, Long p3, Integer p4, Integer p5, Integer p6, Integer p7, Integer p8, Integer p9, Integer p10, long p11, int p13, Object p14)
    {
        if ((p13 & 1) != 0) {
            p1 = p0.taskId;
        }
        if ((p13 & 2) != 0) {
            p2 = p0.liveDuration;
        }
        if ((p13 & 4) != 0) {
            p3 = p0.audienceCount;
        }
        if ((p13 & 8) != 0) {
            p4 = p0.commenterCount;
        }
        if ((p13 & 16) != 0) {
            p5 = p0.commentCount;
        }
        if ((p13 & 32) != 0) {
            p6 = p0.hitCommenterCount;
        }
        if ((p13 & 64) != 0) {
            p7 = p0.hitCommentCount;
        }
        if ((p13 & 128) != 0) {
            p8 = p0.likeCount;
        }
        if ((p13 & 256) != 0) {
            p9 = p0.followCount;
        }
        if ((p13 & 512) != 0) {
            p10 = p0.isAnonymous;
        }
        if ((p13 & 1024) != 0) {
            p11 = p0.onlineCount;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public final String component1()
    {
        return this.taskId;
    }

    public final Integer component10()
    {
        return this.isAnonymous;
    }

    public final long component11()
    {
        return this.onlineCount;
    }

    public final Long component2()
    {
        return this.liveDuration;
    }

    public final Long component3()
    {
        return this.audienceCount;
    }

    public final Integer component4()
    {
        return this.commenterCount;
    }

    public final Integer component5()
    {
        return this.commentCount;
    }

    public final Integer component6()
    {
        return this.hitCommenterCount;
    }

    public final Integer component7()
    {
        return this.hitCommentCount;
    }

    public final Integer component8()
    {
        return this.likeCount;
    }

    public final Integer component9()
    {
        return this.followCount;
    }

    public final com.yunke.rpa.model.LivingData copy(String p14, Long p15, Long p16, Integer p17, Integer p18, Integer p19, Integer p20, Integer p21, Integer p22, Integer p23, long p24)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "taskId");
        return new com.yunke.rpa.model.LivingData(p14, p15, p16, p17, p18, p19, p20, p21, p22, p23, p24);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            long v1_8;
            if (p8 == null) {
                v1_8 = 0;
            } else {
                v1_8 = p8.getClass();
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.rpa.model.LivingData, v1_8)) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(p8, "null cannot be cast to non-null type com.yunke.rpa.model.LivingData");
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskId, ((com.yunke.rpa.model.LivingData) p8).taskId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.audienceCount, ((com.yunke.rpa.model.LivingData) p8).audienceCount)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.commenterCount, ((com.yunke.rpa.model.LivingData) p8).commenterCount)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.commentCount, ((com.yunke.rpa.model.LivingData) p8).commentCount)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.hitCommenterCount, ((com.yunke.rpa.model.LivingData) p8).hitCommenterCount)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.hitCommentCount, ((com.yunke.rpa.model.LivingData) p8).hitCommentCount)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.likeCount, ((com.yunke.rpa.model.LivingData) p8).likeCount)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.followCount, ((com.yunke.rpa.model.LivingData) p8).followCount)) {
                                                if (this.onlineCount == ((com.yunke.rpa.model.LivingData) p8).onlineCount) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.isAnonymous, ((com.yunke.rpa.model.LivingData) p8).isAnonymous)) {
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
            return 1;
        }
    }

    public final Long getAudienceCount()
    {
        return this.audienceCount;
    }

    public final Integer getCommentCount()
    {
        return this.commentCount;
    }

    public final Integer getCommenterCount()
    {
        return this.commenterCount;
    }

    public final Integer getFollowCount()
    {
        return this.followCount;
    }

    public final Integer getHitCommentCount()
    {
        return this.hitCommentCount;
    }

    public final Integer getHitCommenterCount()
    {
        return this.hitCommenterCount;
    }

    public final Integer getLikeCount()
    {
        return this.likeCount;
    }

    public final Long getLiveDuration()
    {
        return this.liveDuration;
    }

    public final long getOnlineCount()
    {
        return this.onlineCount;
    }

    public final String getTaskId()
    {
        return this.taskId;
    }

    public int hashCode()
    {
        int v2_0;
        int v0_11 = (this.taskId.hashCode() * 31);
        int v2_12 = this.audienceCount;
        int v3 = 0;
        if (v2_12 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_12.hashCode();
        }
        int v2_2;
        int v0_2 = ((v0_11 + v2_0) * 31);
        int v2_1 = this.commenterCount;
        if (v2_1 == 0) {
            v2_2 = 0;
        } else {
            v2_2 = v2_1.intValue();
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.commentCount;
        if (v2_3 == 0) {
            v2_4 = 0;
        } else {
            v2_4 = v2_3.intValue();
        }
        int v2_6;
        int v0_7 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.hitCommenterCount;
        if (v2_5 == 0) {
            v2_6 = 0;
        } else {
            v2_6 = v2_5.intValue();
        }
        int v2_8;
        int v0_9 = ((v0_7 + v2_6) * 31);
        int v2_7 = this.hitCommentCount;
        if (v2_7 == 0) {
            v2_8 = 0;
        } else {
            v2_8 = v2_7.intValue();
        }
        int v2_10;
        int v0_12 = ((v0_9 + v2_8) * 31);
        int v2_9 = this.likeCount;
        if (v2_9 == 0) {
            v2_10 = 0;
        } else {
            v2_10 = v2_9.intValue();
        }
        int v2_13;
        int v0_14 = ((v0_12 + v2_10) * 31);
        int v2_11 = this.followCount;
        if (v2_11 == 0) {
            v2_13 = 0;
        } else {
            v2_13 = v2_11.intValue();
        }
        int v0_17 = com.yunke.live.business.avsync.j.a(this.onlineCount, ((v0_14 + v2_13) * 31), 31);
        Integer v6_1 = this.isAnonymous;
        if (v6_1 != null) {
            v3 = v6_1.intValue();
        }
        return (v0_17 + v3);
    }

    public final Integer isAnonymous()
    {
        return this.isAnonymous;
    }

    public String toString()
    {
        String v0_0 = this.taskId;
        Long v1 = this.liveDuration;
        Long v2 = this.audienceCount;
        Integer v3 = this.commenterCount;
        Integer v4 = this.commentCount;
        Integer v5 = this.hitCommenterCount;
        Integer v6 = this.hitCommentCount;
        Integer v7 = this.likeCount;
        Integer v8 = this.followCount;
        Integer v9 = this.isAnonymous;
        long v10 = this.onlineCount;
        String v13_1 = new StringBuilder;
        v13_1();
        v13_1.append("LivingData(taskId=");
        v13_1.append(v0_0);
        v13_1.append(", liveDuration=");
        v13_1.append(v1);
        v13_1.append(", audienceCount=");
        v13_1.append(v2);
        v13_1.append(", commenterCount=");
        v13_1.append(v3);
        v13_1.append(", commentCount=");
        v13_1.append(v4);
        v13_1.append(", hitCommenterCount=");
        v13_1.append(v5);
        v13_1.append(", hitCommentCount=");
        v13_1.append(v6);
        v13_1.append(", likeCount=");
        v13_1.append(v7);
        v13_1.append(", followCount=");
        v13_1.append(v8);
        v13_1.append(", isAnonymous=");
        v13_1.append(v9);
        v13_1.append(", onlineCount=");
        v13_1.append(v10);
        v13_1.append(")");
        return v13_1.toString();
    }
}
