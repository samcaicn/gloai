package com.yunke.repository.db.table;
public final class TiktokReplyCommentHistoryModel {
    private final String authorName;
    private final String commentContent;
    private final String commentNick;
    private final long createTime;
    private final String key;
    private String replyContent;
    private final String userId;
    private final String videoDesc;

    public TiktokReplyCommentHistoryModel(String p2, String p3, String p4, String p5, String p6, String p7, String p8, long p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "authorName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "videoDesc");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "commentNick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "commentContent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "replyContent");
        this.key = p2;
        this.userId = p3;
        this.authorName = p4;
        this.videoDesc = p5;
        this.commentNick = p6;
        this.commentContent = p7;
        this.replyContent = p8;
        this.createTime = p9;
        return;
    }

    public synthetic TiktokReplyCommentHistoryModel(String p2, String p3, String p4, String p5, String p6, String p7, String p8, long p9, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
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
            p9 = System.currentTimeMillis();
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public static synthetic com.yunke.repository.db.table.TiktokReplyCommentHistoryModel copy$default(com.yunke.repository.db.table.TiktokReplyCommentHistoryModel p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, long p8, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.key;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.userId;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.authorName;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.videoDesc;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.commentNick;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.commentContent;
        }
        if ((p10 & 64) != 0) {
            p7 = p0.replyContent;
        }
        if ((p10 & 128) != 0) {
            p8 = p0.createTime;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public final String component1()
    {
        return this.key;
    }

    public final String component2()
    {
        return this.userId;
    }

    public final String component3()
    {
        return this.authorName;
    }

    public final String component4()
    {
        return this.videoDesc;
    }

    public final String component5()
    {
        return this.commentNick;
    }

    public final String component6()
    {
        return this.commentContent;
    }

    public final String component7()
    {
        return this.replyContent;
    }

    public final long component8()
    {
        return this.createTime;
    }

    public final com.yunke.repository.db.table.TiktokReplyCommentHistoryModel copy(String p12, String p13, String p14, String p15, String p16, String p17, String p18, long p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "authorName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "videoDesc");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "commentNick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "commentContent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "replyContent");
        return new com.yunke.repository.db.table.TiktokReplyCommentHistoryModel(p12, p13, p14, p15, p16, p17, p18, p19);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.repository.db.table.TiktokReplyCommentHistoryModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.key, ((com.yunke.repository.db.table.TiktokReplyCommentHistoryModel) p8).key)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.repository.db.table.TiktokReplyCommentHistoryModel) p8).userId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.authorName, ((com.yunke.repository.db.table.TiktokReplyCommentHistoryModel) p8).authorName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.videoDesc, ((com.yunke.repository.db.table.TiktokReplyCommentHistoryModel) p8).videoDesc)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.commentNick, ((com.yunke.repository.db.table.TiktokReplyCommentHistoryModel) p8).commentNick)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.commentContent, ((com.yunke.repository.db.table.TiktokReplyCommentHistoryModel) p8).commentContent)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyContent, ((com.yunke.repository.db.table.TiktokReplyCommentHistoryModel) p8).replyContent)) {
                                            if (this.createTime == ((com.yunke.repository.db.table.TiktokReplyCommentHistoryModel) p8).createTime) {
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
            return 1;
        }
    }

    public final String getAuthorName()
    {
        return this.authorName;
    }

    public final String getCommentContent()
    {
        return this.commentContent;
    }

    public final String getCommentNick()
    {
        return this.commentNick;
    }

    public final long getCreateTime()
    {
        return this.createTime;
    }

    public final String getKey()
    {
        return this.key;
    }

    public final String getReplyContent()
    {
        return this.replyContent;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final String getVideoDesc()
    {
        return this.videoDesc;
    }

    public int hashCode()
    {
        return ((((((((((((((this.key.hashCode() * 31) + this.userId.hashCode()) * 31) + this.authorName.hashCode()) * 31) + this.videoDesc.hashCode()) * 31) + this.commentNick.hashCode()) * 31) + this.commentContent.hashCode()) * 31) + this.replyContent.hashCode()) * 31) + Long.hashCode(this.createTime));
    }

    public final void setReplyContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.replyContent = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.key;
        String v1 = this.userId;
        String v2 = this.authorName;
        String v3 = this.videoDesc;
        String v4 = this.commentNick;
        String v5 = this.commentContent;
        String v6 = this.replyContent;
        long v7 = this.createTime;
        StringBuilder v9_1 = new StringBuilder();
        v9_1.append("TiktokReplyCommentHistoryModel(key=");
        v9_1.append(v0_0);
        v9_1.append(", userId=");
        v9_1.append(v1);
        v9_1.append(", authorName=");
        v9_1.append(v2);
        v9_1.append(", videoDesc=");
        v9_1.append(v3);
        v9_1.append(", commentNick=");
        v9_1.append(v4);
        v9_1.append(", commentContent=");
        v9_1.append(v5);
        v9_1.append(", replyContent=");
        v9_1.append(v6);
        v9_1.append(", createTime=");
        v9_1.append(v7);
        v9_1.append(")");
        return v9_1.toString();
    }
}
