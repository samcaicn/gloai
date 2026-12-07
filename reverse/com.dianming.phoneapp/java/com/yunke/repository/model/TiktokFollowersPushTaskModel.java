package com.yunke.repository.model;
public final class TiktokFollowersPushTaskModel {
    private String batchId;
    private String comment;
    private String commentTime;
    private String createTime;
    private int customerType;
    private com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel executor;
    private int followSource;
    private com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel follower;
    private int isFollow;
    private String keywords;
    private String platform;
    private String reply;
    private String replyTime;
    private String target;
    private com.yunke.repository.model.TokerExecuteVideoModel video;

    public TiktokFollowersPushTaskModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
        return;
    }

    public TiktokFollowersPushTaskModel(String p4, String p5, int p6, int p7, String p8, String p9, String p10, String p11, String p12, String p13, com.yunke.repository.model.TokerExecuteVideoModel p14, com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel p15, com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel p16, int p17, String p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "batchId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "reply");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "replyTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "comment");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "commentTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "keywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "createTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "target");
        this.platform = p4;
        this.batchId = p5;
        this.followSource = p6;
        this.isFollow = p7;
        this.reply = p8;
        this.replyTime = p9;
        this.comment = p10;
        this.commentTime = p11;
        this.keywords = p12;
        this.createTime = p13;
        this.video = p14;
        this.executor = p15;
        this.follower = p16;
        this.customerType = p17;
        this.target = p18;
        return;
    }

    public synthetic TiktokFollowersPushTaskModel(String p17, String p18, int p19, int p20, String p21, String p22, String p23, String p24, String p25, String p26, com.yunke.repository.model.TokerExecuteVideoModel p27, com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel p28, com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel p29, int p30, String p31, int p32, kotlin.jvm.internal.DefaultConstructorMarker p33)
    {
        String v1_1;
        if ((p32 & 1) == 0) {
            v1_1 = p17;
        } else {
            v1_1 = "";
        }
        String v3_1;
        if ((p32 & 2) == 0) {
            v3_1 = p18;
        } else {
            v3_1 = "";
        }
        int v4_1;
        if ((p32 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = 1;
        }
        int v5_1;
        if ((p32 & 8) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = 0;
        }
        String v7_1;
        if ((p32 & 16) == 0) {
            v7_1 = p21;
        } else {
            v7_1 = "";
        }
        String v8_1;
        if ((p32 & 32) == 0) {
            v8_1 = p22;
        } else {
            v8_1 = "";
        }
        String v9_1;
        if ((p32 & 64) == 0) {
            v9_1 = p23;
        } else {
            v9_1 = "";
        }
        String v10_1;
        if ((p32 & 128) == 0) {
            v10_1 = p24;
        } else {
            v10_1 = "";
        }
        String v11_1;
        if ((p32 & 256) == 0) {
            v11_1 = p25;
        } else {
            v11_1 = "";
        }
        String v12_1;
        if ((p32 & 512) == 0) {
            v12_1 = p26;
        } else {
            v12_1 = "";
        }
        com.yunke.repository.model.TokerExecuteVideoModel v13_1;
        com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel v14 = 0;
        if ((p32 & 1024) == 0) {
            v13_1 = p27;
        } else {
            v13_1 = 0;
        }
        com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel v15_1;
        if ((p32 & 2048) == 0) {
            v15_1 = p28;
        } else {
            v15_1 = 0;
        }
        if ((p32 & 4096) == 0) {
            v14 = p29;
        }
        int v6_2;
        if ((p32 & 8192) == 0) {
            v6_2 = p30;
        } else {
            v6_2 = 0;
        }
        String v32_1;
        if ((p32 & 16384) == 0) {
            v32_1 = p31;
        } else {
            v32_1 = "";
        }
        this(v1_1, v3_1, v4_1, v5_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v15_1, v14, v6_2, v32_1);
        return;
    }

    public static synthetic com.yunke.repository.model.TiktokFollowersPushTaskModel copy$default(com.yunke.repository.model.TiktokFollowersPushTaskModel p16, String p17, String p18, int p19, int p20, String p21, String p22, String p23, String p24, String p25, String p26, com.yunke.repository.model.TokerExecuteVideoModel p27, com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel p28, com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel p29, int p30, String p31, int p32, Object p33)
    {
        String v2_1;
        if ((p32 & 1) == 0) {
            v2_1 = p17;
        } else {
            v2_1 = p16.platform;
        }
        String v3_1;
        if ((p32 & 2) == 0) {
            v3_1 = p18;
        } else {
            v3_1 = p16.batchId;
        }
        int v4_1;
        if ((p32 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = p16.followSource;
        }
        int v5_1;
        if ((p32 & 8) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = p16.isFollow;
        }
        String v6_1;
        if ((p32 & 16) == 0) {
            v6_1 = p21;
        } else {
            v6_1 = p16.reply;
        }
        String v7_1;
        if ((p32 & 32) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = p16.replyTime;
        }
        String v8_1;
        if ((p32 & 64) == 0) {
            v8_1 = p23;
        } else {
            v8_1 = p16.comment;
        }
        String v9_1;
        if ((p32 & 128) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = p16.commentTime;
        }
        String v10_1;
        if ((p32 & 256) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = p16.keywords;
        }
        String v11_1;
        if ((p32 & 512) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = p16.createTime;
        }
        com.yunke.repository.model.TokerExecuteVideoModel v12_1;
        if ((p32 & 1024) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = p16.video;
        }
        com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel v13_1;
        if ((p32 & 2048) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = p16.executor;
        }
        com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel v14_1;
        if ((p32 & 4096) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = p16.follower;
        }
        int v15_1;
        if ((p32 & 8192) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = p16.customerType;
        }
        String v32_1;
        if ((p32 & 16384) == 0) {
            v32_1 = p31;
        } else {
            v32_1 = p16.target;
        }
        return p16.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v32_1);
    }

    public final String component1()
    {
        return this.platform;
    }

    public final String component10()
    {
        return this.createTime;
    }

    public final com.yunke.repository.model.TokerExecuteVideoModel component11()
    {
        return this.video;
    }

    public final com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel component12()
    {
        return this.executor;
    }

    public final com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel component13()
    {
        return this.follower;
    }

    public final int component14()
    {
        return this.customerType;
    }

    public final String component15()
    {
        return this.target;
    }

    public final String component2()
    {
        return this.batchId;
    }

    public final int component3()
    {
        return this.followSource;
    }

    public final int component4()
    {
        return this.isFollow;
    }

    public final String component5()
    {
        return this.reply;
    }

    public final String component6()
    {
        return this.replyTime;
    }

    public final String component7()
    {
        return this.comment;
    }

    public final String component8()
    {
        return this.commentTime;
    }

    public final String component9()
    {
        return this.keywords;
    }

    public final com.yunke.repository.model.TiktokFollowersPushTaskModel copy(String p18, String p19, int p20, int p21, String p22, String p23, String p24, String p25, String p26, String p27, com.yunke.repository.model.TokerExecuteVideoModel p28, com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel p29, com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel p30, int p31, String p32)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "batchId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "reply");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "replyTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "comment");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "commentTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "keywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "createTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "target");
        return new com.yunke.repository.model.TiktokFollowersPushTaskModel(p18, p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TiktokFollowersPushTaskModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.repository.model.TiktokFollowersPushTaskModel) p5).platform)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.batchId, ((com.yunke.repository.model.TiktokFollowersPushTaskModel) p5).batchId)) {
                        if (this.followSource == ((com.yunke.repository.model.TiktokFollowersPushTaskModel) p5).followSource) {
                            if (this.isFollow == ((com.yunke.repository.model.TiktokFollowersPushTaskModel) p5).isFollow) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.reply, ((com.yunke.repository.model.TiktokFollowersPushTaskModel) p5).reply)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyTime, ((com.yunke.repository.model.TiktokFollowersPushTaskModel) p5).replyTime)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.comment, ((com.yunke.repository.model.TiktokFollowersPushTaskModel) p5).comment)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.commentTime, ((com.yunke.repository.model.TiktokFollowersPushTaskModel) p5).commentTime)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.keywords, ((com.yunke.repository.model.TiktokFollowersPushTaskModel) p5).keywords)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.repository.model.TiktokFollowersPushTaskModel) p5).createTime)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.video, ((com.yunke.repository.model.TiktokFollowersPushTaskModel) p5).video)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.executor, ((com.yunke.repository.model.TiktokFollowersPushTaskModel) p5).executor)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.follower, ((com.yunke.repository.model.TiktokFollowersPushTaskModel) p5).follower)) {
                                                                    if (this.customerType == ((com.yunke.repository.model.TiktokFollowersPushTaskModel) p5).customerType) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.target, ((com.yunke.repository.model.TiktokFollowersPushTaskModel) p5).target)) {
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
            return 1;
        }
    }

    public final String getBatchId()
    {
        return this.batchId;
    }

    public final String getComment()
    {
        return this.comment;
    }

    public final String getCommentTime()
    {
        return this.commentTime;
    }

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final int getCustomerType()
    {
        return this.customerType;
    }

    public final com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel getExecutor()
    {
        return this.executor;
    }

    public final int getFollowSource()
    {
        return this.followSource;
    }

    public final com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel getFollower()
    {
        return this.follower;
    }

    public final String getKeywords()
    {
        return this.keywords;
    }

    public final String getPlatform()
    {
        return this.platform;
    }

    public final String getReply()
    {
        return this.reply;
    }

    public final String getReplyTime()
    {
        return this.replyTime;
    }

    public final String getTarget()
    {
        return this.target;
    }

    public final com.yunke.repository.model.TokerExecuteVideoModel getVideo()
    {
        return this.video;
    }

    public int hashCode()
    {
        int v1_17;
        int v0_18 = (((((((((((((((((((this.platform.hashCode() * 31) + this.batchId.hashCode()) * 31) + Integer.hashCode(this.followSource)) * 31) + Integer.hashCode(this.isFollow)) * 31) + this.reply.hashCode()) * 31) + this.replyTime.hashCode()) * 31) + this.comment.hashCode()) * 31) + this.commentTime.hashCode()) * 31) + this.keywords.hashCode()) * 31) + this.createTime.hashCode()) * 31);
        int v1_16 = this.video;
        int v2 = 0;
        if (v1_16 != 0) {
            v1_17 = v1_16.hashCode();
        } else {
            v1_17 = 0;
        }
        int v1_20;
        int v0_20 = ((v0_18 + v1_17) * 31);
        int v1_18 = this.executor;
        if (v1_18 != 0) {
            v1_20 = v1_18.hashCode();
        } else {
            v1_20 = 0;
        }
        int v0_22 = ((v0_20 + v1_20) * 31);
        int v1_21 = this.follower;
        if (v1_21 != 0) {
            v2 = v1_21.hashCode();
        }
        return (((((v0_22 + v2) * 31) + Integer.hashCode(this.customerType)) * 31) + this.target.hashCode());
    }

    public final int isFollow()
    {
        return this.isFollow;
    }

    public final void setBatchId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.batchId = p2;
        return;
    }

    public final void setComment(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.comment = p2;
        return;
    }

    public final void setCommentTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.commentTime = p2;
        return;
    }

    public final void setCreateTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.createTime = p2;
        return;
    }

    public final void setCustomerType(int p1)
    {
        this.customerType = p1;
        return;
    }

    public final void setExecutor(com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel p1)
    {
        this.executor = p1;
        return;
    }

    public final void setFollow(int p1)
    {
        this.isFollow = p1;
        return;
    }

    public final void setFollowSource(int p1)
    {
        this.followSource = p1;
        return;
    }

    public final void setFollower(com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel p1)
    {
        this.follower = p1;
        return;
    }

    public final void setKeywords(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.keywords = p2;
        return;
    }

    public final void setPlatform(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.platform = p2;
        return;
    }

    public final void setReply(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.reply = p2;
        return;
    }

    public final void setReplyTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.replyTime = p2;
        return;
    }

    public final void setTarget(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.target = p2;
        return;
    }

    public final void setVideo(com.yunke.repository.model.TokerExecuteVideoModel p1)
    {
        this.video = p1;
        return;
    }

    public String toString()
    {
        String v1_0 = this.platform;
        String v2 = this.batchId;
        int v3 = this.followSource;
        int v4 = this.isFollow;
        String v5 = this.reply;
        String v6 = this.replyTime;
        String v7 = this.comment;
        String v8 = this.commentTime;
        String v9 = this.keywords;
        String v10 = this.createTime;
        com.yunke.repository.model.TokerExecuteVideoModel v11 = this.video;
        com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel v12 = this.executor;
        com.yunke.repository.model.TiktokFollowersPushFollowerTaskModel v13 = this.follower;
        int v14 = this.customerType;
        String v15_0 = this.target;
        String v0_2 = new StringBuilder();
        String v16 = v15_0;
        v0_2.append("TiktokFollowersPushTaskModel(platform=");
        v0_2.append(v1_0);
        v0_2.append(", batchId=");
        v0_2.append(v2);
        v0_2.append(", followSource=");
        v0_2.append(v3);
        v0_2.append(", isFollow=");
        v0_2.append(v4);
        v0_2.append(", reply=");
        v0_2.append(v5);
        v0_2.append(", replyTime=");
        v0_2.append(v6);
        v0_2.append(", comment=");
        v0_2.append(v7);
        v0_2.append(", commentTime=");
        v0_2.append(v8);
        v0_2.append(", keywords=");
        v0_2.append(v9);
        v0_2.append(", createTime=");
        v0_2.append(v10);
        v0_2.append(", video=");
        v0_2.append(v11);
        v0_2.append(", executor=");
        v0_2.append(v12);
        v0_2.append(", follower=");
        v0_2.append(v13);
        v0_2.append(", customerType=");
        v0_2.append(v14);
        v0_2.append(", target=");
        v0_2.append(v16);
        v0_2.append(")");
        return v0_2.toString();
    }
}
