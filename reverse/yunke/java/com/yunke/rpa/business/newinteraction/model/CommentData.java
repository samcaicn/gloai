package com.yunke.rpa.business.newinteraction.model;
public final class CommentData {
    private final boolean allowPushToDigitalPerson;
    private final Long commentBarrageId;
    private final String content;
    private final boolean isNeedGetContent;
    private final String nickname;
    private final String replyID;

    public CommentData(String p2, String p3, String p4, Long p5, boolean p6, boolean p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "content");
        this.content = p2;
        this.nickname = p3;
        this.replyID = p4;
        this.commentBarrageId = p5;
        this.isNeedGetContent = p6;
        this.allowPushToDigitalPerson = p7;
        return;
    }

    public synthetic CommentData(String p2, String p3, String p4, Long p5, boolean p6, boolean p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        if ((p8 & 32) != 0) {
            p7 = 1;
        }
        this(p2, p3, p4, p5, p6, p7);
        return;
    }

    public static synthetic com.yunke.rpa.business.newinteraction.model.CommentData copy$default(com.yunke.rpa.business.newinteraction.model.CommentData p0, String p1, String p2, String p3, Long p4, boolean p5, boolean p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.content;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.nickname;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.replyID;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.commentBarrageId;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.isNeedGetContent;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.allowPushToDigitalPerson;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.content;
    }

    public final String component2()
    {
        return this.nickname;
    }

    public final String component3()
    {
        return this.replyID;
    }

    public final Long component4()
    {
        return this.commentBarrageId;
    }

    public final boolean component5()
    {
        return this.isNeedGetContent;
    }

    public final boolean component6()
    {
        return this.allowPushToDigitalPerson;
    }

    public final com.yunke.rpa.business.newinteraction.model.CommentData copy(String p8, String p9, String p10, Long p11, boolean p12, boolean p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "content");
        return new com.yunke.rpa.business.newinteraction.model.CommentData(p8, p9, p10, p11, p12, p13);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.rpa.business.newinteraction.model.CommentData)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.rpa.business.newinteraction.model.CommentData) p5).content)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.nickname, ((com.yunke.rpa.business.newinteraction.model.CommentData) p5).nickname)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyID, ((com.yunke.rpa.business.newinteraction.model.CommentData) p5).replyID)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.commentBarrageId, ((com.yunke.rpa.business.newinteraction.model.CommentData) p5).commentBarrageId)) {
                                if (this.isNeedGetContent == ((com.yunke.rpa.business.newinteraction.model.CommentData) p5).isNeedGetContent) {
                                    if (this.allowPushToDigitalPerson == ((com.yunke.rpa.business.newinteraction.model.CommentData) p5).allowPushToDigitalPerson) {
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
            return 1;
        }
    }

    public final boolean getAllowPushToDigitalPerson()
    {
        return this.allowPushToDigitalPerson;
    }

    public final Long getCommentBarrageId()
    {
        return this.commentBarrageId;
    }

    public final String getContent()
    {
        return this.content;
    }

    public final String getNickname()
    {
        return this.nickname;
    }

    public final String getReplyID()
    {
        return this.replyID;
    }

    public int hashCode()
    {
        int v1_8;
        int v0_8 = (this.content.hashCode() * 31);
        int v1_7 = this.nickname;
        int v2 = 0;
        if (v1_7 != 0) {
            v1_8 = v1_7.hashCode();
        } else {
            v1_8 = 0;
        }
        int v1_1;
        int v0_2 = ((v0_8 + v1_8) * 31);
        int v1_0 = this.replyID;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        int v0_4 = ((v0_2 + v1_1) * 31);
        int v1_2 = this.commentBarrageId;
        if (v1_2 != 0) {
            v2 = v1_2.hashCode();
        }
        return (Boolean.hashCode(this.allowPushToDigitalPerson) + ((Boolean.hashCode(this.isNeedGetContent) + ((v0_4 + v2) * 31)) * 31));
    }

    public final boolean isNeedGetContent()
    {
        return this.isNeedGetContent;
    }

    public String toString()
    {
        String v0_0 = this.content;
        String v3_1 = this.nickname;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("CommentData(content=\'");
        v1_1.append(v0_0);
        v1_1.append("\', nickname=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
