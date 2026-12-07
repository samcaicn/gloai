package com.yunke.common.net.entity;
public final class WechatVideoCommentMessageStatus {
    private String businessToolName;
    private int businessToolStatus;
    private int commentReplyStatus;
    private int followStatus;
    private String id;
    private int likeStatus;
    private int oneClickLeadStatus;
    private int privateMsgSendableStatus;
    private int privateReplyStatus;
    private String reason;
    private String replyStatus;

    public WechatVideoCommentMessageStatus()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
        return;
    }

    public WechatVideoCommentMessageStatus(String p2, String p3, String p4, int p5, int p6, int p7, int p8, int p9, int p10, String p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "replyStatus");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "reason");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "businessToolName");
        this.id = p2;
        this.replyStatus = p3;
        this.reason = p4;
        this.privateReplyStatus = p5;
        this.commentReplyStatus = p6;
        this.likeStatus = p7;
        this.followStatus = p8;
        this.oneClickLeadStatus = p9;
        this.businessToolStatus = p10;
        this.businessToolName = p11;
        this.privateMsgSendableStatus = p12;
        return;
    }

    public synthetic WechatVideoCommentMessageStatus(String p3, String p4, String p5, int p6, int p7, int p8, int p9, int p10, int p11, String p12, int p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 1) != 0) {
            p3 = "";
        }
        if ((p14 & 2) != 0) {
            p4 = "";
        }
        if ((p14 & 4) != 0) {
            p5 = "";
        }
        if ((p14 & 8) != 0) {
            p6 = 0;
        }
        if ((p14 & 16) != 0) {
            p7 = 0;
        }
        if ((p14 & 32) != 0) {
            p8 = 0;
        }
        if ((p14 & 64) != 0) {
            p9 = 0;
        }
        if ((p14 & 128) != 0) {
            p10 = 0;
        }
        if ((p14 & 256) != 0) {
            p11 = 0;
        }
        if ((p14 & 512) != 0) {
            p12 = "";
        }
        int v14_2;
        if ((p14 & 1024) == 0) {
            v14_2 = p13;
        } else {
            v14_2 = 0;
        }
        this(p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, v14_2);
        return;
    }

    public static synthetic com.yunke.common.net.entity.WechatVideoCommentMessageStatus copy$default(com.yunke.common.net.entity.WechatVideoCommentMessageStatus p0, String p1, String p2, String p3, int p4, int p5, int p6, int p7, int p8, int p9, String p10, int p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p12 & 2) != 0) {
            p2 = p0.replyStatus;
        }
        if ((p12 & 4) != 0) {
            p3 = p0.reason;
        }
        if ((p12 & 8) != 0) {
            p4 = p0.privateReplyStatus;
        }
        if ((p12 & 16) != 0) {
            p5 = p0.commentReplyStatus;
        }
        if ((p12 & 32) != 0) {
            p6 = p0.likeStatus;
        }
        if ((p12 & 64) != 0) {
            p7 = p0.followStatus;
        }
        if ((p12 & 128) != 0) {
            p8 = p0.oneClickLeadStatus;
        }
        if ((p12 & 256) != 0) {
            p9 = p0.businessToolStatus;
        }
        if ((p12 & 512) != 0) {
            p10 = p0.businessToolName;
        }
        if ((p12 & 1024) != 0) {
            p11 = p0.privateMsgSendableStatus;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.businessToolName;
    }

    public final int component11()
    {
        return this.privateMsgSendableStatus;
    }

    public final String component2()
    {
        return this.replyStatus;
    }

    public final String component3()
    {
        return this.reason;
    }

    public final int component4()
    {
        return this.privateReplyStatus;
    }

    public final int component5()
    {
        return this.commentReplyStatus;
    }

    public final int component6()
    {
        return this.likeStatus;
    }

    public final int component7()
    {
        return this.followStatus;
    }

    public final int component8()
    {
        return this.oneClickLeadStatus;
    }

    public final int component9()
    {
        return this.businessToolStatus;
    }

    public final com.yunke.common.net.entity.WechatVideoCommentMessageStatus copy(String p14, String p15, String p16, int p17, int p18, int p19, int p20, int p21, int p22, String p23, int p24)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "replyStatus");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "reason");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "businessToolName");
        return new com.yunke.common.net.entity.WechatVideoCommentMessageStatus(p14, p15, p16, p17, p18, p19, p20, p21, p22, p23, p24);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.WechatVideoCommentMessageStatus)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyStatus, ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) p5).replyStatus)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.reason, ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) p5).reason)) {
                            if (this.privateReplyStatus == ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) p5).privateReplyStatus) {
                                if (this.commentReplyStatus == ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) p5).commentReplyStatus) {
                                    if (this.likeStatus == ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) p5).likeStatus) {
                                        if (this.followStatus == ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) p5).followStatus) {
                                            if (this.oneClickLeadStatus == ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) p5).oneClickLeadStatus) {
                                                if (this.businessToolStatus == ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) p5).businessToolStatus) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.businessToolName, ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) p5).businessToolName)) {
                                                        if (this.privateMsgSendableStatus == ((com.yunke.common.net.entity.WechatVideoCommentMessageStatus) p5).privateMsgSendableStatus) {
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

    public final int getPrivateMsgSendableStatus()
    {
        return this.privateMsgSendableStatus;
    }

    public final int getPrivateReplyStatus()
    {
        return this.privateReplyStatus;
    }

    public final String getReason()
    {
        return this.reason;
    }

    public final String getReplyStatus()
    {
        return this.replyStatus;
    }

    public int hashCode()
    {
        return ((((((((((((((((((((this.id.hashCode() * 31) + this.replyStatus.hashCode()) * 31) + this.reason.hashCode()) * 31) + Integer.hashCode(this.privateReplyStatus)) * 31) + Integer.hashCode(this.commentReplyStatus)) * 31) + Integer.hashCode(this.likeStatus)) * 31) + Integer.hashCode(this.followStatus)) * 31) + Integer.hashCode(this.oneClickLeadStatus)) * 31) + Integer.hashCode(this.businessToolStatus)) * 31) + this.businessToolName.hashCode()) * 31) + Integer.hashCode(this.privateMsgSendableStatus));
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

    public final void setCommentReplyStatus(int p1)
    {
        this.commentReplyStatus = p1;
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

    public final void setPrivateMsgSendableStatus(int p1)
    {
        this.privateMsgSendableStatus = p1;
        return;
    }

    public final void setPrivateReplyStatus(int p1)
    {
        this.privateReplyStatus = p1;
        return;
    }

    public final void setReason(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.reason = p2;
        return;
    }

    public final void setReplyStatus(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.replyStatus = p2;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("WechatVideoCommentMessageStatus(id=");
        v0_1.append(this.id);
        v0_1.append(", replyStatus=");
        v0_1.append(this.replyStatus);
        v0_1.append(", reason=");
        v0_1.append(this.reason);
        v0_1.append(", privateReplyStatus=");
        v0_1.append(this.privateReplyStatus);
        v0_1.append(", commentReplyStatus=");
        v0_1.append(this.commentReplyStatus);
        v0_1.append(", likeStatus=");
        v0_1.append(this.likeStatus);
        v0_1.append(", followStatus=");
        v0_1.append(this.followStatus);
        v0_1.append(", oneClickLeadStatus=");
        v0_1.append(this.oneClickLeadStatus);
        v0_1.append(", businessToolStatus=");
        v0_1.append(this.businessToolStatus);
        v0_1.append(", businessToolName=");
        v0_1.append(this.businessToolName);
        v0_1.append(", privateMsgSendableStatus=");
        v0_1.append(this.privateMsgSendableStatus);
        v0_1.append(41);
        return v0_1.toString();
    }
}
