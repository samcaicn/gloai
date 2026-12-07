package com.yunke.repository.model;
public final class WechatVideoCommentTaskModel {
    private int businessToolEnabled;
    private String businessToolName;
    private int filterEnabled;
    private int followEnabled;
    private int followType;
    private String frequencyDailyTime;
    private int frequencyInterval;
    private int frequencyType;
    private int likeEnabled;
    private int likeType;
    private int negativeEmotionFilterEnabled;
    private int newReplyCheckThreshold;
    private int oneClickLeadEnabled;
    private String platform;
    private int replyCommentConditionType;
    private String replyCommentContent;
    private int replyCommentEnabled;
    private String replyCommentKeywords;
    private int replyCommentType;
    private String replyPrivateContent;
    private int replyPrivateEnabled;
    private int replyPrivateType;
    private String replyScope;
    private int timeFilterDays;

    public WechatVideoCommentTaskModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16777215, 0);
        return;
    }

    public WechatVideoCommentTaskModel(int p7, int p8, String p9, String p10, int p11, int p12, int p13, int p14, int p15, int p16, String p17, int p18, int p19, String p20, int p21, int p22, int p23, String p24, int p25, int p26, String p27, int p28, int p29, String p30)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "frequencyDailyTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "replyScope");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "replyPrivateContent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "replyCommentContent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "businessToolName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "replyCommentKeywords");
        this.frequencyType = p7;
        this.frequencyInterval = p8;
        this.frequencyDailyTime = p9;
        this.replyScope = p10;
        this.likeEnabled = p11;
        this.likeType = p12;
        this.followEnabled = p13;
        this.followType = p14;
        this.replyPrivateEnabled = p15;
        this.replyPrivateType = p16;
        this.replyPrivateContent = p17;
        this.replyCommentEnabled = p18;
        this.replyCommentType = p19;
        this.replyCommentContent = p20;
        this.filterEnabled = p21;
        this.timeFilterDays = p22;
        this.negativeEmotionFilterEnabled = p23;
        this.platform = p24;
        this.oneClickLeadEnabled = p25;
        this.businessToolEnabled = p26;
        this.businessToolName = p27;
        this.newReplyCheckThreshold = p28;
        this.replyCommentConditionType = p29;
        this.replyCommentKeywords = p30;
        return;
    }

    public synthetic WechatVideoCommentTaskModel(int p26, int p27, String p28, String p29, int p30, int p31, int p32, int p33, int p34, int p35, String p36, int p37, int p38, String p39, int p40, int p41, int p42, String p43, int p44, int p45, String p46, int p47, int p48, String p49, int p50, kotlin.jvm.internal.DefaultConstructorMarker p51)
    {
        int v1_1;
        if ((p50 & 1) == 0) {
            v1_1 = p26;
        } else {
            v1_1 = 1;
        }
        int v3_1;
        if ((p50 & 2) == 0) {
            v3_1 = p27;
        } else {
            v3_1 = 5;
        }
        String v4_0;
        if ((p50 & 4) == 0) {
            v4_0 = p28;
        } else {
            v4_0 = "09:00";
        }
        String v5_1;
        if ((p50 & 8) == 0) {
            v5_1 = p29;
        } else {
            v5_1 = "1";
        }
        int v6_1;
        if ((p50 & 16) == 0) {
            v6_1 = p30;
        } else {
            v6_1 = 1;
        }
        int v7_1;
        if ((p50 & 32) == 0) {
            v7_1 = p31;
        } else {
            v7_1 = 1;
        }
        int v8_1;
        if ((p50 & 64) == 0) {
            v8_1 = p32;
        } else {
            v8_1 = 1;
        }
        int v9_1;
        if ((p50 & 128) == 0) {
            v9_1 = p33;
        } else {
            v9_1 = 1;
        }
        int v10_1;
        if ((p50 & 256) == 0) {
            v10_1 = p34;
        } else {
            v10_1 = 0;
        }
        int v12_1;
        int v13 = 2;
        if ((p50 & 512) == 0) {
            v12_1 = p35;
        } else {
            v12_1 = 2;
        }
        String v14_1;
        if ((p50 & 1024) == 0) {
            v14_1 = p36;
        } else {
            v14_1 = "";
        }
        int v2_1;
        if ((p50 & 2048) == 0) {
            v2_1 = p37;
        } else {
            v2_1 = 1;
        }
        if ((p50 & 4096) == 0) {
            v13 = p38;
        }
        String v11_2;
        if ((p50 & 8192) == 0) {
            v11_2 = p39;
        } else {
            v11_2 = "";
        }
        int v1_3;
        if ((p50 & 16384) == 0) {
            v1_3 = p40;
        } else {
            v1_3 = 0;
        }
        int v16_2;
        int v17 = 3;
        if ((p50 & 32768) == 0) {
            v16_2 = p41;
        } else {
            v16_2 = 3;
        }
        int v18_2;
        if ((p50 & 65536) == 0) {
            v18_2 = p42;
        } else {
            v18_2 = 0;
        }
        String v19_2;
        if ((p50 & 131072) == 0) {
            v19_2 = p43;
        } else {
            v19_2 = "wechat";
        }
        int v20_2;
        if ((p50 & 262144) == 0) {
            v20_2 = p44;
        } else {
            v20_2 = 0;
        }
        int v21_2;
        if ((p50 & 524288) == 0) {
            v21_2 = p45;
        } else {
            v21_2 = 0;
        }
        String v22_2;
        if ((p50 & 1048576) == 0) {
            v22_2 = p46;
        } else {
            v22_2 = "";
        }
        if ((p50 & 2097152) == 0) {
            v17 = p47;
        }
        int v23_0;
        if ((p50 & 4194304) == 0) {
            v23_0 = p48;
        } else {
            v23_0 = 0;
        }
        String v50_1;
        if ((p50 & 8388608) == 0) {
            v50_1 = p49;
        } else {
            v50_1 = "";
        }
        this(v1_1, v3_1, v4_0, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v12_1, v14_1, v2_1, v13, v11_2, v1_3, v16_2, v18_2, v19_2, v20_2, v21_2, v22_2, v17, v23_0, v50_1);
        return;
    }

    public static synthetic com.yunke.repository.model.WechatVideoCommentTaskModel copy$default(com.yunke.repository.model.WechatVideoCommentTaskModel p17, int p18, int p19, String p20, String p21, int p22, int p23, int p24, int p25, int p26, int p27, String p28, int p29, int p30, String p31, int p32, int p33, int p34, String p35, int p36, int p37, String p38, int p39, int p40, String p41, int p42, Object p43)
    {
        int v2_1;
        if ((p42 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.frequencyType;
        }
        int v3_1;
        if ((p42 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.frequencyInterval;
        }
        String v4_1;
        if ((p42 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.frequencyDailyTime;
        }
        String v5_1;
        if ((p42 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.replyScope;
        }
        int v6_1;
        if ((p42 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.likeEnabled;
        }
        int v7_1;
        if ((p42 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.likeType;
        }
        int v8_1;
        if ((p42 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.followEnabled;
        }
        int v9_1;
        if ((p42 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.followType;
        }
        int v10_1;
        if ((p42 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.replyPrivateEnabled;
        }
        int v11_1;
        if ((p42 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.replyPrivateType;
        }
        String v12_1;
        if ((p42 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.replyPrivateContent;
        }
        int v13_1;
        if ((p42 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.replyCommentEnabled;
        }
        int v14_1;
        if ((p42 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.replyCommentType;
        }
        String v15_1;
        if ((p42 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.replyCommentContent;
        }
        int v2_3;
        if ((p42 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.filterEnabled;
        }
        String v1_4;
        if ((p42 & 32768) == 0) {
            v1_4 = p33;
        } else {
            v1_4 = p17.timeFilterDays;
        }
        String v1_5;
        if ((p42 & 65536) == 0) {
            v1_5 = p34;
        } else {
            v1_5 = p17.negativeEmotionFilterEnabled;
        }
        String v1_6;
        if ((p42 & 131072) == 0) {
            v1_6 = p35;
        } else {
            v1_6 = p17.platform;
        }
        String v1_7;
        if ((p42 & 262144) == 0) {
            v1_7 = p36;
        } else {
            v1_7 = p17.oneClickLeadEnabled;
        }
        String v1_8;
        if ((p42 & 524288) == 0) {
            v1_8 = p37;
        } else {
            v1_8 = p17.businessToolEnabled;
        }
        String v1_9;
        if ((p42 & 1048576) == 0) {
            v1_9 = p38;
        } else {
            v1_9 = p17.businessToolName;
        }
        String v1_1;
        if ((p42 & 2097152) == 0) {
            v1_1 = p39;
        } else {
            v1_1 = p17.newReplyCheckThreshold;
        }
        String v1_2;
        if ((p42 & 4194304) == 0) {
            v1_2 = p40;
        } else {
            v1_2 = p17.replyCommentConditionType;
        }
        int v42_1;
        String v41_1;
        if ((p42 & 8388608) == 0) {
            v42_1 = p41;
            v41_1 = v1_2;
        } else {
            v41_1 = v1_2;
            v42_1 = p17.replyCommentKeywords;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_4, v1_5, v1_6, v1_7, v1_8, v1_9, v1_1, v41_1, v42_1);
    }

    public final int component1()
    {
        return this.frequencyType;
    }

    public final int component10()
    {
        return this.replyPrivateType;
    }

    public final String component11()
    {
        return this.replyPrivateContent;
    }

    public final int component12()
    {
        return this.replyCommentEnabled;
    }

    public final int component13()
    {
        return this.replyCommentType;
    }

    public final String component14()
    {
        return this.replyCommentContent;
    }

    public final int component15()
    {
        return this.filterEnabled;
    }

    public final int component16()
    {
        return this.timeFilterDays;
    }

    public final int component17()
    {
        return this.negativeEmotionFilterEnabled;
    }

    public final String component18()
    {
        return this.platform;
    }

    public final int component19()
    {
        return this.oneClickLeadEnabled;
    }

    public final int component2()
    {
        return this.frequencyInterval;
    }

    public final int component20()
    {
        return this.businessToolEnabled;
    }

    public final String component21()
    {
        return this.businessToolName;
    }

    public final int component22()
    {
        return this.newReplyCheckThreshold;
    }

    public final int component23()
    {
        return this.replyCommentConditionType;
    }

    public final String component24()
    {
        return this.replyCommentKeywords;
    }

    public final String component3()
    {
        return this.frequencyDailyTime;
    }

    public final String component4()
    {
        return this.replyScope;
    }

    public final int component5()
    {
        return this.likeEnabled;
    }

    public final int component6()
    {
        return this.likeType;
    }

    public final int component7()
    {
        return this.followEnabled;
    }

    public final int component8()
    {
        return this.followType;
    }

    public final int component9()
    {
        return this.replyPrivateEnabled;
    }

    public final com.yunke.repository.model.WechatVideoCommentTaskModel copy(int p27, int p28, String p29, String p30, int p31, int p32, int p33, int p34, int p35, int p36, String p37, int p38, int p39, String p40, int p41, int p42, int p43, String p44, int p45, int p46, String p47, int p48, int p49, String p50)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "frequencyDailyTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "replyScope");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p37, "replyPrivateContent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p40, "replyCommentContent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p44, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p47, "businessToolName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p50, "replyCommentKeywords");
        return new com.yunke.repository.model.WechatVideoCommentTaskModel(p27, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, p42, p43, p44, p45, p46, p47, p48, p49, p50);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.WechatVideoCommentTaskModel)) {
                if (this.frequencyType == ((com.yunke.repository.model.WechatVideoCommentTaskModel) p5).frequencyType) {
                    if (this.frequencyInterval == ((com.yunke.repository.model.WechatVideoCommentTaskModel) p5).frequencyInterval) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.frequencyDailyTime, ((com.yunke.repository.model.WechatVideoCommentTaskModel) p5).frequencyDailyTime)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyScope, ((com.yunke.repository.model.WechatVideoCommentTaskModel) p5).replyScope)) {
                                if (this.likeEnabled == ((com.yunke.repository.model.WechatVideoCommentTaskModel) p5).likeEnabled) {
                                    if (this.likeType == ((com.yunke.repository.model.WechatVideoCommentTaskModel) p5).likeType) {
                                        if (this.followEnabled == ((com.yunke.repository.model.WechatVideoCommentTaskModel) p5).followEnabled) {
                                            if (this.followType == ((com.yunke.repository.model.WechatVideoCommentTaskModel) p5).followType) {
                                                if (this.replyPrivateEnabled == ((com.yunke.repository.model.WechatVideoCommentTaskModel) p5).replyPrivateEnabled) {
                                                    if (this.replyPrivateType == ((com.yunke.repository.model.WechatVideoCommentTaskModel) p5).replyPrivateType) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyPrivateContent, ((com.yunke.repository.model.WechatVideoCommentTaskModel) p5).replyPrivateContent)) {
                                                            if (this.replyCommentEnabled == ((com.yunke.repository.model.WechatVideoCommentTaskModel) p5).replyCommentEnabled) {
                                                                if (this.replyCommentType == ((com.yunke.repository.model.WechatVideoCommentTaskModel) p5).replyCommentType) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyCommentContent, ((com.yunke.repository.model.WechatVideoCommentTaskModel) p5).replyCommentContent)) {
                                                                        if (this.filterEnabled == ((com.yunke.repository.model.WechatVideoCommentTaskModel) p5).filterEnabled) {
                                                                            if (this.timeFilterDays == ((com.yunke.repository.model.WechatVideoCommentTaskModel) p5).timeFilterDays) {
                                                                                if (this.negativeEmotionFilterEnabled == ((com.yunke.repository.model.WechatVideoCommentTaskModel) p5).negativeEmotionFilterEnabled) {
                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.repository.model.WechatVideoCommentTaskModel) p5).platform)) {
                                                                                        if (this.oneClickLeadEnabled == ((com.yunke.repository.model.WechatVideoCommentTaskModel) p5).oneClickLeadEnabled) {
                                                                                            if (this.businessToolEnabled == ((com.yunke.repository.model.WechatVideoCommentTaskModel) p5).businessToolEnabled) {
                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.businessToolName, ((com.yunke.repository.model.WechatVideoCommentTaskModel) p5).businessToolName)) {
                                                                                                    if (this.newReplyCheckThreshold == ((com.yunke.repository.model.WechatVideoCommentTaskModel) p5).newReplyCheckThreshold) {
                                                                                                        if (this.replyCommentConditionType == ((com.yunke.repository.model.WechatVideoCommentTaskModel) p5).replyCommentConditionType) {
                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyCommentKeywords, ((com.yunke.repository.model.WechatVideoCommentTaskModel) p5).replyCommentKeywords)) {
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

    public final int getBusinessToolEnabled()
    {
        return this.businessToolEnabled;
    }

    public final String getBusinessToolName()
    {
        return this.businessToolName;
    }

    public final int getFilterEnabled()
    {
        return this.filterEnabled;
    }

    public final int getFollowEnabled()
    {
        return this.followEnabled;
    }

    public final int getFollowType()
    {
        return this.followType;
    }

    public final String getFrequencyDailyTime()
    {
        return this.frequencyDailyTime;
    }

    public final int getFrequencyInterval()
    {
        return this.frequencyInterval;
    }

    public final int getFrequencyType()
    {
        return this.frequencyType;
    }

    public final int getLikeEnabled()
    {
        return this.likeEnabled;
    }

    public final int getLikeType()
    {
        return this.likeType;
    }

    public final int getNegativeEmotionFilterEnabled()
    {
        return this.negativeEmotionFilterEnabled;
    }

    public final int getNewReplyCheckThreshold()
    {
        return this.newReplyCheckThreshold;
    }

    public final int getOneClickLeadEnabled()
    {
        return this.oneClickLeadEnabled;
    }

    public final String getPlatform()
    {
        return this.platform;
    }

    public final int getReplyCommentConditionType()
    {
        return this.replyCommentConditionType;
    }

    public final String getReplyCommentContent()
    {
        return this.replyCommentContent;
    }

    public final int getReplyCommentEnabled()
    {
        return this.replyCommentEnabled;
    }

    public final String getReplyCommentKeywords()
    {
        return this.replyCommentKeywords;
    }

    public final int getReplyCommentType()
    {
        return this.replyCommentType;
    }

    public final String getReplyPrivateContent()
    {
        return this.replyPrivateContent;
    }

    public final int getReplyPrivateEnabled()
    {
        return this.replyPrivateEnabled;
    }

    public final int getReplyPrivateType()
    {
        return this.replyPrivateType;
    }

    public final String getReplyScope()
    {
        return this.replyScope;
    }

    public final int getTimeFilterDays()
    {
        return this.timeFilterDays;
    }

    public int hashCode()
    {
        return ((((((((((((((((((((((((((((((((((((((((((((((Integer.hashCode(this.frequencyType) * 31) + Integer.hashCode(this.frequencyInterval)) * 31) + this.frequencyDailyTime.hashCode()) * 31) + this.replyScope.hashCode()) * 31) + Integer.hashCode(this.likeEnabled)) * 31) + Integer.hashCode(this.likeType)) * 31) + Integer.hashCode(this.followEnabled)) * 31) + Integer.hashCode(this.followType)) * 31) + Integer.hashCode(this.replyPrivateEnabled)) * 31) + Integer.hashCode(this.replyPrivateType)) * 31) + this.replyPrivateContent.hashCode()) * 31) + Integer.hashCode(this.replyCommentEnabled)) * 31) + Integer.hashCode(this.replyCommentType)) * 31) + this.replyCommentContent.hashCode()) * 31) + Integer.hashCode(this.filterEnabled)) * 31) + Integer.hashCode(this.timeFilterDays)) * 31) + Integer.hashCode(this.negativeEmotionFilterEnabled)) * 31) + this.platform.hashCode()) * 31) + Integer.hashCode(this.oneClickLeadEnabled)) * 31) + Integer.hashCode(this.businessToolEnabled)) * 31) + this.businessToolName.hashCode()) * 31) + Integer.hashCode(this.newReplyCheckThreshold)) * 31) + Integer.hashCode(this.replyCommentConditionType)) * 31) + this.replyCommentKeywords.hashCode());
    }

    public final void setBusinessToolEnabled(int p1)
    {
        this.businessToolEnabled = p1;
        return;
    }

    public final void setBusinessToolName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.businessToolName = p2;
        return;
    }

    public final void setFilterEnabled(int p1)
    {
        this.filterEnabled = p1;
        return;
    }

    public final void setFollowEnabled(int p1)
    {
        this.followEnabled = p1;
        return;
    }

    public final void setFollowType(int p1)
    {
        this.followType = p1;
        return;
    }

    public final void setFrequencyDailyTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.frequencyDailyTime = p2;
        return;
    }

    public final void setFrequencyInterval(int p1)
    {
        this.frequencyInterval = p1;
        return;
    }

    public final void setFrequencyType(int p1)
    {
        this.frequencyType = p1;
        return;
    }

    public final void setLikeEnabled(int p1)
    {
        this.likeEnabled = p1;
        return;
    }

    public final void setLikeType(int p1)
    {
        this.likeType = p1;
        return;
    }

    public final void setNegativeEmotionFilterEnabled(int p1)
    {
        this.negativeEmotionFilterEnabled = p1;
        return;
    }

    public final void setNewReplyCheckThreshold(int p1)
    {
        this.newReplyCheckThreshold = p1;
        return;
    }

    public final void setOneClickLeadEnabled(int p1)
    {
        this.oneClickLeadEnabled = p1;
        return;
    }

    public final void setPlatform(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.platform = p2;
        return;
    }

    public final void setReplyCommentConditionType(int p1)
    {
        this.replyCommentConditionType = p1;
        return;
    }

    public final void setReplyCommentContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.replyCommentContent = p2;
        return;
    }

    public final void setReplyCommentEnabled(int p1)
    {
        this.replyCommentEnabled = p1;
        return;
    }

    public final void setReplyCommentKeywords(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.replyCommentKeywords = p2;
        return;
    }

    public final void setReplyCommentType(int p1)
    {
        this.replyCommentType = p1;
        return;
    }

    public final void setReplyPrivateContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.replyPrivateContent = p2;
        return;
    }

    public final void setReplyPrivateEnabled(int p1)
    {
        this.replyPrivateEnabled = p1;
        return;
    }

    public final void setReplyPrivateType(int p1)
    {
        this.replyPrivateType = p1;
        return;
    }

    public final void setReplyScope(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.replyScope = p2;
        return;
    }

    public final void setTimeFilterDays(int p1)
    {
        this.timeFilterDays = p1;
        return;
    }

    public String toString()
    {
        String v1_0 = this.frequencyType;
        int v2 = this.frequencyInterval;
        String v3 = this.frequencyDailyTime;
        String v4 = this.replyScope;
        int v5 = this.likeEnabled;
        int v6 = this.likeType;
        int v7 = this.followEnabled;
        int v8 = this.followType;
        int v9 = this.replyPrivateEnabled;
        int v10 = this.replyPrivateType;
        String v11 = this.replyPrivateContent;
        int v12 = this.replyCommentEnabled;
        int v13 = this.replyCommentType;
        String v14 = this.replyCommentContent;
        int v16 = this.filterEnabled;
        int v17 = this.timeFilterDays;
        int v18 = this.negativeEmotionFilterEnabled;
        String v19 = this.platform;
        int v20 = this.oneClickLeadEnabled;
        int v21 = this.businessToolEnabled;
        String v22 = this.businessToolName;
        int v23 = this.newReplyCheckThreshold;
        int v24 = this.replyCommentConditionType;
        String v15_9 = this.replyCommentKeywords;
        String v0_3 = new StringBuilder();
        String v25 = v15_9;
        v0_3.append("WechatVideoCommentTaskModel(frequencyType=");
        v0_3.append(v1_0);
        v0_3.append(", frequencyInterval=");
        v0_3.append(v2);
        v0_3.append(", frequencyDailyTime=");
        v0_3.append(v3);
        v0_3.append(", replyScope=");
        v0_3.append(v4);
        v0_3.append(", likeEnabled=");
        v0_3.append(v5);
        v0_3.append(", likeType=");
        v0_3.append(v6);
        v0_3.append(", followEnabled=");
        v0_3.append(v7);
        v0_3.append(", followType=");
        v0_3.append(v8);
        v0_3.append(", replyPrivateEnabled=");
        v0_3.append(v9);
        v0_3.append(", replyPrivateType=");
        v0_3.append(v10);
        v0_3.append(", replyPrivateContent=");
        v0_3.append(v11);
        v0_3.append(", replyCommentEnabled=");
        v0_3.append(v12);
        v0_3.append(", replyCommentType=");
        v0_3.append(v13);
        v0_3.append(", replyCommentContent=");
        v0_3.append(v14);
        v0_3.append(", filterEnabled=");
        v0_3.append(v16);
        v0_3.append(", timeFilterDays=");
        v0_3.append(v17);
        v0_3.append(", negativeEmotionFilterEnabled=");
        v0_3.append(v18);
        v0_3.append(", platform=");
        v0_3.append(v19);
        v0_3.append(", oneClickLeadEnabled=");
        v0_3.append(v20);
        v0_3.append(", businessToolEnabled=");
        v0_3.append(v21);
        v0_3.append(", businessToolName=");
        v0_3.append(v22);
        v0_3.append(", newReplyCheckThreshold=");
        v0_3.append(v23);
        v0_3.append(", replyCommentConditionType=");
        v0_3.append(v24);
        v0_3.append(", replyCommentKeywords=");
        v0_3.append(v25);
        v0_3.append(")");
        return v0_3.toString();
    }
}
