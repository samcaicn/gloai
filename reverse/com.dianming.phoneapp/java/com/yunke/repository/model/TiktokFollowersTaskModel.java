package com.yunke.repository.model;
public final class TiktokFollowersTaskModel {
    private String batchId;
    private String commentFilterWords;
    private int followFrequency;
    private int followMax;
    private int followMethod;
    private int followMin;
    private String followSource;
    private int frequencyLeft;
    private int frequencyRight;
    private java.util.List keywords;
    private int likeFrequency;
    private int messageFrequency;
    private String platform;
    private int pmMethod;
    private String pmScript;
    private String searchPersonName;
    private String target;
    private int type;

    public TiktokFollowersTaskModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 262143, 0);
        return;
    }

    public TiktokFollowersTaskModel(String p9, int p10, int p11, int p12, int p13, int p14, int p15, String p16, String p17, String p18, String p19, String p20, int p21, int p22, int p23, int p24, String p25, java.util.List p26)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "target");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "searchPersonName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "batchId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "followSource");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "commentFilterWords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "pmScript");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "keywords");
        this.platform = p9;
        this.type = p10;
        this.likeFrequency = p11;
        this.followFrequency = p12;
        this.messageFrequency = p13;
        this.frequencyLeft = p14;
        this.frequencyRight = p15;
        this.target = p16;
        this.searchPersonName = p17;
        this.batchId = p18;
        this.followSource = p19;
        this.commentFilterWords = p20;
        this.followMethod = p21;
        this.followMax = p22;
        this.followMin = p23;
        this.pmMethod = p24;
        this.pmScript = p25;
        this.keywords = p26;
        return;
    }

    public synthetic TiktokFollowersTaskModel(String p19, int p20, int p21, int p22, int p23, int p24, int p25, String p26, String p27, String p28, String p29, String p30, int p31, int p32, int p33, int p34, String p35, java.util.List p36, int p37, kotlin.jvm.internal.DefaultConstructorMarker p38)
    {
        int v1_1;
        String v2 = "";
        if ((p37 & 1) == 0) {
            v1_1 = p19;
        } else {
            v1_1 = "";
        }
        int v3_0;
        int v4 = 1;
        if ((p37 & 2) == 0) {
            v3_0 = p20;
        } else {
            v3_0 = 1;
        }
        int v5_1;
        if ((p37 & 4) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = 1;
        }
        int v6_1;
        if ((p37 & 8) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = 1;
        }
        int v7_1;
        if ((p37 & 16) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = 1;
        }
        if ((p37 & 32) == 0) {
            v4 = p24;
        }
        int v8_2;
        if ((p37 & 64) == 0) {
            v8_2 = p25;
        } else {
            v8_2 = 3;
        }
        String v9_1;
        if ((p37 & 128) == 0) {
            v9_1 = p26;
        } else {
            v9_1 = "";
        }
        String v10_1;
        if ((p37 & 256) == 0) {
            v10_1 = p27;
        } else {
            v10_1 = "";
        }
        String v11_1;
        if ((p37 & 512) == 0) {
            v11_1 = p28;
        } else {
            v11_1 = "";
        }
        String v12_1;
        if ((p37 & 1024) == 0) {
            v12_1 = p29;
        } else {
            v12_1 = "";
        }
        String v13_1;
        if ((p37 & 2048) == 0) {
            v13_1 = p30;
        } else {
            v13_1 = "";
        }
        int v14_1;
        if ((p37 & 4096) == 0) {
            v14_1 = p31;
        } else {
            v14_1 = 2;
        }
        int v15_1;
        int v16 = 0;
        if ((p37 & 8192) == 0) {
            v15_1 = p32;
        } else {
            v15_1 = 0;
        }
        if ((p37 & 16384) == 0) {
            v16 = p33;
        }
        int v1_5;
        if ((32768 & p37) == 0) {
            v1_5 = p34;
        } else {
            v1_5 = 2;
        }
        if ((p37 & 65536) == 0) {
            v2 = p35;
        }
        java.util.List v37_1;
        if ((p37 & 131072) == 0) {
            v37_1 = p36;
        } else {
            v37_1 = new java.util.ArrayList();
        }
        this(v1_1, v3_0, v5_1, v6_1, v7_1, v4, v8_2, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16, v1_5, v2, v37_1);
        return;
    }

    public static synthetic com.yunke.repository.model.TiktokFollowersTaskModel copy$default(com.yunke.repository.model.TiktokFollowersTaskModel p17, String p18, int p19, int p20, int p21, int p22, int p23, int p24, String p25, String p26, String p27, String p28, String p29, int p30, int p31, int p32, int p33, String p34, java.util.List p35, int p36, Object p37)
    {
        int v2_1;
        if ((p36 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.platform;
        }
        int v3_1;
        if ((p36 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.type;
        }
        int v4_1;
        if ((p36 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.likeFrequency;
        }
        int v5_1;
        if ((p36 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.followFrequency;
        }
        int v6_1;
        if ((p36 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.messageFrequency;
        }
        int v7_1;
        if ((p36 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.frequencyLeft;
        }
        int v8_1;
        if ((p36 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.frequencyRight;
        }
        String v9_1;
        if ((p36 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.target;
        }
        String v10_1;
        if ((p36 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.searchPersonName;
        }
        String v11_1;
        if ((p36 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.batchId;
        }
        String v12_1;
        if ((p36 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.followSource;
        }
        String v13_1;
        if ((p36 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.commentFilterWords;
        }
        int v14_1;
        if ((p36 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.followMethod;
        }
        int v15_1;
        if ((p36 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.followMax;
        }
        int v2_3;
        if ((p36 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.followMin;
        }
        java.util.List v1_1;
        if ((p36 & 32768) == 0) {
            v1_1 = p33;
        } else {
            v1_1 = p17.pmMethod;
        }
        java.util.List v1_2;
        if ((p36 & 65536) == 0) {
            v1_2 = p34;
        } else {
            v1_2 = p17.pmScript;
        }
        String v36_1;
        java.util.List v35_1;
        if ((p36 & 131072) == 0) {
            v36_1 = p35;
            v35_1 = v1_2;
        } else {
            v35_1 = v1_2;
            v36_1 = p17.keywords;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_1, v35_1, v36_1);
    }

    public final String component1()
    {
        return this.platform;
    }

    public final String component10()
    {
        return this.batchId;
    }

    public final String component11()
    {
        return this.followSource;
    }

    public final String component12()
    {
        return this.commentFilterWords;
    }

    public final int component13()
    {
        return this.followMethod;
    }

    public final int component14()
    {
        return this.followMax;
    }

    public final int component15()
    {
        return this.followMin;
    }

    public final int component16()
    {
        return this.pmMethod;
    }

    public final String component17()
    {
        return this.pmScript;
    }

    public final java.util.List component18()
    {
        return this.keywords;
    }

    public final int component2()
    {
        return this.type;
    }

    public final int component3()
    {
        return this.likeFrequency;
    }

    public final int component4()
    {
        return this.followFrequency;
    }

    public final int component5()
    {
        return this.messageFrequency;
    }

    public final int component6()
    {
        return this.frequencyLeft;
    }

    public final int component7()
    {
        return this.frequencyRight;
    }

    public final String component8()
    {
        return this.target;
    }

    public final String component9()
    {
        return this.searchPersonName;
    }

    public final com.yunke.repository.model.TiktokFollowersTaskModel copy(String p21, int p22, int p23, int p24, int p25, int p26, int p27, String p28, String p29, String p30, String p31, String p32, int p33, int p34, int p35, int p36, String p37, java.util.List p38)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "target");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "searchPersonName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "batchId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "followSource");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "commentFilterWords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p37, "pmScript");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "keywords");
        return new com.yunke.repository.model.TiktokFollowersTaskModel(p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TiktokFollowersTaskModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.repository.model.TiktokFollowersTaskModel) p5).platform)) {
                    if (this.type == ((com.yunke.repository.model.TiktokFollowersTaskModel) p5).type) {
                        if (this.likeFrequency == ((com.yunke.repository.model.TiktokFollowersTaskModel) p5).likeFrequency) {
                            if (this.followFrequency == ((com.yunke.repository.model.TiktokFollowersTaskModel) p5).followFrequency) {
                                if (this.messageFrequency == ((com.yunke.repository.model.TiktokFollowersTaskModel) p5).messageFrequency) {
                                    if (this.frequencyLeft == ((com.yunke.repository.model.TiktokFollowersTaskModel) p5).frequencyLeft) {
                                        if (this.frequencyRight == ((com.yunke.repository.model.TiktokFollowersTaskModel) p5).frequencyRight) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.target, ((com.yunke.repository.model.TiktokFollowersTaskModel) p5).target)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.searchPersonName, ((com.yunke.repository.model.TiktokFollowersTaskModel) p5).searchPersonName)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.batchId, ((com.yunke.repository.model.TiktokFollowersTaskModel) p5).batchId)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.followSource, ((com.yunke.repository.model.TiktokFollowersTaskModel) p5).followSource)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.commentFilterWords, ((com.yunke.repository.model.TiktokFollowersTaskModel) p5).commentFilterWords)) {
                                                                if (this.followMethod == ((com.yunke.repository.model.TiktokFollowersTaskModel) p5).followMethod) {
                                                                    if (this.followMax == ((com.yunke.repository.model.TiktokFollowersTaskModel) p5).followMax) {
                                                                        if (this.followMin == ((com.yunke.repository.model.TiktokFollowersTaskModel) p5).followMin) {
                                                                            if (this.pmMethod == ((com.yunke.repository.model.TiktokFollowersTaskModel) p5).pmMethod) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.pmScript, ((com.yunke.repository.model.TiktokFollowersTaskModel) p5).pmScript)) {
                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.keywords, ((com.yunke.repository.model.TiktokFollowersTaskModel) p5).keywords)) {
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

    public final String getBatchId()
    {
        return this.batchId;
    }

    public final String getCommentFilterWords()
    {
        return this.commentFilterWords;
    }

    public final int getFollowFrequency()
    {
        return this.followFrequency;
    }

    public final int getFollowMax()
    {
        return this.followMax;
    }

    public final int getFollowMethod()
    {
        return this.followMethod;
    }

    public final int getFollowMin()
    {
        return this.followMin;
    }

    public final String getFollowSource()
    {
        return this.followSource;
    }

    public final int getFrequencyLeft()
    {
        return this.frequencyLeft;
    }

    public final int getFrequencyRight()
    {
        return this.frequencyRight;
    }

    public final java.util.List getKeywords()
    {
        return this.keywords;
    }

    public final int getLikeFrequency()
    {
        return this.likeFrequency;
    }

    public final int getMessageFrequency()
    {
        return this.messageFrequency;
    }

    public final String getPlatform()
    {
        return this.platform;
    }

    public final int getPmMethod()
    {
        return this.pmMethod;
    }

    public final String getPmScript()
    {
        return this.pmScript;
    }

    public final String getSearchPersonName()
    {
        return this.searchPersonName;
    }

    public final String getTarget()
    {
        return this.target;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return ((((((((((((((((((((((((((((((((((this.platform.hashCode() * 31) + Integer.hashCode(this.type)) * 31) + Integer.hashCode(this.likeFrequency)) * 31) + Integer.hashCode(this.followFrequency)) * 31) + Integer.hashCode(this.messageFrequency)) * 31) + Integer.hashCode(this.frequencyLeft)) * 31) + Integer.hashCode(this.frequencyRight)) * 31) + this.target.hashCode()) * 31) + this.searchPersonName.hashCode()) * 31) + this.batchId.hashCode()) * 31) + this.followSource.hashCode()) * 31) + this.commentFilterWords.hashCode()) * 31) + Integer.hashCode(this.followMethod)) * 31) + Integer.hashCode(this.followMax)) * 31) + Integer.hashCode(this.followMin)) * 31) + Integer.hashCode(this.pmMethod)) * 31) + this.pmScript.hashCode()) * 31) + this.keywords.hashCode());
    }

    public final void setBatchId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.batchId = p2;
        return;
    }

    public final void setCommentFilterWords(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.commentFilterWords = p2;
        return;
    }

    public final void setFollowFrequency(int p1)
    {
        this.followFrequency = p1;
        return;
    }

    public final void setFollowMax(int p1)
    {
        this.followMax = p1;
        return;
    }

    public final void setFollowMethod(int p1)
    {
        this.followMethod = p1;
        return;
    }

    public final void setFollowMin(int p1)
    {
        this.followMin = p1;
        return;
    }

    public final void setFollowSource(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.followSource = p2;
        return;
    }

    public final void setFrequencyLeft(int p1)
    {
        this.frequencyLeft = p1;
        return;
    }

    public final void setFrequencyRight(int p1)
    {
        this.frequencyRight = p1;
        return;
    }

    public final void setKeywords(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.keywords = p2;
        return;
    }

    public final void setLikeFrequency(int p1)
    {
        this.likeFrequency = p1;
        return;
    }

    public final void setMessageFrequency(int p1)
    {
        this.messageFrequency = p1;
        return;
    }

    public final void setPlatform(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.platform = p2;
        return;
    }

    public final void setPmMethod(int p1)
    {
        this.pmMethod = p1;
        return;
    }

    public final void setPmScript(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.pmScript = p2;
        return;
    }

    public final void setSearchPersonName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.searchPersonName = p2;
        return;
    }

    public final void setTarget(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.target = p2;
        return;
    }

    public final void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public String toString()
    {
        String v1_0 = this.platform;
        int v2 = this.type;
        int v3 = this.likeFrequency;
        int v4 = this.followFrequency;
        int v5 = this.messageFrequency;
        int v6 = this.frequencyLeft;
        int v7 = this.frequencyRight;
        String v8 = this.target;
        String v9 = this.searchPersonName;
        String v10 = this.batchId;
        String v11 = this.followSource;
        String v12 = this.commentFilterWords;
        int v13 = this.followMethod;
        int v14 = this.followMax;
        int v16 = this.followMin;
        int v17 = this.pmMethod;
        String v18 = this.pmScript;
        String v15_3 = this.keywords;
        String v0_2 = new StringBuilder();
        java.util.List v19 = v15_3;
        v0_2.append("TiktokFollowersTaskModel(platform=");
        v0_2.append(v1_0);
        v0_2.append(", type=");
        v0_2.append(v2);
        v0_2.append(", likeFrequency=");
        v0_2.append(v3);
        v0_2.append(", followFrequency=");
        v0_2.append(v4);
        v0_2.append(", messageFrequency=");
        v0_2.append(v5);
        v0_2.append(", frequencyLeft=");
        v0_2.append(v6);
        v0_2.append(", frequencyRight=");
        v0_2.append(v7);
        v0_2.append(", target=");
        v0_2.append(v8);
        v0_2.append(", searchPersonName=");
        v0_2.append(v9);
        v0_2.append(", batchId=");
        v0_2.append(v10);
        v0_2.append(", followSource=");
        v0_2.append(v11);
        v0_2.append(", commentFilterWords=");
        v0_2.append(v12);
        v0_2.append(", followMethod=");
        v0_2.append(v13);
        v0_2.append(", followMax=");
        v0_2.append(v14);
        v0_2.append(", followMin=");
        v0_2.append(v16);
        v0_2.append(", pmMethod=");
        v0_2.append(v17);
        v0_2.append(", pmScript=");
        v0_2.append(v18);
        v0_2.append(", keywords=");
        v0_2.append(v19);
        v0_2.append(")");
        return v0_2.toString();
    }
}
