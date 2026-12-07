package com.yunke.repository.model;
public final class SendCommentModel {
    private String commentGetReplyMsg;
    private String commentGetReplyTime;
    private String commentPostMsg;
    private String contentName;
    private String contentSendPersonName;
    private String contentSendTime;
    private boolean isAuthor;
    private boolean isPhoto;
    private String replyCommentPersonName;

    public SendCommentModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        return;
    }

    public SendCommentModel(String p2, String p3, String p4, String p5, String p6, String p7, String p8, boolean p9, boolean p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "replyCommentPersonName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "commentPostMsg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "commentGetReplyMsg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "commentGetReplyTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "contentName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "contentSendTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "contentSendPersonName");
        this.replyCommentPersonName = p2;
        this.commentPostMsg = p3;
        this.commentGetReplyMsg = p4;
        this.commentGetReplyTime = p5;
        this.contentName = p6;
        this.contentSendTime = p7;
        this.contentSendPersonName = p8;
        this.isAuthor = p9;
        this.isPhoto = p10;
        return;
    }

    public synthetic SendCommentModel(String p2, String p3, String p4, String p5, String p6, String p7, String p8, boolean p9, boolean p10, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 1) != 0) {
            p2 = "";
        }
        if ((p11 & 2) != 0) {
            p3 = "";
        }
        if ((p11 & 4) != 0) {
            p4 = "";
        }
        if ((p11 & 8) != 0) {
            p5 = "";
        }
        if ((p11 & 16) != 0) {
            p6 = "";
        }
        if ((p11 & 32) != 0) {
            p7 = "";
        }
        if ((p11 & 64) != 0) {
            p8 = "";
        }
        if ((p11 & 128) != 0) {
            p9 = 0;
        }
        boolean v11_2;
        if ((p11 & 256) == 0) {
            v11_2 = p10;
        } else {
            v11_2 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, v11_2);
        return;
    }

    public static synthetic com.yunke.repository.model.SendCommentModel copy$default(com.yunke.repository.model.SendCommentModel p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, boolean p8, boolean p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.replyCommentPersonName;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.commentPostMsg;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.commentGetReplyMsg;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.commentGetReplyTime;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.contentName;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.contentSendTime;
        }
        if ((p10 & 64) != 0) {
            p7 = p0.contentSendPersonName;
        }
        if ((p10 & 128) != 0) {
            p8 = p0.isAuthor;
        }
        if ((p10 & 256) != 0) {
            p9 = p0.isPhoto;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public final String component1()
    {
        return this.replyCommentPersonName;
    }

    public final String component2()
    {
        return this.commentPostMsg;
    }

    public final String component3()
    {
        return this.commentGetReplyMsg;
    }

    public final String component4()
    {
        return this.commentGetReplyTime;
    }

    public final String component5()
    {
        return this.contentName;
    }

    public final String component6()
    {
        return this.contentSendTime;
    }

    public final String component7()
    {
        return this.contentSendPersonName;
    }

    public final boolean component8()
    {
        return this.isAuthor;
    }

    public final boolean component9()
    {
        return this.isPhoto;
    }

    public final com.yunke.repository.model.SendCommentModel copy(String p12, String p13, String p14, String p15, String p16, String p17, String p18, boolean p19, boolean p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "replyCommentPersonName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "commentPostMsg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "commentGetReplyMsg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "commentGetReplyTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "contentName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "contentSendTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "contentSendPersonName");
        return new com.yunke.repository.model.SendCommentModel(p12, p13, p14, p15, p16, p17, p18, p19, p20);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.SendCommentModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyCommentPersonName, ((com.yunke.repository.model.SendCommentModel) p5).replyCommentPersonName)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.commentPostMsg, ((com.yunke.repository.model.SendCommentModel) p5).commentPostMsg)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.commentGetReplyMsg, ((com.yunke.repository.model.SendCommentModel) p5).commentGetReplyMsg)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.commentGetReplyTime, ((com.yunke.repository.model.SendCommentModel) p5).commentGetReplyTime)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.contentName, ((com.yunke.repository.model.SendCommentModel) p5).contentName)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.contentSendTime, ((com.yunke.repository.model.SendCommentModel) p5).contentSendTime)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.contentSendPersonName, ((com.yunke.repository.model.SendCommentModel) p5).contentSendPersonName)) {
                                            if (this.isAuthor == ((com.yunke.repository.model.SendCommentModel) p5).isAuthor) {
                                                if (this.isPhoto == ((com.yunke.repository.model.SendCommentModel) p5).isPhoto) {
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
            return 1;
        }
    }

    public final String getCommentGetReplyMsg()
    {
        return this.commentGetReplyMsg;
    }

    public final String getCommentGetReplyTime()
    {
        return this.commentGetReplyTime;
    }

    public final String getCommentPostMsg()
    {
        return this.commentPostMsg;
    }

    public final String getContentName()
    {
        return this.contentName;
    }

    public final String getContentSendPersonName()
    {
        return this.contentSendPersonName;
    }

    public final String getContentSendTime()
    {
        return this.contentSendTime;
    }

    public final String getReplyCommentPersonName()
    {
        return this.replyCommentPersonName;
    }

    public int hashCode()
    {
        int v0_11 = ((((((((((((this.replyCommentPersonName.hashCode() * 31) + this.commentPostMsg.hashCode()) * 31) + this.commentGetReplyMsg.hashCode()) * 31) + this.commentGetReplyTime.hashCode()) * 31) + this.contentName.hashCode()) * 31) + this.contentSendTime.hashCode()) * 31) + this.contentSendPersonName.hashCode());
        boolean v1_9 = this.isAuthor;
        boolean v2 = 1;
        if (v1_9) {
            v1_9 = 1;
        }
        boolean v1_11 = this.isPhoto;
        if (!v1_11) {
            v2 = v1_11;
        }
        return ((((v0_11 * 31) + v1_9) * 31) + v2);
    }

    public final boolean isAuthor()
    {
        return this.isAuthor;
    }

    public final boolean isPhoto()
    {
        return this.isPhoto;
    }

    public final void setAuthor(boolean p1)
    {
        this.isAuthor = p1;
        return;
    }

    public final void setCommentGetReplyMsg(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.commentGetReplyMsg = p2;
        return;
    }

    public final void setCommentGetReplyTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.commentGetReplyTime = p2;
        return;
    }

    public final void setCommentPostMsg(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.commentPostMsg = p2;
        return;
    }

    public final void setContentName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.contentName = p2;
        return;
    }

    public final void setContentSendPersonName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.contentSendPersonName = p2;
        return;
    }

    public final void setContentSendTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.contentSendTime = p2;
        return;
    }

    public final void setPhoto(boolean p1)
    {
        this.isPhoto = p1;
        return;
    }

    public final void setReplyCommentPersonName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.replyCommentPersonName = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.replyCommentPersonName;
        String v1 = this.commentPostMsg;
        String v2 = this.commentGetReplyMsg;
        String v3 = this.commentGetReplyTime;
        String v4 = this.contentName;
        String v5 = this.contentSendTime;
        String v6 = this.contentSendPersonName;
        boolean v7 = this.isAuthor;
        boolean v8 = this.isPhoto;
        StringBuilder v9_0 = new StringBuilder();
        v9_0.append("SendCommentModel(replyCommentPersonName=");
        v9_0.append(v0_0);
        v9_0.append(", commentPostMsg=");
        v9_0.append(v1);
        v9_0.append(", commentGetReplyMsg=");
        v9_0.append(v2);
        v9_0.append(", commentGetReplyTime=");
        v9_0.append(v3);
        v9_0.append(", contentName=");
        v9_0.append(v4);
        v9_0.append(", contentSendTime=");
        v9_0.append(v5);
        v9_0.append(", contentSendPersonName=");
        v9_0.append(v6);
        v9_0.append(", isAuthor=");
        v9_0.append(v7);
        v9_0.append(", isPhoto=");
        v9_0.append(v8);
        v9_0.append(")");
        return v9_0.toString();
    }
}
