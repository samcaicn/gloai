package com.yunke.common.net.entity;
public final class WechatVideoCommentMessageMqttAllEntity {
    private String businessToolName;
    private int businessToolStatus;
    private String comment;
    private String commentReply;
    private String id;
    private int isFollow;
    private int isLike;
    private int oneClickLeadStatus;
    private String privateReply;
    private String replyCommentPmContent;
    private int replyCommentPmEnabled;
    private int replyCommentPmType;
    private int replyStatus;
    private String taskKey;
    private String thirdFriendId;
    private String thirdFriendNickName;
    private String thirdUserId;
    private String thirdUserNickName;
    private String videoName;
    private String videoOwnerNickName;

    public WechatVideoCommentMessageMqttAllEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1048575, 0);
        return;
    }

    public WechatVideoCommentMessageMqttAllEntity(String p10, String p11, String p12, String p13, String p14, int p15, int p16, int p17, String p18, String p19, String p20, String p21, int p22, int p23, String p24, String p25, int p26, int p27, String p28, String p29)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "videoName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "comment");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "thirdUserNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "thirdFriendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "thirdFriendNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "businessToolName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "replyCommentPmContent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "videoOwnerNickName");
        this.id = p10;
        this.videoName = p11;
        this.comment = p12;
        this.privateReply = p13;
        this.commentReply = p14;
        this.isLike = p15;
        this.isFollow = p16;
        this.replyStatus = p17;
        this.thirdUserId = p18;
        this.thirdUserNickName = p19;
        this.thirdFriendId = p20;
        this.thirdFriendNickName = p21;
        this.oneClickLeadStatus = p22;
        this.businessToolStatus = p23;
        this.businessToolName = p24;
        this.taskKey = p25;
        this.replyCommentPmEnabled = p26;
        this.replyCommentPmType = p27;
        this.replyCommentPmContent = p28;
        this.videoOwnerNickName = p29;
        return;
    }

    public synthetic WechatVideoCommentMessageMqttAllEntity(String p22, String p23, String p24, String p25, String p26, int p27, int p28, int p29, String p30, String p31, String p32, String p33, int p34, int p35, String p36, String p37, int p38, int p39, String p40, String p41, int p42, kotlin.jvm.internal.DefaultConstructorMarker p43)
    {
        String v1_1;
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
        String v6 = 0;
        if ((p42 & 8) == 0) {
            v5_1 = p25;
        } else {
            v5_1 = 0;
        }
        if ((p42 & 16) == 0) {
            v6 = p26;
        }
        int v7_2;
        if ((p42 & 32) == 0) {
            v7_2 = p27;
        } else {
            v7_2 = 0;
        }
        int v9_1;
        if ((p42 & 64) == 0) {
            v9_1 = p28;
        } else {
            v9_1 = 0;
        }
        int v10_1;
        if ((p42 & 128) == 0) {
            v10_1 = p29;
        } else {
            v10_1 = 0;
        }
        String v11_1;
        if ((p42 & 256) == 0) {
            v11_1 = p30;
        } else {
            v11_1 = "";
        }
        String v12_1;
        if ((p42 & 512) == 0) {
            v12_1 = p31;
        } else {
            v12_1 = "";
        }
        String v13_1;
        if ((p42 & 1024) == 0) {
            v13_1 = p32;
        } else {
            v13_1 = "";
        }
        String v14_1;
        if ((p42 & 2048) == 0) {
            v14_1 = p33;
        } else {
            v14_1 = "";
        }
        int v15_1;
        if ((p42 & 4096) == 0) {
            v15_1 = p34;
        } else {
            v15_1 = 0;
        }
        int v8_1;
        if ((p42 & 8192) == 0) {
            v8_1 = p35;
        } else {
            v8_1 = 0;
        }
        String v1_3;
        if ((p42 & 16384) == 0) {
            v1_3 = p36;
        } else {
            v1_3 = "";
        }
        String v16_2;
        if ((p42 & 32768) == 0) {
            v16_2 = p37;
        } else {
            v16_2 = "";
        }
        int v17_2;
        if ((p42 & 65536) == 0) {
            v17_2 = p38;
        } else {
            v17_2 = 0;
        }
        int v18_2;
        if ((p42 & 131072) == 0) {
            v18_2 = p39;
        } else {
            v18_2 = 0;
        }
        String v19_2;
        if ((p42 & 262144) == 0) {
            v19_2 = p40;
        } else {
            v19_2 = "";
        }
        String v42_1;
        if ((p42 & 524288) == 0) {
            v42_1 = p41;
        } else {
            v42_1 = "";
        }
        this(v1_1, v3_1, v4_1, v5_1, v6, v7_2, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v8_1, v1_3, v16_2, v17_2, v18_2, v19_2, v42_1);
        return;
    }

    public static synthetic com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity copy$default(com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity p17, String p18, String p19, String p20, String p21, String p22, int p23, int p24, int p25, String p26, String p27, String p28, String p29, int p30, int p31, String p32, String p33, int p34, int p35, String p36, String p37, int p38, Object p39)
    {
        String v2_1;
        if ((p38 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.id;
        }
        String v3_1;
        if ((p38 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.videoName;
        }
        String v4_1;
        if ((p38 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.comment;
        }
        String v5_1;
        if ((p38 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.privateReply;
        }
        String v6_1;
        if ((p38 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.commentReply;
        }
        int v7_1;
        if ((p38 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.isLike;
        }
        int v8_1;
        if ((p38 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.isFollow;
        }
        int v9_1;
        if ((p38 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.replyStatus;
        }
        String v10_1;
        if ((p38 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.thirdUserId;
        }
        String v11_1;
        if ((p38 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.thirdUserNickName;
        }
        String v12_1;
        if ((p38 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.thirdFriendId;
        }
        String v13_1;
        if ((p38 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.thirdFriendNickName;
        }
        int v14_1;
        if ((p38 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.oneClickLeadStatus;
        }
        int v15_1;
        if ((p38 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.businessToolStatus;
        }
        String v2_3;
        if ((p38 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.businessToolName;
        }
        String v1_1;
        if ((p38 & 32768) == 0) {
            v1_1 = p33;
        } else {
            v1_1 = p17.taskKey;
        }
        String v1_2;
        if ((p38 & 65536) == 0) {
            v1_2 = p34;
        } else {
            v1_2 = p17.replyCommentPmEnabled;
        }
        String v1_3;
        if ((p38 & 131072) == 0) {
            v1_3 = p35;
        } else {
            v1_3 = p17.replyCommentPmType;
        }
        String v1_4;
        if ((p38 & 262144) == 0) {
            v1_4 = p36;
        } else {
            v1_4 = p17.replyCommentPmContent;
        }
        String v38_1;
        String v37_1;
        if ((p38 & 524288) == 0) {
            v38_1 = p37;
            v37_1 = v1_4;
        } else {
            v37_1 = v1_4;
            v38_1 = p17.videoOwnerNickName;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_1, v1_2, v1_3, v37_1, v38_1);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.thirdUserNickName;
    }

    public final String component11()
    {
        return this.thirdFriendId;
    }

    public final String component12()
    {
        return this.thirdFriendNickName;
    }

    public final int component13()
    {
        return this.oneClickLeadStatus;
    }

    public final int component14()
    {
        return this.businessToolStatus;
    }

    public final String component15()
    {
        return this.businessToolName;
    }

    public final String component16()
    {
        return this.taskKey;
    }

    public final int component17()
    {
        return this.replyCommentPmEnabled;
    }

    public final int component18()
    {
        return this.replyCommentPmType;
    }

    public final String component19()
    {
        return this.replyCommentPmContent;
    }

    public final String component2()
    {
        return this.videoName;
    }

    public final String component20()
    {
        return this.videoOwnerNickName;
    }

    public final String component3()
    {
        return this.comment;
    }

    public final String component4()
    {
        return this.privateReply;
    }

    public final String component5()
    {
        return this.commentReply;
    }

    public final int component6()
    {
        return this.isLike;
    }

    public final int component7()
    {
        return this.isFollow;
    }

    public final int component8()
    {
        return this.replyStatus;
    }

    public final String component9()
    {
        return this.thirdUserId;
    }

    public final com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity copy(String p23, String p24, String p25, String p26, String p27, int p28, int p29, int p30, String p31, String p32, String p33, String p34, int p35, int p36, String p37, String p38, int p39, int p40, String p41, String p42)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "videoName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "comment");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "thirdUserNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "thirdFriendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "thirdFriendNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p37, "businessToolName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p41, "replyCommentPmContent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p42, "videoOwnerNickName");
        return new com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity(p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, p42);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.videoName, ((com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity) p5).videoName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.comment, ((com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity) p5).comment)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.privateReply, ((com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity) p5).privateReply)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.commentReply, ((com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity) p5).commentReply)) {
                                    if (this.isLike == ((com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity) p5).isLike) {
                                        if (this.isFollow == ((com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity) p5).isFollow) {
                                            if (this.replyStatus == ((com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity) p5).replyStatus) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserId, ((com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity) p5).thirdUserId)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserNickName, ((com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity) p5).thirdUserNickName)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendId, ((com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity) p5).thirdFriendId)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendNickName, ((com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity) p5).thirdFriendNickName)) {
                                                                if (this.oneClickLeadStatus == ((com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity) p5).oneClickLeadStatus) {
                                                                    if (this.businessToolStatus == ((com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity) p5).businessToolStatus) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.businessToolName, ((com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity) p5).businessToolName)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskKey, ((com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity) p5).taskKey)) {
                                                                                if (this.replyCommentPmEnabled == ((com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity) p5).replyCommentPmEnabled) {
                                                                                    if (this.replyCommentPmType == ((com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity) p5).replyCommentPmType) {
                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyCommentPmContent, ((com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity) p5).replyCommentPmContent)) {
                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.videoOwnerNickName, ((com.yunke.common.net.entity.WechatVideoCommentMessageMqttAllEntity) p5).videoOwnerNickName)) {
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

    public final String getId()
    {
        return this.id;
    }

    public final int getOneClickLeadStatus()
    {
        return this.oneClickLeadStatus;
    }

    public final String getPrivateReply()
    {
        return this.privateReply;
    }

    public final String getReplyCommentPmContent()
    {
        return this.replyCommentPmContent;
    }

    public final int getReplyCommentPmEnabled()
    {
        return this.replyCommentPmEnabled;
    }

    public final int getReplyCommentPmType()
    {
        return this.replyCommentPmType;
    }

    public final int getReplyStatus()
    {
        return this.replyStatus;
    }

    public final String getTaskKey()
    {
        return this.taskKey;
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

    public final String getVideoName()
    {
        return this.videoName;
    }

    public final String getVideoOwnerNickName()
    {
        return this.videoOwnerNickName;
    }

    public int hashCode()
    {
        int v1_3;
        int v0_3 = (((((this.id.hashCode() * 31) + this.videoName.hashCode()) * 31) + this.comment.hashCode()) * 31);
        int v1_2 = this.privateReply;
        int v2 = 0;
        if (v1_2 != 0) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        int v0_6 = ((v0_3 + v1_3) * 31);
        int v1_4 = this.commentReply;
        if (v1_4 != 0) {
            v2 = v1_4.hashCode();
        }
        return (((((((((((((((((((((((((((((((v0_6 + v2) * 31) + Integer.hashCode(this.isLike)) * 31) + Integer.hashCode(this.isFollow)) * 31) + Integer.hashCode(this.replyStatus)) * 31) + this.thirdUserId.hashCode()) * 31) + this.thirdUserNickName.hashCode()) * 31) + this.thirdFriendId.hashCode()) * 31) + this.thirdFriendNickName.hashCode()) * 31) + Integer.hashCode(this.oneClickLeadStatus)) * 31) + Integer.hashCode(this.businessToolStatus)) * 31) + this.businessToolName.hashCode()) * 31) + this.taskKey.hashCode()) * 31) + Integer.hashCode(this.replyCommentPmEnabled)) * 31) + Integer.hashCode(this.replyCommentPmType)) * 31) + this.replyCommentPmContent.hashCode()) * 31) + this.videoOwnerNickName.hashCode());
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

    public final void setCommentReply(String p1)
    {
        this.commentReply = p1;
        return;
    }

    public final void setFollow(int p1)
    {
        this.isFollow = p1;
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

    public final void setOneClickLeadStatus(int p1)
    {
        this.oneClickLeadStatus = p1;
        return;
    }

    public final void setPrivateReply(String p1)
    {
        this.privateReply = p1;
        return;
    }

    public final void setReplyCommentPmContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.replyCommentPmContent = p2;
        return;
    }

    public final void setReplyCommentPmEnabled(int p1)
    {
        this.replyCommentPmEnabled = p1;
        return;
    }

    public final void setReplyCommentPmType(int p1)
    {
        this.replyCommentPmType = p1;
        return;
    }

    public final void setReplyStatus(int p1)
    {
        this.replyStatus = p1;
        return;
    }

    public final void setTaskKey(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskKey = p2;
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

    public final void setVideoName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.videoName = p2;
        return;
    }

    public final void setVideoOwnerNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.videoOwnerNickName = p2;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("WechatVideoCommentMessageMqttAllEntity(id=");
        v0_1.append(this.id);
        v0_1.append(", videoName=");
        v0_1.append(this.videoName);
        v0_1.append(", comment=");
        v0_1.append(this.comment);
        v0_1.append(", privateReply=");
        v0_1.append(this.privateReply);
        v0_1.append(", commentReply=");
        v0_1.append(this.commentReply);
        v0_1.append(", isLike=");
        v0_1.append(this.isLike);
        v0_1.append(", isFollow=");
        v0_1.append(this.isFollow);
        v0_1.append(", replyStatus=");
        v0_1.append(this.replyStatus);
        v0_1.append(", thirdUserId=");
        v0_1.append(this.thirdUserId);
        v0_1.append(", thirdUserNickName=");
        v0_1.append(this.thirdUserNickName);
        v0_1.append(", thirdFriendId=");
        v0_1.append(this.thirdFriendId);
        v0_1.append(", thirdFriendNickName=");
        v0_1.append(this.thirdFriendNickName);
        v0_1.append(", oneClickLeadStatus=");
        v0_1.append(this.oneClickLeadStatus);
        v0_1.append(", businessToolStatus=");
        v0_1.append(this.businessToolStatus);
        v0_1.append(", businessToolName=");
        v0_1.append(this.businessToolName);
        v0_1.append(", taskKey=");
        v0_1.append(this.taskKey);
        v0_1.append(", replyCommentPmEnabled=");
        v0_1.append(this.replyCommentPmEnabled);
        v0_1.append(", replyCommentPmType=");
        v0_1.append(this.replyCommentPmType);
        v0_1.append(", replyCommentPmContent=");
        v0_1.append(this.replyCommentPmContent);
        v0_1.append(", videoOwnerNickName=");
        v0_1.append(this.videoOwnerNickName);
        v0_1.append(41);
        return v0_1.toString();
    }
}
