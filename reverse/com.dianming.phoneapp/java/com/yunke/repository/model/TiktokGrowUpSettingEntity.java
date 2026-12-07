package com.yunke.repository.model;
public final class TiktokGrowUpSettingEntity {
    private int browseDurationMax;
    private int browseDurationMin;
    private int collectRate;
    private String commentContent;
    private int commentEnable;
    private int commentRate;
    private int commentType;
    private int discoverRecommend;
    private int discoverVideoViewCount;
    private String dmContent;
    private int dmEnable;
    private int dmRate;
    private int dmSkipEnterprise;
    private int dmSkipReplied;
    private int dmType;
    private int followAfterInteractRate;
    private Integer id;
    private String keywordList;
    private int keywordSearch;
    private int keywordViewCount;
    private int likeRate;
    private int liveEnable;
    private int liveFollowRate;
    private int liveLikeWave;
    private int liveStayMax;
    private int liveStayMin;
    private String platform;
    private int shareRate;

    public TiktokGrowUpSettingEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 268435455, 0);
        return;
    }

    public TiktokGrowUpSettingEntity(Integer p1, String p2, int p3, int p4, int p5, String p6, int p7, int p8, int p9, int p10, int p11, int p12, int p13, int p14, int p15, int p16, int p17, int p18, int p19, int p20, int p21, String p22, int p23, int p24, int p25, int p26, int p27, String p28)
    {
        this.id = p1;
        this.platform = p2;
        this.discoverRecommend = p3;
        this.discoverVideoViewCount = p4;
        this.keywordSearch = p5;
        this.keywordList = p6;
        this.keywordViewCount = p7;
        this.likeRate = p8;
        this.collectRate = p9;
        this.shareRate = p10;
        this.followAfterInteractRate = p11;
        this.browseDurationMin = p12;
        this.browseDurationMax = p13;
        this.liveEnable = p14;
        this.liveStayMin = p15;
        this.liveStayMax = p16;
        this.liveLikeWave = p17;
        this.liveFollowRate = p18;
        this.commentEnable = p19;
        this.commentRate = p20;
        this.commentType = p21;
        this.commentContent = p22;
        this.dmEnable = p23;
        this.dmRate = p24;
        this.dmSkipEnterprise = p25;
        this.dmSkipReplied = p26;
        this.dmType = p27;
        this.dmContent = p28;
        return;
    }

    public synthetic TiktokGrowUpSettingEntity(Integer p30, String p31, int p32, int p33, int p34, String p35, int p36, int p37, int p38, int p39, int p40, int p41, int p42, int p43, int p44, int p45, int p46, int p47, int p48, int p49, int p50, String p51, int p52, int p53, int p54, int p55, int p56, String p57, int p58, kotlin.jvm.internal.DefaultConstructorMarker p59)
    {
        Integer v1_1;
        if ((p58 & 1) == 0) {
            v1_1 = p30;
        } else {
            v1_1 = 0;
        }
        String v3_1;
        if ((p58 & 2) == 0) {
            v3_1 = p31;
        } else {
            v3_1 = 0;
        }
        int v4_0;
        if ((p58 & 4) == 0) {
            v4_0 = p32;
        } else {
            v4_0 = 1;
        }
        int v5_1;
        if ((p58 & 8) == 0) {
            v5_1 = p33;
        } else {
            v5_1 = 10;
        }
        int v7_1;
        if ((p58 & 16) == 0) {
            v7_1 = p34;
        } else {
            v7_1 = 0;
        }
        String v9_1;
        if ((p58 & 32) == 0) {
            v9_1 = p35;
        } else {
            v9_1 = 0;
        }
        int v10_1;
        if ((p58 & 64) == 0) {
            v10_1 = p36;
        } else {
            v10_1 = 10;
        }
        int v11_1;
        if ((p58 & 128) == 0) {
            v11_1 = p37;
        } else {
            v11_1 = 30;
        }
        int v13_1;
        if ((p58 & 256) == 0) {
            v13_1 = p38;
        } else {
            v13_1 = 10;
        }
        int v14_1;
        if ((p58 & 512) == 0) {
            v14_1 = p39;
        } else {
            v14_1 = 0;
        }
        int v15_1;
        if ((p58 & 1024) == 0) {
            v15_1 = p40;
        } else {
            v15_1 = 0;
        }
        int v2_1;
        if ((p58 & 2048) == 0) {
            v2_1 = p41;
        } else {
            v2_1 = 10;
        }
        int v6_1;
        if ((p58 & 4096) == 0) {
            v6_1 = p42;
        } else {
            v6_1 = 60;
        }
        int v8_1;
        if ((p58 & 8192) == 0) {
            v8_1 = p43;
        } else {
            v8_1 = 0;
        }
        int v12_1;
        if ((p58 & 16384) == 0) {
            v12_1 = p44;
        } else {
            v12_1 = 10;
        }
        int v16_2;
        int v17 = 20;
        if ((p58 & 32768) == 0) {
            v16_2 = p45;
        } else {
            v16_2 = 20;
        }
        int v18_2;
        if ((p58 & 65536) == 0) {
            v18_2 = p46;
        } else {
            v18_2 = 3;
        }
        int v19_2;
        if ((p58 & 131072) == 0) {
            v19_2 = p47;
        } else {
            v19_2 = 30;
        }
        int v20_2;
        if ((p58 & 262144) == 0) {
            v20_2 = p48;
        } else {
            v20_2 = 0;
        }
        if ((p58 & 524288) == 0) {
            v17 = p49;
        }
        int v21_4;
        int v22 = 2;
        if ((p58 & 1048576) == 0) {
            v21_4 = p50;
        } else {
            v21_4 = 2;
        }
        String v23_2;
        if ((p58 & 2097152) == 0) {
            v23_2 = p51;
        } else {
            v23_2 = 0;
        }
        int v24_0;
        if ((p58 & 4194304) == 0) {
            v24_0 = p52;
        } else {
            v24_0 = 0;
        }
        int v25_2;
        if ((p58 & 8388608) == 0) {
            v25_2 = p53;
        } else {
            v25_2 = 5;
        }
        int v26_2;
        if ((p58 & 16777216) == 0) {
            v26_2 = p54;
        } else {
            v26_2 = 0;
        }
        int v27_2;
        if ((p58 & 33554432) == 0) {
            v27_2 = p55;
        } else {
            v27_2 = 0;
        }
        if ((p58 & 67108864) == 0) {
            v22 = p56;
        }
        String v58_1;
        if ((p58 & 134217728) == 0) {
            v58_1 = p57;
        } else {
            v58_1 = 0;
        }
        this(v1_1, v3_1, v4_0, v5_1, v7_1, v9_1, v10_1, v11_1, v13_1, v14_1, v15_1, v2_1, v6_1, v8_1, v12_1, v16_2, v18_2, v19_2, v20_2, v17, v21_4, v23_2, v24_0, v25_2, v26_2, v27_2, v22, v58_1);
        return;
    }

    public static synthetic com.yunke.repository.model.TiktokGrowUpSettingEntity copy$default(com.yunke.repository.model.TiktokGrowUpSettingEntity p17, Integer p18, String p19, int p20, int p21, int p22, String p23, int p24, int p25, int p26, int p27, int p28, int p29, int p30, int p31, int p32, int p33, int p34, int p35, int p36, int p37, int p38, String p39, int p40, int p41, int p42, int p43, int p44, String p45, int p46, Object p47)
    {
        int v2_1;
        if ((p46 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.id;
        }
        String v3_1;
        if ((p46 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.platform;
        }
        int v4_1;
        if ((p46 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.discoverRecommend;
        }
        int v5_1;
        if ((p46 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.discoverVideoViewCount;
        }
        int v6_1;
        if ((p46 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.keywordSearch;
        }
        String v7_1;
        if ((p46 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.keywordList;
        }
        int v8_1;
        if ((p46 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.keywordViewCount;
        }
        int v9_1;
        if ((p46 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.likeRate;
        }
        int v10_1;
        if ((p46 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.collectRate;
        }
        int v11_1;
        if ((p46 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.shareRate;
        }
        int v12_1;
        if ((p46 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.followAfterInteractRate;
        }
        int v13_1;
        if ((p46 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.browseDurationMin;
        }
        int v14_1;
        if ((p46 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.browseDurationMax;
        }
        int v15_1;
        if ((p46 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.liveEnable;
        }
        int v2_3;
        if ((p46 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.liveStayMin;
        }
        String v1_8;
        if ((p46 & 32768) == 0) {
            v1_8 = p33;
        } else {
            v1_8 = p17.liveStayMax;
        }
        String v1_9;
        if ((p46 & 65536) == 0) {
            v1_9 = p34;
        } else {
            v1_9 = p17.liveLikeWave;
        }
        String v1_10;
        if ((p46 & 131072) == 0) {
            v1_10 = p35;
        } else {
            v1_10 = p17.liveFollowRate;
        }
        String v1_11;
        if ((p46 & 262144) == 0) {
            v1_11 = p36;
        } else {
            v1_11 = p17.commentEnable;
        }
        String v1_12;
        if ((p46 & 524288) == 0) {
            v1_12 = p37;
        } else {
            v1_12 = p17.commentRate;
        }
        String v1_13;
        if ((p46 & 1048576) == 0) {
            v1_13 = p38;
        } else {
            v1_13 = p17.commentType;
        }
        String v1_1;
        if ((p46 & 2097152) == 0) {
            v1_1 = p39;
        } else {
            v1_1 = p17.commentContent;
        }
        String v1_2;
        if ((p46 & 4194304) == 0) {
            v1_2 = p40;
        } else {
            v1_2 = p17.dmEnable;
        }
        String v1_3;
        if ((p46 & 8388608) == 0) {
            v1_3 = p41;
        } else {
            v1_3 = p17.dmRate;
        }
        String v1_4;
        if ((p46 & 16777216) == 0) {
            v1_4 = p42;
        } else {
            v1_4 = p17.dmSkipEnterprise;
        }
        String v1_5;
        if ((p46 & 33554432) == 0) {
            v1_5 = p43;
        } else {
            v1_5 = p17.dmSkipReplied;
        }
        String v1_6;
        if ((p46 & 67108864) == 0) {
            v1_6 = p44;
        } else {
            v1_6 = p17.dmType;
        }
        int v46_1;
        String v45_1;
        if ((p46 & 134217728) == 0) {
            v46_1 = p45;
            v45_1 = v1_6;
        } else {
            v45_1 = v1_6;
            v46_1 = p17.dmContent;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_8, v1_9, v1_10, v1_11, v1_12, v1_13, v1_1, v1_2, v1_3, v1_4, v1_5, v45_1, v46_1);
    }

    public final Integer component1()
    {
        return this.id;
    }

    public final int component10()
    {
        return this.shareRate;
    }

    public final int component11()
    {
        return this.followAfterInteractRate;
    }

    public final int component12()
    {
        return this.browseDurationMin;
    }

    public final int component13()
    {
        return this.browseDurationMax;
    }

    public final int component14()
    {
        return this.liveEnable;
    }

    public final int component15()
    {
        return this.liveStayMin;
    }

    public final int component16()
    {
        return this.liveStayMax;
    }

    public final int component17()
    {
        return this.liveLikeWave;
    }

    public final int component18()
    {
        return this.liveFollowRate;
    }

    public final int component19()
    {
        return this.commentEnable;
    }

    public final String component2()
    {
        return this.platform;
    }

    public final int component20()
    {
        return this.commentRate;
    }

    public final int component21()
    {
        return this.commentType;
    }

    public final String component22()
    {
        return this.commentContent;
    }

    public final int component23()
    {
        return this.dmEnable;
    }

    public final int component24()
    {
        return this.dmRate;
    }

    public final int component25()
    {
        return this.dmSkipEnterprise;
    }

    public final int component26()
    {
        return this.dmSkipReplied;
    }

    public final int component27()
    {
        return this.dmType;
    }

    public final String component28()
    {
        return this.dmContent;
    }

    public final int component3()
    {
        return this.discoverRecommend;
    }

    public final int component4()
    {
        return this.discoverVideoViewCount;
    }

    public final int component5()
    {
        return this.keywordSearch;
    }

    public final String component6()
    {
        return this.keywordList;
    }

    public final int component7()
    {
        return this.keywordViewCount;
    }

    public final int component8()
    {
        return this.likeRate;
    }

    public final int component9()
    {
        return this.collectRate;
    }

    public final com.yunke.repository.model.TiktokGrowUpSettingEntity copy(Integer p30, String p31, int p32, int p33, int p34, String p35, int p36, int p37, int p38, int p39, int p40, int p41, int p42, int p43, int p44, int p45, int p46, int p47, int p48, int p49, int p50, String p51, int p52, int p53, int p54, int p55, int p56, String p57)
    {
        return new com.yunke.repository.model.TiktokGrowUpSettingEntity(p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, p42, p43, p44, p45, p46, p47, p48, p49, p50, p51, p52, p53, p54, p55, p56, p57);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TiktokGrowUpSettingEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).platform)) {
                        if (this.discoverRecommend == ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).discoverRecommend) {
                            if (this.discoverVideoViewCount == ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).discoverVideoViewCount) {
                                if (this.keywordSearch == ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).keywordSearch) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.keywordList, ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).keywordList)) {
                                        if (this.keywordViewCount == ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).keywordViewCount) {
                                            if (this.likeRate == ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).likeRate) {
                                                if (this.collectRate == ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).collectRate) {
                                                    if (this.shareRate == ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).shareRate) {
                                                        if (this.followAfterInteractRate == ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).followAfterInteractRate) {
                                                            if (this.browseDurationMin == ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).browseDurationMin) {
                                                                if (this.browseDurationMax == ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).browseDurationMax) {
                                                                    if (this.liveEnable == ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).liveEnable) {
                                                                        if (this.liveStayMin == ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).liveStayMin) {
                                                                            if (this.liveStayMax == ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).liveStayMax) {
                                                                                if (this.liveLikeWave == ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).liveLikeWave) {
                                                                                    if (this.liveFollowRate == ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).liveFollowRate) {
                                                                                        if (this.commentEnable == ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).commentEnable) {
                                                                                            if (this.commentRate == ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).commentRate) {
                                                                                                if (this.commentType == ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).commentType) {
                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.commentContent, ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).commentContent)) {
                                                                                                        if (this.dmEnable == ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).dmEnable) {
                                                                                                            if (this.dmRate == ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).dmRate) {
                                                                                                                if (this.dmSkipEnterprise == ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).dmSkipEnterprise) {
                                                                                                                    if (this.dmSkipReplied == ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).dmSkipReplied) {
                                                                                                                        if (this.dmType == ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).dmType) {
                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.dmContent, ((com.yunke.repository.model.TiktokGrowUpSettingEntity) p5).dmContent)) {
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

    public final int getBrowseDurationMax()
    {
        return this.browseDurationMax;
    }

    public final int getBrowseDurationMin()
    {
        return this.browseDurationMin;
    }

    public final int getCollectRate()
    {
        return this.collectRate;
    }

    public final String getCommentContent()
    {
        return this.commentContent;
    }

    public final int getCommentEnable()
    {
        return this.commentEnable;
    }

    public final int getCommentRate()
    {
        return this.commentRate;
    }

    public final int getCommentType()
    {
        return this.commentType;
    }

    public final int getDiscoverRecommend()
    {
        return this.discoverRecommend;
    }

    public final int getDiscoverVideoViewCount()
    {
        return this.discoverVideoViewCount;
    }

    public final String getDmContent()
    {
        return this.dmContent;
    }

    public final int getDmEnable()
    {
        return this.dmEnable;
    }

    public final int getDmRate()
    {
        return this.dmRate;
    }

    public final int getDmSkipEnterprise()
    {
        return this.dmSkipEnterprise;
    }

    public final int getDmSkipReplied()
    {
        return this.dmSkipReplied;
    }

    public final int getDmType()
    {
        return this.dmType;
    }

    public final int getFollowAfterInteractRate()
    {
        return this.followAfterInteractRate;
    }

    public final Integer getId()
    {
        return this.id;
    }

    public final String getKeywordList()
    {
        return this.keywordList;
    }

    public final int getKeywordSearch()
    {
        return this.keywordSearch;
    }

    public final int getKeywordViewCount()
    {
        return this.keywordViewCount;
    }

    public final int getLikeRate()
    {
        return this.likeRate;
    }

    public final int getLiveEnable()
    {
        return this.liveEnable;
    }

    public final int getLiveFollowRate()
    {
        return this.liveFollowRate;
    }

    public final int getLiveLikeWave()
    {
        return this.liveLikeWave;
    }

    public final int getLiveStayMax()
    {
        return this.liveStayMax;
    }

    public final int getLiveStayMin()
    {
        return this.liveStayMin;
    }

    public final String getPlatform()
    {
        return this.platform;
    }

    public final int getShareRate()
    {
        return this.shareRate;
    }

    public int hashCode()
    {
        int v0_30;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_30 = v0_0.hashCode();
        } else {
            v0_30 = 0;
        }
        String v2_0;
        int v0_39 = (v0_30 * 31);
        String v2_40 = this.platform;
        if (v2_40 != null) {
            v2_0 = v2_40.hashCode();
        } else {
            v2_0 = 0;
        }
        String v2_25;
        int v0_26 = ((((((((v0_39 + v2_0) * 31) + Integer.hashCode(this.discoverRecommend)) * 31) + Integer.hashCode(this.discoverVideoViewCount)) * 31) + Integer.hashCode(this.keywordSearch)) * 31);
        String v2_24 = this.keywordList;
        if (v2_24 != null) {
            v2_25 = v2_24.hashCode();
        } else {
            v2_25 = 0;
        }
        String v2_6;
        int v0_5 = ((((((((((((((((((((((((((((((((v0_26 + v2_25) * 31) + Integer.hashCode(this.keywordViewCount)) * 31) + Integer.hashCode(this.likeRate)) * 31) + Integer.hashCode(this.collectRate)) * 31) + Integer.hashCode(this.shareRate)) * 31) + Integer.hashCode(this.followAfterInteractRate)) * 31) + Integer.hashCode(this.browseDurationMin)) * 31) + Integer.hashCode(this.browseDurationMax)) * 31) + Integer.hashCode(this.liveEnable)) * 31) + Integer.hashCode(this.liveStayMin)) * 31) + Integer.hashCode(this.liveStayMax)) * 31) + Integer.hashCode(this.liveLikeWave)) * 31) + Integer.hashCode(this.liveFollowRate)) * 31) + Integer.hashCode(this.commentEnable)) * 31) + Integer.hashCode(this.commentRate)) * 31) + Integer.hashCode(this.commentType)) * 31);
        String v2_5 = this.commentContent;
        if (v2_5 != null) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v0_19 = ((((((((((((v0_5 + v2_6) * 31) + Integer.hashCode(this.dmEnable)) * 31) + Integer.hashCode(this.dmRate)) * 31) + Integer.hashCode(this.dmSkipEnterprise)) * 31) + Integer.hashCode(this.dmSkipReplied)) * 31) + Integer.hashCode(this.dmType)) * 31);
        String v2_18 = this.dmContent;
        if (v2_18 != null) {
            v1 = v2_18.hashCode();
        }
        return (v0_19 + v1);
    }

    public final void setBrowseDurationMax(int p1)
    {
        this.browseDurationMax = p1;
        return;
    }

    public final void setBrowseDurationMin(int p1)
    {
        this.browseDurationMin = p1;
        return;
    }

    public final void setCollectRate(int p1)
    {
        this.collectRate = p1;
        return;
    }

    public final void setCommentContent(String p1)
    {
        this.commentContent = p1;
        return;
    }

    public final void setCommentEnable(int p1)
    {
        this.commentEnable = p1;
        return;
    }

    public final void setCommentRate(int p1)
    {
        this.commentRate = p1;
        return;
    }

    public final void setCommentType(int p1)
    {
        this.commentType = p1;
        return;
    }

    public final void setDiscoverRecommend(int p1)
    {
        this.discoverRecommend = p1;
        return;
    }

    public final void setDiscoverVideoViewCount(int p1)
    {
        this.discoverVideoViewCount = p1;
        return;
    }

    public final void setDmContent(String p1)
    {
        this.dmContent = p1;
        return;
    }

    public final void setDmEnable(int p1)
    {
        this.dmEnable = p1;
        return;
    }

    public final void setDmRate(int p1)
    {
        this.dmRate = p1;
        return;
    }

    public final void setDmSkipEnterprise(int p1)
    {
        this.dmSkipEnterprise = p1;
        return;
    }

    public final void setDmSkipReplied(int p1)
    {
        this.dmSkipReplied = p1;
        return;
    }

    public final void setDmType(int p1)
    {
        this.dmType = p1;
        return;
    }

    public final void setFollowAfterInteractRate(int p1)
    {
        this.followAfterInteractRate = p1;
        return;
    }

    public final void setId(Integer p1)
    {
        this.id = p1;
        return;
    }

    public final void setKeywordList(String p1)
    {
        this.keywordList = p1;
        return;
    }

    public final void setKeywordSearch(int p1)
    {
        this.keywordSearch = p1;
        return;
    }

    public final void setKeywordViewCount(int p1)
    {
        this.keywordViewCount = p1;
        return;
    }

    public final void setLikeRate(int p1)
    {
        this.likeRate = p1;
        return;
    }

    public final void setLiveEnable(int p1)
    {
        this.liveEnable = p1;
        return;
    }

    public final void setLiveFollowRate(int p1)
    {
        this.liveFollowRate = p1;
        return;
    }

    public final void setLiveLikeWave(int p1)
    {
        this.liveLikeWave = p1;
        return;
    }

    public final void setLiveStayMax(int p1)
    {
        this.liveStayMax = p1;
        return;
    }

    public final void setLiveStayMin(int p1)
    {
        this.liveStayMin = p1;
        return;
    }

    public final void setPlatform(String p1)
    {
        this.platform = p1;
        return;
    }

    public final void setShareRate(int p1)
    {
        this.shareRate = p1;
        return;
    }

    public String toString()
    {
        String v1_0 = this.id;
        String v2 = this.platform;
        int v3 = this.discoverRecommend;
        int v4 = this.discoverVideoViewCount;
        int v5 = this.keywordSearch;
        String v6 = this.keywordList;
        int v7 = this.keywordViewCount;
        int v8 = this.likeRate;
        int v9 = this.collectRate;
        int v10 = this.shareRate;
        int v11 = this.followAfterInteractRate;
        int v12 = this.browseDurationMin;
        int v13 = this.browseDurationMax;
        int v14 = this.liveEnable;
        int v16 = this.liveStayMin;
        int v17 = this.liveStayMax;
        int v18 = this.liveLikeWave;
        int v19 = this.liveFollowRate;
        int v20 = this.commentEnable;
        int v21 = this.commentRate;
        int v22 = this.commentType;
        String v23 = this.commentContent;
        int v24 = this.dmEnable;
        int v25 = this.dmRate;
        int v26 = this.dmSkipEnterprise;
        int v27 = this.dmSkipReplied;
        int v28 = this.dmType;
        String v15_13 = this.dmContent;
        String v0_3 = new StringBuilder();
        String v29 = v15_13;
        v0_3.append("TiktokGrowUpSettingEntity(id=");
        v0_3.append(v1_0);
        v0_3.append(", platform=");
        v0_3.append(v2);
        v0_3.append(", discoverRecommend=");
        v0_3.append(v3);
        v0_3.append(", discoverVideoViewCount=");
        v0_3.append(v4);
        v0_3.append(", keywordSearch=");
        v0_3.append(v5);
        v0_3.append(", keywordList=");
        v0_3.append(v6);
        v0_3.append(", keywordViewCount=");
        v0_3.append(v7);
        v0_3.append(", likeRate=");
        v0_3.append(v8);
        v0_3.append(", collectRate=");
        v0_3.append(v9);
        v0_3.append(", shareRate=");
        v0_3.append(v10);
        v0_3.append(", followAfterInteractRate=");
        v0_3.append(v11);
        v0_3.append(", browseDurationMin=");
        v0_3.append(v12);
        v0_3.append(", browseDurationMax=");
        v0_3.append(v13);
        v0_3.append(", liveEnable=");
        v0_3.append(v14);
        v0_3.append(", liveStayMin=");
        v0_3.append(v16);
        v0_3.append(", liveStayMax=");
        v0_3.append(v17);
        v0_3.append(", liveLikeWave=");
        v0_3.append(v18);
        v0_3.append(", liveFollowRate=");
        v0_3.append(v19);
        v0_3.append(", commentEnable=");
        v0_3.append(v20);
        v0_3.append(", commentRate=");
        v0_3.append(v21);
        v0_3.append(", commentType=");
        v0_3.append(v22);
        v0_3.append(", commentContent=");
        v0_3.append(v23);
        v0_3.append(", dmEnable=");
        v0_3.append(v24);
        v0_3.append(", dmRate=");
        v0_3.append(v25);
        v0_3.append(", dmSkipEnterprise=");
        v0_3.append(v26);
        v0_3.append(", dmSkipReplied=");
        v0_3.append(v27);
        v0_3.append(", dmType=");
        v0_3.append(v28);
        v0_3.append(", dmContent=");
        v0_3.append(v29);
        v0_3.append(")");
        return v0_3.toString();
    }
}
