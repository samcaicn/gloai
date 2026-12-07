package com.yunke.rpa.model.db;
public final class EndLiveEntity {
    private String audienceCount;
    private String conversionRate;
    private String dealOrderCount;
    private String followCount;
    private String giftGivers;
    private boolean isUpload;
    private String likeCount;
    private final String liveTaskId;
    private String productExposure;
    private java.util.Date recordTime;
    private final long taskId;
    private String transactionAmount;
    private String viewDuration;
    private String virtualGifts;

    public EndLiveEntity(long p3, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, String p13, String p14, String p15, boolean p16, java.util.Date p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "liveTaskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "recordTime");
        this.taskId = p3;
        this.liveTaskId = p5;
        this.followCount = p6;
        this.viewDuration = p7;
        this.giftGivers = p8;
        this.virtualGifts = p9;
        this.audienceCount = p10;
        this.likeCount = p11;
        this.dealOrderCount = p12;
        this.transactionAmount = p13;
        this.productExposure = p14;
        this.conversionRate = p15;
        this.isUpload = p16;
        this.recordTime = p17;
        return;
    }

    public synthetic EndLiveEntity(long p20, String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, boolean p33, java.util.Date p34, int p35, kotlin.jvm.internal.DefaultConstructorMarker p36)
    {
        String v7;
        if ((p35 & 4) == 0) {
            v7 = p23;
        } else {
            v7 = 0;
        }
        String v8;
        if ((p35 & 8) == 0) {
            v8 = p24;
        } else {
            v8 = 0;
        }
        String v9;
        if ((p35 & 16) == 0) {
            v9 = p25;
        } else {
            v9 = 0;
        }
        String v10;
        if ((p35 & 32) == 0) {
            v10 = p26;
        } else {
            v10 = 0;
        }
        String v11;
        if ((p35 & 64) == 0) {
            v11 = p27;
        } else {
            v11 = 0;
        }
        String v12;
        if ((p35 & 128) == 0) {
            v12 = p28;
        } else {
            v12 = 0;
        }
        String v13;
        if ((p35 & 256) == 0) {
            v13 = p29;
        } else {
            v13 = 0;
        }
        String v14;
        if ((p35 & 512) == 0) {
            v14 = p30;
        } else {
            v14 = 0;
        }
        String v15;
        if ((p35 & 1024) == 0) {
            v15 = p31;
        } else {
            v15 = 0;
        }
        String v16;
        if ((p35 & 2048) == 0) {
            v16 = p32;
        } else {
            v16 = 0;
        }
        boolean v17;
        if ((p35 & 4096) == 0) {
            v17 = p33;
        } else {
            v17 = 0;
        }
        java.util.Date v18;
        if ((p35 & 8192) == 0) {
            v18 = p34;
        } else {
            v18 = new java.util.Date();
        }
        this(p20, p22, v7, v8, v9, v10, v11, v12, v13, v14, v15, v16, v17, v18);
        return;
    }

    public static synthetic com.yunke.rpa.model.db.EndLiveEntity copy$default(com.yunke.rpa.model.db.EndLiveEntity p16, long p17, String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, boolean p30, java.util.Date p31, int p32, Object p33)
    {
        long v2_1;
        if ((p32 & 1) == 0) {
            v2_1 = p17;
        } else {
            v2_1 = p16.taskId;
        }
        String v4_1;
        if ((p32 & 2) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = p16.liveTaskId;
        }
        String v5_1;
        if ((p32 & 4) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = p16.followCount;
        }
        String v6_1;
        if ((p32 & 8) == 0) {
            v6_1 = p21;
        } else {
            v6_1 = p16.viewDuration;
        }
        String v7_1;
        if ((p32 & 16) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = p16.giftGivers;
        }
        String v8_1;
        if ((p32 & 32) == 0) {
            v8_1 = p23;
        } else {
            v8_1 = p16.virtualGifts;
        }
        String v9_1;
        if ((p32 & 64) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = p16.audienceCount;
        }
        String v10_1;
        if ((p32 & 128) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = p16.likeCount;
        }
        String v11_1;
        if ((p32 & 256) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = p16.dealOrderCount;
        }
        String v12_1;
        if ((p32 & 512) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = p16.transactionAmount;
        }
        String v13_1;
        if ((p32 & 1024) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = p16.productExposure;
        }
        String v14_1;
        if ((p32 & 2048) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = p16.conversionRate;
        }
        boolean v15_1;
        if ((p32 & 4096) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = p16.isUpload;
        }
        java.util.Date v32_1;
        if ((p32 & 8192) == 0) {
            v32_1 = p31;
        } else {
            v32_1 = p16.recordTime;
        }
        return p16.copy(v2_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v32_1);
    }

    public final long component1()
    {
        return this.taskId;
    }

    public final String component10()
    {
        return this.transactionAmount;
    }

    public final String component11()
    {
        return this.productExposure;
    }

    public final String component12()
    {
        return this.conversionRate;
    }

    public final boolean component13()
    {
        return this.isUpload;
    }

    public final java.util.Date component14()
    {
        return this.recordTime;
    }

    public final String component2()
    {
        return this.liveTaskId;
    }

    public final String component3()
    {
        return this.followCount;
    }

    public final String component4()
    {
        return this.viewDuration;
    }

    public final String component5()
    {
        return this.giftGivers;
    }

    public final String component6()
    {
        return this.virtualGifts;
    }

    public final String component7()
    {
        return this.audienceCount;
    }

    public final String component8()
    {
        return this.likeCount;
    }

    public final String component9()
    {
        return this.dealOrderCount;
    }

    public final com.yunke.rpa.model.db.EndLiveEntity copy(long p18, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, boolean p31, java.util.Date p32)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "liveTaskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "recordTime");
        return new com.yunke.rpa.model.db.EndLiveEntity(p18, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.rpa.model.db.EndLiveEntity)) {
                if (this.taskId == ((com.yunke.rpa.model.db.EndLiveEntity) p8).taskId) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.liveTaskId, ((com.yunke.rpa.model.db.EndLiveEntity) p8).liveTaskId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.followCount, ((com.yunke.rpa.model.db.EndLiveEntity) p8).followCount)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.viewDuration, ((com.yunke.rpa.model.db.EndLiveEntity) p8).viewDuration)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.giftGivers, ((com.yunke.rpa.model.db.EndLiveEntity) p8).giftGivers)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.virtualGifts, ((com.yunke.rpa.model.db.EndLiveEntity) p8).virtualGifts)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.audienceCount, ((com.yunke.rpa.model.db.EndLiveEntity) p8).audienceCount)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.likeCount, ((com.yunke.rpa.model.db.EndLiveEntity) p8).likeCount)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.dealOrderCount, ((com.yunke.rpa.model.db.EndLiveEntity) p8).dealOrderCount)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.transactionAmount, ((com.yunke.rpa.model.db.EndLiveEntity) p8).transactionAmount)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.productExposure, ((com.yunke.rpa.model.db.EndLiveEntity) p8).productExposure)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.conversionRate, ((com.yunke.rpa.model.db.EndLiveEntity) p8).conversionRate)) {
                                                                if (this.isUpload == ((com.yunke.rpa.model.db.EndLiveEntity) p8).isUpload) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.recordTime, ((com.yunke.rpa.model.db.EndLiveEntity) p8).recordTime)) {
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
            return 1;
        }
    }

    public final String getAudienceCount()
    {
        return this.audienceCount;
    }

    public final String getConversionRate()
    {
        return this.conversionRate;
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

    public final String getLiveTaskId()
    {
        return this.liveTaskId;
    }

    public final String getProductExposure()
    {
        return this.productExposure;
    }

    public final java.util.Date getRecordTime()
    {
        return this.recordTime;
    }

    public final long getTaskId()
    {
        return this.taskId;
    }

    public final String getTransactionAmount()
    {
        return this.transactionAmount;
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
        int v2_0;
        int v0_19 = b.a.a((Long.hashCode(this.taskId) * 31), this.liveTaskId, 31);
        int v2_20 = this.followCount;
        int v3 = 0;
        if (v2_20 != 0) {
            v2_0 = v2_20.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_19 + v2_0) * 31);
        int v2_1 = this.viewDuration;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_5 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.giftGivers;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_7 = ((v0_5 + v2_4) * 31);
        int v2_5 = this.virtualGifts;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_9 = ((v0_7 + v2_6) * 31);
        int v2_7 = this.audienceCount;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v2_10;
        int v0_12 = ((v0_9 + v2_8) * 31);
        int v2_9 = this.likeCount;
        if (v2_9 != 0) {
            v2_10 = v2_9.hashCode();
        } else {
            v2_10 = 0;
        }
        int v2_13;
        int v0_14 = ((v0_12 + v2_10) * 31);
        int v2_12 = this.dealOrderCount;
        if (v2_12 != 0) {
            v2_13 = v2_12.hashCode();
        } else {
            v2_13 = 0;
        }
        int v2_15;
        int v0_16 = ((v0_14 + v2_13) * 31);
        int v2_14 = this.transactionAmount;
        if (v2_14 != 0) {
            v2_15 = v2_14.hashCode();
        } else {
            v2_15 = 0;
        }
        int v2_17;
        int v0_18 = ((v0_16 + v2_15) * 31);
        int v2_16 = this.productExposure;
        if (v2_16 != 0) {
            v2_17 = v2_16.hashCode();
        } else {
            v2_17 = 0;
        }
        int v0_21 = ((v0_18 + v2_17) * 31);
        int v2_18 = this.conversionRate;
        if (v2_18 != 0) {
            v3 = v2_18.hashCode();
        }
        return (this.recordTime.hashCode() + ((Boolean.hashCode(this.isUpload) + ((v0_21 + v3) * 31)) * 31));
    }

    public final boolean isUpload()
    {
        return this.isUpload;
    }

    public final void setAudienceCount(String p1)
    {
        this.audienceCount = p1;
        return;
    }

    public final void setConversionRate(String p1)
    {
        this.conversionRate = p1;
        return;
    }

    public final void setDealOrderCount(String p1)
    {
        this.dealOrderCount = p1;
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

    public final void setProductExposure(String p1)
    {
        this.productExposure = p1;
        return;
    }

    public final void setRecordTime(java.util.Date p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.recordTime = p2;
        return;
    }

    public final void setTransactionAmount(String p1)
    {
        this.transactionAmount = p1;
        return;
    }

    public final void setUpload(boolean p1)
    {
        this.isUpload = p1;
        return;
    }

    public final void setViewDuration(String p1)
    {
        this.viewDuration = p1;
        return;
    }

    public final void setVirtualGifts(String p1)
    {
        this.virtualGifts = p1;
        return;
    }

    public String toString()
    {
        long v1 = this.taskId;
        String v3 = this.liveTaskId;
        String v4 = this.followCount;
        String v5 = this.viewDuration;
        String v6 = this.giftGivers;
        String v7 = this.virtualGifts;
        String v8 = this.audienceCount;
        String v9 = this.likeCount;
        String v10 = this.dealOrderCount;
        String v11 = this.transactionAmount;
        String v12 = this.productExposure;
        String v13 = this.conversionRate;
        boolean v14 = this.isUpload;
        String v0_1 = this.recordTime;
        StringBuilder v15_1 = new StringBuilder();
        java.util.Date v16_1 = v0_1;
        v15_1.append("EndLiveEntity(taskId=");
        v15_1.append(v1);
        v15_1.append(", liveTaskId=");
        v15_1.append(v3);
        v15_1.append(", followCount=");
        v15_1.append(v4);
        v15_1.append(", viewDuration=");
        v15_1.append(v5);
        v15_1.append(", giftGivers=");
        v15_1.append(v6);
        v15_1.append(", virtualGifts=");
        v15_1.append(v7);
        v15_1.append(", audienceCount=");
        v15_1.append(v8);
        v15_1.append(", likeCount=");
        v15_1.append(v9);
        v15_1.append(", dealOrderCount=");
        v15_1.append(v10);
        v15_1.append(", transactionAmount=");
        v15_1.append(v11);
        v15_1.append(", productExposure=");
        v15_1.append(v12);
        v15_1.append(", conversionRate=");
        v15_1.append(v13);
        v15_1.append(", isUpload=");
        v15_1.append(v14);
        v15_1.append(", recordTime=");
        v15_1.append(v16_1);
        v15_1.append(")");
        return v15_1.toString();
    }
}
