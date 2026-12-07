package com.yunke.repository.model;
public final class WechatVideoCommentRecordModel {
    private String businessToolName;
    private int businessToolStatus;
    private String comment;
    private String commentReply;
    private int commentReplyStatus;
    private int followStatus;
    private String id;
    private int isFollow;
    private int isLike;
    private int likeStatus;
    private int oneClickLeadStatus;
    private String privateReply;
    private int privateReplyStatus;
    private int replyStatus;
    private String thirdFriendId;
    private String thirdFriendNickName;
    private String thirdUserId;
    private String thirdUserNickName;
    private String updateTime;
    private String videoName;

    public WechatVideoCommentRecordModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1048575, 0);
        return;
    }

    public WechatVideoCommentRecordModel(String p6, String p7, String p8, String p9, String p10, String p11, String p12, String p13, String p14, String p15, int p16, int p17, int p18, int p19, int p20, int p21, int p22, int p23, int p24, String p25)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "updateTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "videoName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "thirdUserNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "thirdFriendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "thirdFriendNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "comment");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "privateReply");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "commentReply");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "businessToolName");
        this.id = p6;
        this.updateTime = p7;
        this.videoName = p8;
        this.thirdUserId = p9;
        this.thirdUserNickName = p10;
        this.thirdFriendId = p11;
        this.thirdFriendNickName = p12;
        this.comment = p13;
        this.privateReply = p14;
        this.commentReply = p15;
        this.isLike = p16;
        this.isFollow = p17;
        this.replyStatus = p18;
        this.privateReplyStatus = p19;
        this.commentReplyStatus = p20;
        this.likeStatus = p21;
        this.followStatus = p22;
        this.oneClickLeadStatus = p23;
        this.businessToolStatus = p24;
        this.businessToolName = p25;
        return;
    }

    public synthetic WechatVideoCommentRecordModel(String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, int p32, int p33, int p34, int p35, int p36, int p37, int p38, int p39, int p40, String p41, int p42, kotlin.jvm.internal.DefaultConstructorMarker p43)
    {
        int v1_1;
        if ((p42 & 1) == 0) {
            v1_1 = p22;
        } else {
            v1_1 = "";
        }
        String v3_1;
        if ((p42 & 2) == 0) {
            v3_1 = p23;
        } else {
            v3_1 = "";
        }
        String v4_1;
        if ((p42 & 4) == 0) {
            v4_1 = p24;
        } else {
            v4_1 = "";
        }
        String v5_1;
        if ((p42 & 8) == 0) {
            v5_1 = p25;
        } else {
            v5_1 = "";
        }
        String v6_1;
        if ((p42 & 16) == 0) {
            v6_1 = p26;
        } else {
            v6_1 = "";
        }
        String v7_1;
        if ((p42 & 32) == 0) {
            v7_1 = p27;
        } else {
            v7_1 = "";
        }
        String v8_1;
        if ((p42 & 64) == 0) {
            v8_1 = p28;
        } else {
            v8_1 = "";
        }
        String v9_1;
        if ((p42 & 128) == 0) {
            v9_1 = p29;
        } else {
            v9_1 = "";
        }
        String v10_1;
        if ((p42 & 256) == 0) {
            v10_1 = p30;
        } else {
            v10_1 = "";
        }
        String v11_1;
        if ((p42 & 512) == 0) {
            v11_1 = p31;
        } else {
            v11_1 = "";
        }
        int v12_1;
        int v13 = 0;
        if ((p42 & 1024) == 0) {
            v12_1 = p32;
        } else {
            v12_1 = 0;
        }
        int v14_1;
        if ((p42 & 2048) == 0) {
            v14_1 = p33;
        } else {
            v14_1 = 0;
        }
        if ((p42 & 4096) == 0) {
            v13 = p34;
        }
        int v15_2;
        int v16 = 1;
        if ((p42 & 8192) == 0) {
            v15_2 = p35;
        } else {
            v15_2 = 1;
        }
        int v1_3;
        if ((p42 & 16384) == 0) {
            v1_3 = p36;
        } else {
            v1_3 = 1;
        }
        int v17_2;
        if ((p42 & 32768) == 0) {
            v17_2 = p37;
        } else {
            v17_2 = 1;
        }
        int v18_2;
        if ((p42 & 65536) == 0) {
            v18_2 = p38;
        } else {
            v18_2 = 1;
        }
        int v19_2;
        if ((p42 & 131072) == 0) {
            v19_2 = p39;
        } else {
            v19_2 = 1;
        }
        if ((p42 & 262144) == 0) {
            v16 = p40;
        }
        String v42_1;
        if ((p42 & 524288) == 0) {
            v42_1 = p41;
        } else {
            v42_1 = "";
        }
        this(v1_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v14_1, v13, v15_2, v1_3, v17_2, v18_2, v19_2, v16, v42_1);
        return;
    }

    public static synthetic com.yunke.repository.model.WechatVideoCommentRecordModel copy$default(com.yunke.repository.model.WechatVideoCommentRecordModel p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, int p28, int p29, int p30, int p31, int p32, int p33, int p34, int p35, int p36, String p37, int p38, Object p39)
    {
        int v2_1;
        if ((p38 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.id;
        }
        String v3_1;
        if ((p38 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.updateTime;
        }
        String v4_1;
        if ((p38 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.videoName;
        }
        String v5_1;
        if ((p38 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.thirdUserId;
        }
        String v6_1;
        if ((p38 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.thirdUserNickName;
        }
        String v7_1;
        if ((p38 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.thirdFriendId;
        }
        String v8_1;
        if ((p38 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.thirdFriendNickName;
        }
        String v9_1;
        if ((p38 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.comment;
        }
        String v10_1;
        if ((p38 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.privateReply;
        }
        String v11_1;
        if ((p38 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.commentReply;
        }
        int v12_1;
        if ((p38 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.isLike;
        }
        int v13_1;
        if ((p38 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.isFollow;
        }
        int v14_1;
        if ((p38 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.replyStatus;
        }
        int v15_1;
        if ((p38 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.privateReplyStatus;
        }
        int v2_3;
        if ((p38 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.commentReplyStatus;
        }
        String v1_1;
        if ((p38 & 32768) == 0) {
            v1_1 = p33;
        } else {
            v1_1 = p17.likeStatus;
        }
        String v1_2;
        if ((p38 & 65536) == 0) {
            v1_2 = p34;
        } else {
            v1_2 = p17.followStatus;
        }
        String v1_3;
        if ((p38 & 131072) == 0) {
            v1_3 = p35;
        } else {
            v1_3 = p17.oneClickLeadStatus;
        }
        String v1_4;
        if ((p38 & 262144) == 0) {
            v1_4 = p36;
        } else {
            v1_4 = p17.businessToolStatus;
        }
        String v37_1;
        int v38_1;
        if ((p38 & 524288) == 0) {
            v38_1 = p37;
            v37_1 = v1_4;
        } else {
            v37_1 = v1_4;
            v38_1 = p17.businessToolName;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_1, v1_2, v1_3, v37_1, v38_1);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.commentReply;
    }

    public final int component11()
    {
        return this.isLike;
    }

    public final int component12()
    {
        return this.isFollow;
    }

    public final int component13()
    {
        return this.replyStatus;
    }

    public final int component14()
    {
        return this.privateReplyStatus;
    }

    public final int component15()
    {
        return this.commentReplyStatus;
    }

    public final int component16()
    {
        return this.likeStatus;
    }

    public final int component17()
    {
        return this.followStatus;
    }

    public final int component18()
    {
        return this.oneClickLeadStatus;
    }

    public final int component19()
    {
        return this.businessToolStatus;
    }

    public final String component2()
    {
        return this.updateTime;
    }

    public final String component20()
    {
        return this.businessToolName;
    }

    public final String component3()
    {
        return this.videoName;
    }

    public final String component4()
    {
        return this.thirdUserId;
    }

    public final String component5()
    {
        return this.thirdUserNickName;
    }

    public final String component6()
    {
        return this.thirdFriendId;
    }

    public final String component7()
    {
        return this.thirdFriendNickName;
    }

    public final String component8()
    {
        return this.comment;
    }

    public final String component9()
    {
        return this.privateReply;
    }

    public final com.yunke.repository.model.WechatVideoCommentRecordModel copy(String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, int p33, int p34, int p35, int p36, int p37, int p38, int p39, int p40, int p41, String p42)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "updateTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "videoName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "thirdUserNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "thirdFriendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "thirdFriendNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "comment");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "privateReply");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "commentReply");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p42, "businessToolName");
        return new com.yunke.repository.model.WechatVideoCommentRecordModel(p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, p42);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.WechatVideoCommentRecordModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.WechatVideoCommentRecordModel) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.repository.model.WechatVideoCommentRecordModel) p5).updateTime)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.videoName, ((com.yunke.repository.model.WechatVideoCommentRecordModel) p5).videoName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserId, ((com.yunke.repository.model.WechatVideoCommentRecordModel) p5).thirdUserId)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserNickName, ((com.yunke.repository.model.WechatVideoCommentRecordModel) p5).thirdUserNickName)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendId, ((com.yunke.repository.model.WechatVideoCommentRecordModel) p5).thirdFriendId)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendNickName, ((com.yunke.repository.model.WechatVideoCommentRecordModel) p5).thirdFriendNickName)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.comment, ((com.yunke.repository.model.WechatVideoCommentRecordModel) p5).comment)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.privateReply, ((com.yunke.repository.model.WechatVideoCommentRecordModel) p5).privateReply)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.commentReply, ((com.yunke.repository.model.WechatVideoCommentRecordModel) p5).commentReply)) {
                                                        if (this.isLike == ((com.yunke.repository.model.WechatVideoCommentRecordModel) p5).isLike) {
                                                            if (this.isFollow == ((com.yunke.repository.model.WechatVideoCommentRecordModel) p5).isFollow) {
                                                                if (this.replyStatus == ((com.yunke.repository.model.WechatVideoCommentRecordModel) p5).replyStatus) {
                                                                    if (this.privateReplyStatus == ((com.yunke.repository.model.WechatVideoCommentRecordModel) p5).privateReplyStatus) {
                                                                        if (this.commentReplyStatus == ((com.yunke.repository.model.WechatVideoCommentRecordModel) p5).commentReplyStatus) {
                                                                            if (this.likeStatus == ((com.yunke.repository.model.WechatVideoCommentRecordModel) p5).likeStatus) {
                                                                                if (this.followStatus == ((com.yunke.repository.model.WechatVideoCommentRecordModel) p5).followStatus) {
                                                                                    if (this.oneClickLeadStatus == ((com.yunke.repository.model.WechatVideoCommentRecordModel) p5).oneClickLeadStatus) {
                                                                                        if (this.businessToolStatus == ((com.yunke.repository.model.WechatVideoCommentRecordModel) p5).businessToolStatus) {
                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.businessToolName, ((com.yunke.repository.model.WechatVideoCommentRecordModel) p5).businessToolName)) {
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
            return 1;
        }
    }

    public final String getBusinessToolName()
    {
        return this.businessToolName;
    }

    public final int getBusinessToolStatus()
    {
        return this.businessToolStatus;
    }

    public final String getComment()
    {
        return this.comment;
    }

    public final String getCommentReply()
    {
        return this.commentReply;
    }

    public final int getCommentReplyStatus()
    {
        return this.commentReplyStatus;
    }

    public final int getFollowStatus()
    {
        return this.followStatus;
    }

    public final String getId()
    {
        return this.id;
    }

    public final int getLikeStatus()
    {
        return this.likeStatus;
    }

    public final int getOneClickLeadStatus()
    {
        return this.oneClickLeadStatus;
    }

    public final String getPrivateReply()
    {
        return this.privateReply;
    }

    public final int getPrivateReplyStatus()
    {
        return this.privateReplyStatus;
    }

    public final int getReplyStatus()
    {
        return this.replyStatus;
    }

    public final String getThirdFriendId()
    {
        return this.thirdFriendId;
    }

    public final String getThirdFriendNickName()
    {
        return this.thirdFriendNickName;
    }

    public final String getThirdUserId()
    {
        return this.thirdUserId;
    }

    public final String getThirdUserNickName()
    {
        return this.thirdUserNickName;
    }

    public final String getUpdateTime()
    {
        return this.updateTime;
    }

    public final String getVideoName()
    {
        return this.videoName;
    }

    public int hashCode()
    {
        return ((((((((((((((((((((((((((((((((((((((this.id.hashCode() * 31) + this.updateTime.hashCode()) * 31) + this.videoName.hashCode()) * 31) + this.thirdUserId.hashCode()) * 31) + this.thirdUserNickName.hashCode()) * 31) + this.thirdFriendId.hashCode()) * 31) + this.thirdFriendNickName.hashCode()) * 31) + this.comment.hashCode()) * 31) + this.privateReply.hashCode()) * 31) + this.commentReply.hashCode()) * 31) + Integer.hashCode(this.isLike)) * 31) + Integer.hashCode(this.isFollow)) * 31) + Integer.hashCode(this.replyStatus)) * 31) + Integer.hashCode(this.privateReplyStatus)) * 31) + Integer.hashCode(this.commentReplyStatus)) * 31) + Integer.hashCode(this.likeStatus)) * 31) + Integer.hashCode(this.followStatus)) * 31) + Integer.hashCode(this.oneClickLeadStatus)) * 31) + Integer.hashCode(this.businessToolStatus)) * 31) + this.businessToolName.hashCode());
    }

    public final int isFollow()
    {
        return this.isFollow;
    }

    public final int isLike()
    {
        return this.isLike;
    }

    public final void setBusinessToolName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.businessToolName = p2;
        return;
    }

    public final void setBusinessToolStatus(int p1)
    {
        this.businessToolStatus = p1;
        return;
    }

    public final void setComment(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.comment = p2;
        return;
    }

    public final void setCommentReply(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.commentReply = p2;
        return;
    }

    public final void setCommentReplyStatus(int p1)
    {
        this.commentReplyStatus = p1;
        return;
    }

    public final void setFollow(int p1)
    {
        this.isFollow = p1;
        return;
    }

    public final void setFollowStatus(int p1)
    {
        this.followStatus = p1;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setLike(int p1)
    {
        this.isLike = p1;
        return;
    }

    public final void setLikeStatus(int p1)
    {
        this.likeStatus = p1;
        return;
    }

    public final void setOneClickLeadStatus(int p1)
    {
        this.oneClickLeadStatus = p1;
        return;
    }

    public final void setPrivateReply(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.privateReply = p2;
        return;
    }

    public final void setPrivateReplyStatus(int p1)
    {
        this.privateReplyStatus = p1;
        return;
    }

    public final void setReplyStatus(int p1)
    {
        this.replyStatus = p1;
        return;
    }

    public final void setThirdFriendId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdFriendId = p2;
        return;
    }

    public final void setThirdFriendNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdFriendNickName = p2;
        return;
    }

    public final void setThirdUserId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdUserId = p2;
        return;
    }

    public final void setThirdUserNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdUserNickName = p2;
        return;
    }

    public final void setUpdateTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.updateTime = p2;
        return;
    }

    public final void setVideoName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.videoName = p2;
        return;
    }

    public String toString()
    {
        String v1_0 = this.id;
        String v2 = this.updateTime;
        String v3 = this.videoName;
        String v4 = this.thirdUserId;
        String v5 = this.thirdUserNickName;
        String v6 = this.thirdFriendId;
        String v7 = this.thirdFriendNickName;
        String v8 = this.comment;
        String v9 = this.privateReply;
        String v10 = this.commentReply;
        int v11 = this.isLike;
        int v12 = this.isFollow;
        int v13 = this.replyStatus;
        int v14 = this.privateReplyStatus;
        int v16 = this.commentReplyStatus;
        int v17 = this.likeStatus;
        int v18 = this.followStatus;
        int v19 = this.oneClickLeadStatus;
        int v20 = this.businessToolStatus;
        String v15_5 = this.businessToolName;
        String v0_2 = new StringBuilder();
        String v21 = v15_5;
        v0_2.append("WechatVideoCommentRecordModel(id=");
        v0_2.append(v1_0);
        v0_2.append(", updateTime=");
        v0_2.append(v2);
        v0_2.append(", videoName=");
        v0_2.append(v3);
        v0_2.append(", thirdUserId=");
        v0_2.append(v4);
        v0_2.append(", thirdUserNickName=");
        v0_2.append(v5);
        v0_2.append(", thirdFriendId=");
        v0_2.append(v6);
        v0_2.append(", thirdFriendNickName=");
        v0_2.append(v7);
        v0_2.append(", comment=");
        v0_2.append(v8);
        v0_2.append(", privateReply=");
        v0_2.append(v9);
        v0_2.append(", commentReply=");
        v0_2.append(v10);
        v0_2.append(", isLike=");
        v0_2.append(v11);
        v0_2.append(", isFollow=");
        v0_2.append(v12);
        v0_2.append(", replyStatus=");
        v0_2.append(v13);
        v0_2.append(", privateReplyStatus=");
        v0_2.append(v14);
        v0_2.append(", commentReplyStatus=");
        v0_2.append(v16);
        v0_2.append(", likeStatus=");
        v0_2.append(v17);
        v0_2.append(", followStatus=");
        v0_2.append(v18);
        v0_2.append(", oneClickLeadStatus=");
        v0_2.append(v19);
        v0_2.append(", businessToolStatus=");
        v0_2.append(v20);
        v0_2.append(", businessToolName=");
        v0_2.append(v21);
        v0_2.append(")");
        return v0_2.toString();
    }
}
