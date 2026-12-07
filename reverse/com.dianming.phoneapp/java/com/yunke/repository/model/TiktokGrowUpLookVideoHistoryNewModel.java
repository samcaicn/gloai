package com.yunke.repository.model;
public final class TiktokGrowUpLookVideoHistoryNewModel {
    private String commentContent;
    private String contentType;
    private String createTime;
    private String dmContent;
    private String executorThirdUserId;
    private String executorThirdUserNickname;
    private String id;
    private Integer isCollect;
    private Integer isFollow;
    private Integer isLike;
    private Integer isShare;
    private String liveLikeCount;
    private String platform;
    private String source;
    private String thirdUserId;
    private String thirdUserNickname;
    private String title;

    public TiktokGrowUpLookVideoHistoryNewModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131071, 0);
        return;
    }

    public TiktokGrowUpLookVideoHistoryNewModel(String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, Integer p13, Integer p14, Integer p15, Integer p16, String p17, String p18, String p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "createTime");
        this.id = p3;
        this.platform = p4;
        this.source = p5;
        this.title = p6;
        this.contentType = p7;
        this.liveLikeCount = p8;
        this.thirdUserId = p9;
        this.executorThirdUserNickname = p10;
        this.executorThirdUserId = p11;
        this.thirdUserNickname = p12;
        this.isLike = p13;
        this.isFollow = p14;
        this.isCollect = p15;
        this.isShare = p16;
        this.commentContent = p17;
        this.dmContent = p18;
        this.createTime = p19;
        return;
    }

    public synthetic TiktokGrowUpLookVideoHistoryNewModel(String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, Integer p29, Integer p30, Integer p31, Integer p32, String p33, String p34, String p35, int p36, kotlin.jvm.internal.DefaultConstructorMarker p37)
    {
        String v1_1;
        if ((p36 & 1) == 0) {
            v1_1 = p19;
        } else {
            v1_1 = 0;
        }
        String v3_1;
        if ((p36 & 2) == 0) {
            v3_1 = p20;
        } else {
            v3_1 = 0;
        }
        String v4_0;
        if ((p36 & 4) == 0) {
            v4_0 = p21;
        } else {
            v4_0 = 0;
        }
        String v5_1;
        if ((p36 & 8) == 0) {
            v5_1 = p22;
        } else {
            v5_1 = 0;
        }
        String v6_1;
        if ((p36 & 16) == 0) {
            v6_1 = p23;
        } else {
            v6_1 = 0;
        }
        String v7_1;
        if ((p36 & 32) == 0) {
            v7_1 = p24;
        } else {
            v7_1 = 0;
        }
        String v8_1;
        if ((p36 & 64) == 0) {
            v8_1 = p25;
        } else {
            v8_1 = 0;
        }
        String v9_1;
        if ((p36 & 128) == 0) {
            v9_1 = p26;
        } else {
            v9_1 = 0;
        }
        String v10_1;
        if ((p36 & 256) == 0) {
            v10_1 = p27;
        } else {
            v10_1 = 0;
        }
        String v11_1;
        if ((p36 & 512) == 0) {
            v11_1 = p28;
        } else {
            v11_1 = 0;
        }
        Integer v12_1;
        if ((p36 & 1024) == 0) {
            v12_1 = p29;
        } else {
            v12_1 = 0;
        }
        Integer v13_1;
        if ((p36 & 2048) == 0) {
            v13_1 = p30;
        } else {
            v13_1 = 0;
        }
        Integer v14_1;
        if ((p36 & 4096) == 0) {
            v14_1 = p31;
        } else {
            v14_1 = 0;
        }
        Integer v15_1;
        if ((p36 & 8192) == 0) {
            v15_1 = p32;
        } else {
            v15_1 = 0;
        }
        String v2_1;
        if ((p36 & 16384) == 0) {
            v2_1 = p33;
        } else {
            v2_1 = 0;
        }
        String v16_2;
        if ((p36 & 32768) == 0) {
            v16_2 = p34;
        } else {
            v16_2 = 0;
        }
        String v36_1;
        if ((p36 & 65536) == 0) {
            v36_1 = p35;
        } else {
            v36_1 = "";
        }
        this(v1_1, v3_1, v4_0, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_1, v16_2, v36_1);
        return;
    }

    public static synthetic com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel copy$default(com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, Integer p28, Integer p29, Integer p30, Integer p31, String p32, String p33, String p34, int p35, Object p36)
    {
        String v2_1;
        if ((p35 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.id;
        }
        String v3_1;
        if ((p35 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.platform;
        }
        String v4_1;
        if ((p35 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.source;
        }
        String v5_1;
        if ((p35 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.title;
        }
        String v6_1;
        if ((p35 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.contentType;
        }
        String v7_1;
        if ((p35 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.liveLikeCount;
        }
        String v8_1;
        if ((p35 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.thirdUserId;
        }
        String v9_1;
        if ((p35 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.executorThirdUserNickname;
        }
        String v10_1;
        if ((p35 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.executorThirdUserId;
        }
        String v11_1;
        if ((p35 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.thirdUserNickname;
        }
        Integer v12_1;
        if ((p35 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.isLike;
        }
        Integer v13_1;
        if ((p35 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.isFollow;
        }
        Integer v14_1;
        if ((p35 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.isCollect;
        }
        Integer v15_1;
        if ((p35 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.isShare;
        }
        String v2_3;
        com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel v18_2 = v2_1;
        if ((p35 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.commentContent;
        }
        String v1_1;
        if ((p35 & 32768) == 0) {
            v1_1 = p33;
        } else {
            v1_1 = p17.dmContent;
        }
        String v20_1;
        String v28_1;
        Integer v29_1;
        String v33_1;
        String v21_1;
        com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel v18_1;
        String v23_1;
        String v24_1;
        String v34_1;
        String v27_1;
        Integer v32_1;
        com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel v19_1;
        String v22_1;
        String v35_1;
        String v25_1;
        Integer v31_1;
        String v26_1;
        Integer v30_1;
        if ((p35 & 65536) == 0) {
            v35_1 = p34;
            v34_1 = v1_1;
            v19_1 = v18_2;
            v18_1 = p17;
            v33_1 = v2_3;
            v20_1 = v3_1;
            v21_1 = v4_1;
            v22_1 = v5_1;
            v23_1 = v6_1;
            v24_1 = v7_1;
            v25_1 = v8_1;
            v26_1 = v9_1;
            v27_1 = v10_1;
            v28_1 = v11_1;
            v29_1 = v12_1;
            v30_1 = v13_1;
            v31_1 = v14_1;
            v32_1 = v15_1;
        } else {
            v34_1 = v1_1;
            v35_1 = p17.createTime;
            v33_1 = v2_3;
            v20_1 = v3_1;
            v21_1 = v4_1;
            v22_1 = v5_1;
            v23_1 = v6_1;
            v24_1 = v7_1;
            v25_1 = v8_1;
            v26_1 = v9_1;
            v27_1 = v10_1;
            v28_1 = v11_1;
            v29_1 = v12_1;
            v30_1 = v13_1;
            v31_1 = v14_1;
            v32_1 = v15_1;
            v19_1 = v18_2;
            v18_1 = p17;
        }
        return v18_1.copy(v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32_1, v33_1, v34_1, v35_1);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.thirdUserNickname;
    }

    public final Integer component11()
    {
        return this.isLike;
    }

    public final Integer component12()
    {
        return this.isFollow;
    }

    public final Integer component13()
    {
        return this.isCollect;
    }

    public final Integer component14()
    {
        return this.isShare;
    }

    public final String component15()
    {
        return this.commentContent;
    }

    public final String component16()
    {
        return this.dmContent;
    }

    public final String component17()
    {
        return this.createTime;
    }

    public final String component2()
    {
        return this.platform;
    }

    public final String component3()
    {
        return this.source;
    }

    public final String component4()
    {
        return this.title;
    }

    public final String component5()
    {
        return this.contentType;
    }

    public final String component6()
    {
        return this.liveLikeCount;
    }

    public final String component7()
    {
        return this.thirdUserId;
    }

    public final String component8()
    {
        return this.executorThirdUserNickname;
    }

    public final String component9()
    {
        return this.executorThirdUserId;
    }

    public final com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel copy(String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, Integer p30, Integer p31, Integer p32, Integer p33, String p34, String p35, String p36)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "createTime");
        return new com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel(p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel) p5).platform)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.source, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel) p5).source)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel) p5).title)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.contentType, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel) p5).contentType)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.liveLikeCount, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel) p5).liveLikeCount)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserId, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel) p5).thirdUserId)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.executorThirdUserNickname, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel) p5).executorThirdUserNickname)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.executorThirdUserId, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel) p5).executorThirdUserId)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserNickname, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel) p5).thirdUserNickname)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.isLike, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel) p5).isLike)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.isFollow, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel) p5).isFollow)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.isCollect, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel) p5).isCollect)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.isShare, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel) p5).isShare)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.commentContent, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel) p5).commentContent)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.dmContent, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel) p5).dmContent)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel) p5).createTime)) {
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
            return 1;
        }
    }

    public final String getCommentContent()
    {
        return this.commentContent;
    }

    public final String getContentType()
    {
        return this.contentType;
    }

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final String getDmContent()
    {
        return this.dmContent;
    }

    public final String getExecutorThirdUserId()
    {
        return this.executorThirdUserId;
    }

    public final String getExecutorThirdUserNickname()
    {
        return this.executorThirdUserNickname;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getLiveLikeCount()
    {
        return this.liveLikeCount;
    }

    public final String getPlatform()
    {
        return this.platform;
    }

    public final String getSource()
    {
        return this.source;
    }

    public final String getThirdUserId()
    {
        return this.thirdUserId;
    }

    public final String getThirdUserNickname()
    {
        return this.thirdUserNickname;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public int hashCode()
    {
        int v0_14;
        int v0_0 = this.id;
        int v1_0 = 0;
        if (v0_0 != 0) {
            v0_14 = v0_0.hashCode();
        } else {
            v0_14 = 0;
        }
        String v2_0;
        int v0_21 = (v0_14 * 31);
        String v2_19 = this.platform;
        if (v2_19 != null) {
            v2_0 = v2_19.hashCode();
        } else {
            v2_0 = 0;
        }
        String v2_4;
        int v0_7 = ((v0_21 + v2_0) * 31);
        String v2_3 = this.source;
        if (v2_3 != null) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        String v2_6;
        int v0_9 = ((v0_7 + v2_4) * 31);
        String v2_5 = this.title;
        if (v2_5 != null) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        String v2_8;
        int v0_11 = ((v0_9 + v2_6) * 31);
        String v2_7 = this.contentType;
        if (v2_7 != null) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        String v2_10;
        int v0_13 = ((v0_11 + v2_8) * 31);
        String v2_9 = this.liveLikeCount;
        if (v2_9 != null) {
            v2_10 = v2_9.hashCode();
        } else {
            v2_10 = 0;
        }
        String v2_12;
        int v0_16 = ((v0_13 + v2_10) * 31);
        String v2_11 = this.thirdUserId;
        if (v2_11 != null) {
            v2_12 = v2_11.hashCode();
        } else {
            v2_12 = 0;
        }
        String v2_14;
        int v0_18 = ((v0_16 + v2_12) * 31);
        String v2_13 = this.executorThirdUserNickname;
        if (v2_13 != null) {
            v2_14 = v2_13.hashCode();
        } else {
            v2_14 = 0;
        }
        String v2_16;
        int v0_20 = ((v0_18 + v2_14) * 31);
        String v2_15 = this.executorThirdUserId;
        if (v2_15 != null) {
            v2_16 = v2_15.hashCode();
        } else {
            v2_16 = 0;
        }
        String v2_18;
        int v0_23 = ((v0_20 + v2_16) * 31);
        String v2_17 = this.thirdUserNickname;
        if (v2_17 != null) {
            v2_18 = v2_17.hashCode();
        } else {
            v2_18 = 0;
        }
        String v2_21;
        int v0_25 = ((v0_23 + v2_18) * 31);
        String v2_20 = this.isLike;
        if (v2_20 != null) {
            v2_21 = v2_20.hashCode();
        } else {
            v2_21 = 0;
        }
        String v2_23;
        int v0_27 = ((v0_25 + v2_21) * 31);
        String v2_22 = this.isFollow;
        if (v2_22 != null) {
            v2_23 = v2_22.hashCode();
        } else {
            v2_23 = 0;
        }
        String v2_25;
        int v0_29 = ((v0_27 + v2_23) * 31);
        String v2_24 = this.isCollect;
        if (v2_24 != null) {
            v2_25 = v2_24.hashCode();
        } else {
            v2_25 = 0;
        }
        String v2_27;
        int v0_31 = ((v0_29 + v2_25) * 31);
        String v2_26 = this.isShare;
        if (v2_26 != null) {
            v2_27 = v2_26.hashCode();
        } else {
            v2_27 = 0;
        }
        String v2_1;
        int v0_33 = ((v0_31 + v2_27) * 31);
        String v2_28 = this.commentContent;
        if (v2_28 != null) {
            v2_1 = v2_28.hashCode();
        } else {
            v2_1 = 0;
        }
        int v0_2 = ((v0_33 + v2_1) * 31);
        String v2_2 = this.dmContent;
        if (v2_2 != null) {
            v1_0 = v2_2.hashCode();
        }
        return (((v0_2 + v1_0) * 31) + this.createTime.hashCode());
    }

    public final Integer isCollect()
    {
        return this.isCollect;
    }

    public final Integer isFollow()
    {
        return this.isFollow;
    }

    public final Integer isLike()
    {
        return this.isLike;
    }

    public final Integer isShare()
    {
        return this.isShare;
    }

    public final void setCollect(Integer p1)
    {
        this.isCollect = p1;
        return;
    }

    public final void setCommentContent(String p1)
    {
        this.commentContent = p1;
        return;
    }

    public final void setContentType(String p1)
    {
        this.contentType = p1;
        return;
    }

    public final void setCreateTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.createTime = p2;
        return;
    }

    public final void setDmContent(String p1)
    {
        this.dmContent = p1;
        return;
    }

    public final void setExecutorThirdUserId(String p1)
    {
        this.executorThirdUserId = p1;
        return;
    }

    public final void setExecutorThirdUserNickname(String p1)
    {
        this.executorThirdUserNickname = p1;
        return;
    }

    public final void setFollow(Integer p1)
    {
        this.isFollow = p1;
        return;
    }

    public final void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public final void setLike(Integer p1)
    {
        this.isLike = p1;
        return;
    }

    public final void setLiveLikeCount(String p1)
    {
        this.liveLikeCount = p1;
        return;
    }

    public final void setPlatform(String p1)
    {
        this.platform = p1;
        return;
    }

    public final void setShare(Integer p1)
    {
        this.isShare = p1;
        return;
    }

    public final void setSource(String p1)
    {
        this.source = p1;
        return;
    }

    public final void setThirdUserId(String p1)
    {
        this.thirdUserId = p1;
        return;
    }

    public final void setThirdUserNickname(String p1)
    {
        this.thirdUserNickname = p1;
        return;
    }

    public final void setTitle(String p1)
    {
        this.title = p1;
        return;
    }

    public String toString()
    {
        String v1_0 = this.id;
        String v2 = this.platform;
        String v3 = this.source;
        String v4 = this.title;
        String v5 = this.contentType;
        String v6 = this.liveLikeCount;
        String v7 = this.thirdUserId;
        String v8 = this.executorThirdUserNickname;
        String v9 = this.executorThirdUserId;
        String v10 = this.thirdUserNickname;
        Integer v11 = this.isLike;
        Integer v12 = this.isFollow;
        Integer v13 = this.isCollect;
        Integer v14 = this.isShare;
        String v16 = this.commentContent;
        String v17 = this.dmContent;
        String v15_2 = this.createTime;
        String v0_2 = new StringBuilder();
        String v18 = v15_2;
        v0_2.append("TiktokGrowUpLookVideoHistoryNewModel(id=");
        v0_2.append(v1_0);
        v0_2.append(", platform=");
        v0_2.append(v2);
        v0_2.append(", source=");
        v0_2.append(v3);
        v0_2.append(", title=");
        v0_2.append(v4);
        v0_2.append(", contentType=");
        v0_2.append(v5);
        v0_2.append(", liveLikeCount=");
        v0_2.append(v6);
        v0_2.append(", thirdUserId=");
        v0_2.append(v7);
        v0_2.append(", executorThirdUserNickname=");
        v0_2.append(v8);
        v0_2.append(", executorThirdUserId=");
        v0_2.append(v9);
        v0_2.append(", thirdUserNickname=");
        v0_2.append(v10);
        v0_2.append(", isLike=");
        v0_2.append(v11);
        v0_2.append(", isFollow=");
        v0_2.append(v12);
        v0_2.append(", isCollect=");
        v0_2.append(v13);
        v0_2.append(", isShare=");
        v0_2.append(v14);
        v0_2.append(", commentContent=");
        v0_2.append(v16);
        v0_2.append(", dmContent=");
        v0_2.append(v17);
        v0_2.append(", createTime=");
        v0_2.append(v18);
        v0_2.append(")");
        return v0_2.toString();
    }
}
