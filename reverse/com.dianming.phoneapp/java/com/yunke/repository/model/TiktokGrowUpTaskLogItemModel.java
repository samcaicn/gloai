package com.yunke.repository.model;
public final class TiktokGrowUpTaskLogItemModel {
    private String commentContent;
    private String contentType;
    private String dmContent;
    private String executeType;
    private String executorThirdUserId;
    private String executorThirdUserNickname;
    private Integer isCollect;
    private Integer isFollow;
    private Integer isLike;
    private Integer isShare;
    private Integer liveLikeCount;
    private String thirdUserId;
    private String thirdUserNickname;
    private String title;

    public TiktokGrowUpTaskLogItemModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16383, 0);
        return;
    }

    public TiktokGrowUpTaskLogItemModel(String p1, String p2, String p3, Integer p4, Integer p5, Integer p6, Integer p7, String p8, String p9, String p10, String p11, String p12, String p13, Integer p14)
    {
        this.title = p1;
        this.thirdUserId = p2;
        this.thirdUserNickname = p3;
        this.isLike = p4;
        this.isFollow = p5;
        this.isCollect = p6;
        this.isShare = p7;
        this.commentContent = p8;
        this.dmContent = p9;
        this.executeType = p10;
        this.executorThirdUserId = p11;
        this.executorThirdUserNickname = p12;
        this.contentType = p13;
        this.liveLikeCount = p14;
        return;
    }

    public synthetic TiktokGrowUpTaskLogItemModel(String p16, String p17, String p18, Integer p19, Integer p20, Integer p21, Integer p22, String p23, String p24, String p25, String p26, String p27, String p28, Integer p29, int p30, kotlin.jvm.internal.DefaultConstructorMarker p31)
    {
        String v1_1;
        if ((p30 & 1) == 0) {
            v1_1 = p16;
        } else {
            v1_1 = 0;
        }
        String v3_1;
        if ((p30 & 2) == 0) {
            v3_1 = p17;
        } else {
            v3_1 = 0;
        }
        String v4_1;
        if ((p30 & 4) == 0) {
            v4_1 = p18;
        } else {
            v4_1 = 0;
        }
        Integer v5_1;
        if ((p30 & 8) == 0) {
            v5_1 = p19;
        } else {
            v5_1 = 0;
        }
        Integer v6_1;
        if ((p30 & 16) == 0) {
            v6_1 = p20;
        } else {
            v6_1 = 0;
        }
        Integer v7_1;
        if ((p30 & 32) == 0) {
            v7_1 = p21;
        } else {
            v7_1 = 0;
        }
        Integer v8_1;
        if ((p30 & 64) == 0) {
            v8_1 = p22;
        } else {
            v8_1 = 0;
        }
        String v9_1;
        if ((p30 & 128) == 0) {
            v9_1 = p23;
        } else {
            v9_1 = 0;
        }
        String v10_1;
        if ((p30 & 256) == 0) {
            v10_1 = p24;
        } else {
            v10_1 = 0;
        }
        String v11_1;
        if ((p30 & 512) == 0) {
            v11_1 = p25;
        } else {
            v11_1 = 0;
        }
        String v12_1;
        if ((p30 & 1024) == 0) {
            v12_1 = p26;
        } else {
            v12_1 = 0;
        }
        String v13_1;
        if ((p30 & 2048) == 0) {
            v13_1 = p27;
        } else {
            v13_1 = 0;
        }
        String v14_1;
        if ((p30 & 4096) == 0) {
            v14_1 = p28;
        } else {
            v14_1 = 0;
        }
        Integer v30_1;
        if ((p30 & 8192) == 0) {
            v30_1 = p29;
        } else {
            v30_1 = 0;
        }
        this(v1_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v30_1);
        return;
    }

    public static synthetic com.yunke.repository.model.TiktokGrowUpTaskLogItemModel copy$default(com.yunke.repository.model.TiktokGrowUpTaskLogItemModel p14, String p15, String p16, String p17, Integer p18, Integer p19, Integer p20, Integer p21, String p22, String p23, String p24, String p25, String p26, String p27, Integer p28, int p29, Object p30)
    {
        String v1_1;
        if ((p29 & 1) == 0) {
            v1_1 = p15;
        } else {
            v1_1 = p14.title;
        }
        String v2_1;
        if ((p29 & 2) == 0) {
            v2_1 = p16;
        } else {
            v2_1 = p14.thirdUserId;
        }
        String v3_0;
        if ((p29 & 4) == 0) {
            v3_0 = p17;
        } else {
            v3_0 = p14.thirdUserNickname;
        }
        Integer v4_1;
        if ((p29 & 8) == 0) {
            v4_1 = p18;
        } else {
            v4_1 = p14.isLike;
        }
        Integer v5_1;
        if ((p29 & 16) == 0) {
            v5_1 = p19;
        } else {
            v5_1 = p14.isFollow;
        }
        Integer v6_1;
        if ((p29 & 32) == 0) {
            v6_1 = p20;
        } else {
            v6_1 = p14.isCollect;
        }
        Integer v7_1;
        if ((p29 & 64) == 0) {
            v7_1 = p21;
        } else {
            v7_1 = p14.isShare;
        }
        String v8_1;
        if ((p29 & 128) == 0) {
            v8_1 = p22;
        } else {
            v8_1 = p14.commentContent;
        }
        String v9_1;
        if ((p29 & 256) == 0) {
            v9_1 = p23;
        } else {
            v9_1 = p14.dmContent;
        }
        String v10_1;
        if ((p29 & 512) == 0) {
            v10_1 = p24;
        } else {
            v10_1 = p14.executeType;
        }
        String v11_1;
        if ((p29 & 1024) == 0) {
            v11_1 = p25;
        } else {
            v11_1 = p14.executorThirdUserId;
        }
        String v12_1;
        if ((p29 & 2048) == 0) {
            v12_1 = p26;
        } else {
            v12_1 = p14.executorThirdUserNickname;
        }
        String v13_1;
        if ((p29 & 4096) == 0) {
            v13_1 = p27;
        } else {
            v13_1 = p14.contentType;
        }
        Integer v29_1;
        if ((p29 & 8192) == 0) {
            v29_1 = p28;
        } else {
            v29_1 = p14.liveLikeCount;
        }
        return p14.copy(v1_1, v2_1, v3_0, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v29_1);
    }

    public final String component1()
    {
        return this.title;
    }

    public final String component10()
    {
        return this.executeType;
    }

    public final String component11()
    {
        return this.executorThirdUserId;
    }

    public final String component12()
    {
        return this.executorThirdUserNickname;
    }

    public final String component13()
    {
        return this.contentType;
    }

    public final Integer component14()
    {
        return this.liveLikeCount;
    }

    public final String component2()
    {
        return this.thirdUserId;
    }

    public final String component3()
    {
        return this.thirdUserNickname;
    }

    public final Integer component4()
    {
        return this.isLike;
    }

    public final Integer component5()
    {
        return this.isFollow;
    }

    public final Integer component6()
    {
        return this.isCollect;
    }

    public final Integer component7()
    {
        return this.isShare;
    }

    public final String component8()
    {
        return this.commentContent;
    }

    public final String component9()
    {
        return this.dmContent;
    }

    public final com.yunke.repository.model.TiktokGrowUpTaskLogItemModel copy(String p16, String p17, String p18, Integer p19, Integer p20, Integer p21, Integer p22, String p23, String p24, String p25, String p26, String p27, String p28, Integer p29)
    {
        return new com.yunke.repository.model.TiktokGrowUpTaskLogItemModel(p16, p17, p18, p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TiktokGrowUpTaskLogItemModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) p5).title)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserId, ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) p5).thirdUserId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserNickname, ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) p5).thirdUserNickname)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.isLike, ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) p5).isLike)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.isFollow, ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) p5).isFollow)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.isCollect, ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) p5).isCollect)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.isShare, ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) p5).isShare)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.commentContent, ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) p5).commentContent)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.dmContent, ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) p5).dmContent)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.executeType, ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) p5).executeType)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.executorThirdUserId, ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) p5).executorThirdUserId)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.executorThirdUserNickname, ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) p5).executorThirdUserNickname)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.contentType, ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) p5).contentType)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.liveLikeCount, ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) p5).liveLikeCount)) {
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

    public final String getCommentContent()
    {
        return this.commentContent;
    }

    public final String getContentType()
    {
        return this.contentType;
    }

    public final String getDmContent()
    {
        return this.dmContent;
    }

    public final String getExecuteType()
    {
        return this.executeType;
    }

    public final String getExecutorThirdUserId()
    {
        return this.executorThirdUserId;
    }

    public final String getExecutorThirdUserNickname()
    {
        return this.executorThirdUserNickname;
    }

    public final Integer getLiveLikeCount()
    {
        return this.liveLikeCount;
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
        int v0_9;
        int v0_0 = this.title;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        Integer v2_0;
        int v0_16 = (v0_9 * 31);
        Integer v2_17 = this.thirdUserId;
        if (v2_17 != null) {
            v2_0 = v2_17.hashCode();
        } else {
            v2_0 = 0;
        }
        Integer v2_2;
        int v0_2 = ((v0_16 + v2_0) * 31);
        Integer v2_1 = this.thirdUserNickname;
        if (v2_1 != null) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        Integer v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        Integer v2_3 = this.isLike;
        if (v2_3 != null) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        Integer v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        Integer v2_5 = this.isFollow;
        if (v2_5 != null) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        Integer v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        Integer v2_7 = this.isCollect;
        if (v2_7 != null) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        Integer v2_10;
        int v0_11 = ((v0_8 + v2_8) * 31);
        Integer v2_9 = this.isShare;
        if (v2_9 != null) {
            v2_10 = v2_9.hashCode();
        } else {
            v2_10 = 0;
        }
        Integer v2_12;
        int v0_13 = ((v0_11 + v2_10) * 31);
        Integer v2_11 = this.commentContent;
        if (v2_11 != null) {
            v2_12 = v2_11.hashCode();
        } else {
            v2_12 = 0;
        }
        Integer v2_14;
        int v0_15 = ((v0_13 + v2_12) * 31);
        Integer v2_13 = this.dmContent;
        if (v2_13 != null) {
            v2_14 = v2_13.hashCode();
        } else {
            v2_14 = 0;
        }
        Integer v2_16;
        int v0_18 = ((v0_15 + v2_14) * 31);
        Integer v2_15 = this.executeType;
        if (v2_15 != null) {
            v2_16 = v2_15.hashCode();
        } else {
            v2_16 = 0;
        }
        Integer v2_19;
        int v0_20 = ((v0_18 + v2_16) * 31);
        Integer v2_18 = this.executorThirdUserId;
        if (v2_18 != null) {
            v2_19 = v2_18.hashCode();
        } else {
            v2_19 = 0;
        }
        Integer v2_21;
        int v0_22 = ((v0_20 + v2_19) * 31);
        Integer v2_20 = this.executorThirdUserNickname;
        if (v2_20 != null) {
            v2_21 = v2_20.hashCode();
        } else {
            v2_21 = 0;
        }
        Integer v2_23;
        int v0_24 = ((v0_22 + v2_21) * 31);
        Integer v2_22 = this.contentType;
        if (v2_22 != null) {
            v2_23 = v2_22.hashCode();
        } else {
            v2_23 = 0;
        }
        int v0_26 = ((v0_24 + v2_23) * 31);
        Integer v2_24 = this.liveLikeCount;
        if (v2_24 != null) {
            v1 = v2_24.hashCode();
        }
        return (v0_26 + v1);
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

    public final void setDmContent(String p1)
    {
        this.dmContent = p1;
        return;
    }

    public final void setExecuteType(String p1)
    {
        this.executeType = p1;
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

    public final void setLike(Integer p1)
    {
        this.isLike = p1;
        return;
    }

    public final void setLiveLikeCount(Integer p1)
    {
        this.liveLikeCount = p1;
        return;
    }

    public final void setShare(Integer p1)
    {
        this.isShare = p1;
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
        String v1 = this.title;
        String v2 = this.thirdUserId;
        String v3 = this.thirdUserNickname;
        Integer v4 = this.isLike;
        Integer v5 = this.isFollow;
        Integer v6 = this.isCollect;
        Integer v7 = this.isShare;
        String v8 = this.commentContent;
        String v9 = this.dmContent;
        String v10 = this.executeType;
        String v11 = this.executorThirdUserId;
        String v12 = this.executorThirdUserNickname;
        String v13 = this.contentType;
        Integer v14 = this.liveLikeCount;
        StringBuilder v15_1 = new StringBuilder();
        v15_1.append("TiktokGrowUpTaskLogItemModel(title=");
        v15_1.append(v1);
        v15_1.append(", thirdUserId=");
        v15_1.append(v2);
        v15_1.append(", thirdUserNickname=");
        v15_1.append(v3);
        v15_1.append(", isLike=");
        v15_1.append(v4);
        v15_1.append(", isFollow=");
        v15_1.append(v5);
        v15_1.append(", isCollect=");
        v15_1.append(v6);
        v15_1.append(", isShare=");
        v15_1.append(v7);
        v15_1.append(", commentContent=");
        v15_1.append(v8);
        v15_1.append(", dmContent=");
        v15_1.append(v9);
        v15_1.append(", executeType=");
        v15_1.append(v10);
        v15_1.append(", executorThirdUserId=");
        v15_1.append(v11);
        v15_1.append(", executorThirdUserNickname=");
        v15_1.append(v12);
        v15_1.append(", contentType=");
        v15_1.append(v13);
        v15_1.append(", liveLikeCount=");
        v15_1.append(v14);
        v15_1.append(")");
        return v15_1.toString();
    }
}
