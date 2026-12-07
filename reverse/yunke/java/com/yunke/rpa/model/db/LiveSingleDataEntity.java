package com.yunke.rpa.model.db;
public final class LiveSingleDataEntity {
    private String anchorName;
    private String audienceCount;
    private String averageStayTime;
    private String commentCount;
    private String commentRate;
    private String enterRoomRate;
    private String estimatedIncome;
    private String exposureCount;
    private String followCount;
    private String giftGivers;
    private boolean isUpload;
    private String likeCount;
    private String likeRate;
    private String liveDuration;
    private java.util.Date recordTime;
    private String startTime;
    private final long taskId;
    private String virtualGifts;

    public LiveSingleDataEntity(long p3, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, String p13, String p14, String p15, String p16, String p17, String p18, String p19, boolean p20, java.util.Date p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "recordTime");
        this.taskId = p3;
        this.anchorName = p5;
        this.startTime = p6;
        this.liveDuration = p7;
        this.virtualGifts = p8;
        this.giftGivers = p9;
        this.estimatedIncome = p10;
        this.exposureCount = p11;
        this.audienceCount = p12;
        this.enterRoomRate = p13;
        this.commentCount = p14;
        this.commentRate = p15;
        this.likeCount = p16;
        this.likeRate = p17;
        this.averageStayTime = p18;
        this.followCount = p19;
        this.isUpload = p20;
        this.recordTime = p21;
        return;
    }

    public synthetic LiveSingleDataEntity(long p24, String p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, String p34, String p35, String p36, String p37, String p38, String p39, String p40, boolean p41, java.util.Date p42, int p43, kotlin.jvm.internal.DefaultConstructorMarker p44)
    {
        String v6;
        if ((p43 & 2) == 0) {
            v6 = p26;
        } else {
            v6 = 0;
        }
        String v7;
        if ((p43 & 4) == 0) {
            v7 = p27;
        } else {
            v7 = 0;
        }
        String v8;
        if ((p43 & 8) == 0) {
            v8 = p28;
        } else {
            v8 = 0;
        }
        String v9;
        if ((p43 & 16) == 0) {
            v9 = p29;
        } else {
            v9 = 0;
        }
        String v10;
        if ((p43 & 32) == 0) {
            v10 = p30;
        } else {
            v10 = 0;
        }
        String v11;
        if ((p43 & 64) == 0) {
            v11 = p31;
        } else {
            v11 = 0;
        }
        String v12;
        if ((p43 & 128) == 0) {
            v12 = p32;
        } else {
            v12 = 0;
        }
        String v13;
        if ((p43 & 256) == 0) {
            v13 = p33;
        } else {
            v13 = 0;
        }
        String v14;
        if ((p43 & 512) == 0) {
            v14 = p34;
        } else {
            v14 = 0;
        }
        String v15;
        if ((p43 & 1024) == 0) {
            v15 = p35;
        } else {
            v15 = 0;
        }
        String v16;
        if ((p43 & 2048) == 0) {
            v16 = p36;
        } else {
            v16 = 0;
        }
        String v17;
        if ((p43 & 4096) == 0) {
            v17 = p37;
        } else {
            v17 = 0;
        }
        String v18;
        if ((p43 & 8192) == 0) {
            v18 = p38;
        } else {
            v18 = 0;
        }
        String v19;
        if ((p43 & 16384) == 0) {
            v19 = p39;
        } else {
            v19 = 0;
        }
        String v20;
        if ((32768 & p43) == 0) {
            v20 = p40;
        } else {
            v20 = 0;
        }
        boolean v21;
        if ((65536 & p43) == 0) {
            v21 = p41;
        } else {
            v21 = 0;
        }
        java.util.Date v22;
        if ((p43 & 131072) == 0) {
            v22 = p42;
        } else {
            v22 = new java.util.Date();
        }
        this(p24, v6, v7, v8, v9, v10, v11, v12, v13, v14, v15, v16, v17, v18, v19, v20, v21, v22);
        return;
    }

    public static synthetic com.yunke.rpa.model.db.LiveSingleDataEntity copy$default(com.yunke.rpa.model.db.LiveSingleDataEntity p19, long p20, String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, String p34, String p35, String p36, boolean p37, java.util.Date p38, int p39, Object p40)
    {
        String v2_1;
        if ((p39 & 1) == 0) {
            v2_1 = p20;
        } else {
            v2_1 = p19.taskId;
        }
        String v4_1;
        if ((p39 & 2) == 0) {
            v4_1 = p22;
        } else {
            v4_1 = p19.anchorName;
        }
        String v5_1;
        if ((p39 & 4) == 0) {
            v5_1 = p23;
        } else {
            v5_1 = p19.startTime;
        }
        String v6_1;
        if ((p39 & 8) == 0) {
            v6_1 = p24;
        } else {
            v6_1 = p19.liveDuration;
        }
        String v7_1;
        if ((p39 & 16) == 0) {
            v7_1 = p25;
        } else {
            v7_1 = p19.virtualGifts;
        }
        String v8_1;
        if ((p39 & 32) == 0) {
            v8_1 = p26;
        } else {
            v8_1 = p19.giftGivers;
        }
        String v9_1;
        if ((p39 & 64) == 0) {
            v9_1 = p27;
        } else {
            v9_1 = p19.estimatedIncome;
        }
        String v10_1;
        if ((p39 & 128) == 0) {
            v10_1 = p28;
        } else {
            v10_1 = p19.exposureCount;
        }
        String v11_1;
        if ((p39 & 256) == 0) {
            v11_1 = p29;
        } else {
            v11_1 = p19.audienceCount;
        }
        String v12_1;
        if ((p39 & 512) == 0) {
            v12_1 = p30;
        } else {
            v12_1 = p19.enterRoomRate;
        }
        String v13_1;
        if ((p39 & 1024) == 0) {
            v13_1 = p31;
        } else {
            v13_1 = p19.commentCount;
        }
        String v14_1;
        if ((p39 & 2048) == 0) {
            v14_1 = p32;
        } else {
            v14_1 = p19.commentRate;
        }
        String v15_1;
        if ((p39 & 4096) == 0) {
            v15_1 = p33;
        } else {
            v15_1 = p19.likeCount;
        }
        String v2_3;
        if ((p39 & 8192) == 0) {
            v2_3 = p34;
        } else {
            v2_3 = p19.likeRate;
        }
        String v3_1;
        if ((p39 & 16384) == 0) {
            v3_1 = p35;
        } else {
            v3_1 = p19.averageStayTime;
        }
        java.util.Date v1_1;
        if ((p39 & 32768) == 0) {
            v1_1 = p36;
        } else {
            v1_1 = p19.followCount;
        }
        java.util.Date v1_2;
        if ((p39 & 65536) == 0) {
            v1_2 = p37;
        } else {
            v1_2 = p19.isUpload;
        }
        boolean v39_1;
        java.util.Date v38_1;
        if ((p39 & 131072) == 0) {
            v39_1 = p38;
            v38_1 = v1_2;
        } else {
            v38_1 = v1_2;
            v39_1 = p19.recordTime;
        }
        return p19.copy(v2_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v3_1, v1_1, v38_1, v39_1);
    }

    public final long component1()
    {
        return this.taskId;
    }

    public final String component10()
    {
        return this.enterRoomRate;
    }

    public final String component11()
    {
        return this.commentCount;
    }

    public final String component12()
    {
        return this.commentRate;
    }

    public final String component13()
    {
        return this.likeCount;
    }

    public final String component14()
    {
        return this.likeRate;
    }

    public final String component15()
    {
        return this.averageStayTime;
    }

    public final String component16()
    {
        return this.followCount;
    }

    public final boolean component17()
    {
        return this.isUpload;
    }

    public final java.util.Date component18()
    {
        return this.recordTime;
    }

    public final String component2()
    {
        return this.anchorName;
    }

    public final String component3()
    {
        return this.startTime;
    }

    public final String component4()
    {
        return this.liveDuration;
    }

    public final String component5()
    {
        return this.virtualGifts;
    }

    public final String component6()
    {
        return this.giftGivers;
    }

    public final String component7()
    {
        return this.estimatedIncome;
    }

    public final String component8()
    {
        return this.exposureCount;
    }

    public final String component9()
    {
        return this.audienceCount;
    }

    public final com.yunke.rpa.model.db.LiveSingleDataEntity copy(long p22, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, String p34, String p35, String p36, String p37, String p38, boolean p39, java.util.Date p40)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p40, "recordTime");
        return new com.yunke.rpa.model.db.LiveSingleDataEntity(p22, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.rpa.model.db.LiveSingleDataEntity)) {
                if (this.taskId == ((com.yunke.rpa.model.db.LiveSingleDataEntity) p8).taskId) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.anchorName, ((com.yunke.rpa.model.db.LiveSingleDataEntity) p8).anchorName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.startTime, ((com.yunke.rpa.model.db.LiveSingleDataEntity) p8).startTime)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.liveDuration, ((com.yunke.rpa.model.db.LiveSingleDataEntity) p8).liveDuration)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.virtualGifts, ((com.yunke.rpa.model.db.LiveSingleDataEntity) p8).virtualGifts)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.giftGivers, ((com.yunke.rpa.model.db.LiveSingleDataEntity) p8).giftGivers)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.estimatedIncome, ((com.yunke.rpa.model.db.LiveSingleDataEntity) p8).estimatedIncome)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.exposureCount, ((com.yunke.rpa.model.db.LiveSingleDataEntity) p8).exposureCount)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.audienceCount, ((com.yunke.rpa.model.db.LiveSingleDataEntity) p8).audienceCount)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.enterRoomRate, ((com.yunke.rpa.model.db.LiveSingleDataEntity) p8).enterRoomRate)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.commentCount, ((com.yunke.rpa.model.db.LiveSingleDataEntity) p8).commentCount)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.commentRate, ((com.yunke.rpa.model.db.LiveSingleDataEntity) p8).commentRate)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.likeCount, ((com.yunke.rpa.model.db.LiveSingleDataEntity) p8).likeCount)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.likeRate, ((com.yunke.rpa.model.db.LiveSingleDataEntity) p8).likeRate)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.averageStayTime, ((com.yunke.rpa.model.db.LiveSingleDataEntity) p8).averageStayTime)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.followCount, ((com.yunke.rpa.model.db.LiveSingleDataEntity) p8).followCount)) {
                                                                                if (this.isUpload == ((com.yunke.rpa.model.db.LiveSingleDataEntity) p8).isUpload) {
                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.recordTime, ((com.yunke.rpa.model.db.LiveSingleDataEntity) p8).recordTime)) {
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

    public final String getAnchorName()
    {
        return this.anchorName;
    }

    public final String getAudienceCount()
    {
        return this.audienceCount;
    }

    public final String getAverageStayTime()
    {
        return this.averageStayTime;
    }

    public final String getCommentCount()
    {
        return this.commentCount;
    }

    public final String getCommentRate()
    {
        return this.commentRate;
    }

    public final String getEnterRoomRate()
    {
        return this.enterRoomRate;
    }

    public final String getEstimatedIncome()
    {
        return this.estimatedIncome;
    }

    public final String getExposureCount()
    {
        return this.exposureCount;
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

    public final String getLikeRate()
    {
        return this.likeRate;
    }

    public final String getLiveDuration()
    {
        return this.liveDuration;
    }

    public final java.util.Date getRecordTime()
    {
        return this.recordTime;
    }

    public final String getStartTime()
    {
        return this.startTime;
    }

    public final long getTaskId()
    {
        return this.taskId;
    }

    public final String getVirtualGifts()
    {
        return this.virtualGifts;
    }

    public int hashCode()
    {
        int v1_27;
        int v0_12 = (Long.hashCode(this.taskId) * 31);
        int v1_14 = this.anchorName;
        int v2 = 0;
        if (v1_14 != 0) {
            v1_27 = v1_14.hashCode();
        } else {
            v1_27 = 0;
        }
        int v1_7;
        int v0_6 = ((v0_12 + v1_27) * 31);
        int v1_6 = this.startTime;
        if (v1_6 != 0) {
            v1_7 = v1_6.hashCode();
        } else {
            v1_7 = 0;
        }
        int v1_9;
        int v0_8 = ((v0_6 + v1_7) * 31);
        int v1_8 = this.liveDuration;
        if (v1_8 != 0) {
            v1_9 = v1_8.hashCode();
        } else {
            v1_9 = 0;
        }
        int v1_11;
        int v0_11 = ((v0_8 + v1_9) * 31);
        int v1_10 = this.virtualGifts;
        if (v1_10 != 0) {
            v1_11 = v1_10.hashCode();
        } else {
            v1_11 = 0;
        }
        int v1_13;
        int v0_14 = ((v0_11 + v1_11) * 31);
        int v1_12 = this.giftGivers;
        if (v1_12 != 0) {
            v1_13 = v1_12.hashCode();
        } else {
            v1_13 = 0;
        }
        int v1_16;
        int v0_16 = ((v0_14 + v1_13) * 31);
        int v1_15 = this.estimatedIncome;
        if (v1_15 != 0) {
            v1_16 = v1_15.hashCode();
        } else {
            v1_16 = 0;
        }
        int v1_18;
        int v0_18 = ((v0_16 + v1_16) * 31);
        int v1_17 = this.exposureCount;
        if (v1_17 != 0) {
            v1_18 = v1_17.hashCode();
        } else {
            v1_18 = 0;
        }
        int v1_20;
        int v0_20 = ((v0_18 + v1_18) * 31);
        int v1_19 = this.audienceCount;
        if (v1_19 != 0) {
            v1_20 = v1_19.hashCode();
        } else {
            v1_20 = 0;
        }
        int v1_22;
        int v0_22 = ((v0_20 + v1_20) * 31);
        int v1_21 = this.enterRoomRate;
        if (v1_21 != 0) {
            v1_22 = v1_21.hashCode();
        } else {
            v1_22 = 0;
        }
        int v1_24;
        int v0_24 = ((v0_22 + v1_22) * 31);
        int v1_23 = this.commentCount;
        if (v1_23 != 0) {
            v1_24 = v1_23.hashCode();
        } else {
            v1_24 = 0;
        }
        int v1_26;
        int v0_26 = ((v0_24 + v1_24) * 31);
        int v1_25 = this.commentRate;
        if (v1_25 != 0) {
            v1_26 = v1_25.hashCode();
        } else {
            v1_26 = 0;
        }
        int v1_29;
        int v0_28 = ((v0_26 + v1_26) * 31);
        int v1_28 = this.likeCount;
        if (v1_28 != 0) {
            v1_29 = v1_28.hashCode();
        } else {
            v1_29 = 0;
        }
        int v1_31;
        int v0_30 = ((v0_28 + v1_29) * 31);
        int v1_30 = this.likeRate;
        if (v1_30 != 0) {
            v1_31 = v1_30.hashCode();
        } else {
            v1_31 = 0;
        }
        int v1_0;
        int v0_32 = ((v0_30 + v1_31) * 31);
        int v1_32 = this.averageStayTime;
        if (v1_32 != 0) {
            v1_0 = v1_32.hashCode();
        } else {
            v1_0 = 0;
        }
        int v0_3 = ((v0_32 + v1_0) * 31);
        int v1_1 = this.followCount;
        if (v1_1 != 0) {
            v2 = v1_1.hashCode();
        }
        return (this.recordTime.hashCode() + ((Boolean.hashCode(this.isUpload) + ((v0_3 + v2) * 31)) * 31));
    }

    public final boolean isUpload()
    {
        return this.isUpload;
    }

    public final void setAnchorName(String p1)
    {
        this.anchorName = p1;
        return;
    }

    public final void setAudienceCount(String p1)
    {
        this.audienceCount = p1;
        return;
    }

    public final void setAverageStayTime(String p1)
    {
        this.averageStayTime = p1;
        return;
    }

    public final void setCommentCount(String p1)
    {
        this.commentCount = p1;
        return;
    }

    public final void setCommentRate(String p1)
    {
        this.commentRate = p1;
        return;
    }

    public final void setEnterRoomRate(String p1)
    {
        this.enterRoomRate = p1;
        return;
    }

    public final void setEstimatedIncome(String p1)
    {
        this.estimatedIncome = p1;
        return;
    }

    public final void setExposureCount(String p1)
    {
        this.exposureCount = p1;
        return;
    }

    public final void setFollowCount(String p1)
    {
        this.followCount = p1;
        return;
    }

    public final void setGiftGivers(String p1)
    {
        this.giftGivers = p1;
        return;
    }

    public final void setLikeCount(String p1)
    {
        this.likeCount = p1;
        return;
    }

    public final void setLikeRate(String p1)
    {
        this.likeRate = p1;
        return;
    }

    public final void setLiveDuration(String p1)
    {
        this.liveDuration = p1;
        return;
    }

    public final void setRecordTime(java.util.Date p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.recordTime = p2;
        return;
    }

    public final void setStartTime(String p1)
    {
        this.startTime = p1;
        return;
    }

    public final void setUpload(boolean p1)
    {
        this.isUpload = p1;
        return;
    }

    public final void setVirtualGifts(String p1)
    {
        this.virtualGifts = p1;
        return;
    }

    public String toString()
    {
        String v1_0 = this.taskId;
        String v3 = this.anchorName;
        String v4 = this.startTime;
        String v5 = this.liveDuration;
        String v6 = this.virtualGifts;
        String v7 = this.giftGivers;
        String v8 = this.estimatedIncome;
        String v9 = this.exposureCount;
        String v10 = this.audienceCount;
        String v11 = this.enterRoomRate;
        String v12 = this.commentCount;
        String v13 = this.commentRate;
        String v14 = this.likeCount;
        String v16 = this.likeRate;
        String v15_1 = this.averageStayTime;
        String v18_1 = this.followCount;
        String v0_3 = new StringBuilder();
        String v17 = v15_1;
        v0_3.append("LiveSingleDataEntity(taskId=");
        v0_3.append(v1_0);
        v0_3.append(", anchorName=\'");
        v0_3.append(v3);
        v0_3.append("\', startTime=\'");
        v0_3.append(v4);
        v0_3.append("\', liveDuration=\'");
        v0_3.append(v5);
        v0_3.append("\', virtualGifts=\'");
        v0_3.append(v6);
        v0_3.append("\', giftGivers=\'");
        v0_3.append(v7);
        v0_3.append("\', estimatedIncome=\'");
        v0_3.append(v8);
        v0_3.append("\', exposureCount=\'");
        v0_3.append(v9);
        v0_3.append("\', audienceCount=\'");
        v0_3.append(v10);
        v0_3.append("\', enterRoomRate=\'");
        v0_3.append(v11);
        v0_3.append("\', commentCount=\'");
        v0_3.append(v12);
        v0_3.append("\', commentRate=\'");
        v0_3.append(v13);
        v0_3.append("\', likeCount=\'");
        v0_3.append(v14);
        v0_3.append("\', likeRate=\'");
        v0_3.append(v16);
        v0_3.append("\', averageStayTime=\'");
        v0_3.append(v17);
        v0_3.append("\', followCount=\'");
        v0_3.append(v18_1);
        v0_3.append("\')");
        return v0_3.toString();
    }
}
