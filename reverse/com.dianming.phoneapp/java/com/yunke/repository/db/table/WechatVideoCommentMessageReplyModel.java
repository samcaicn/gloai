package com.yunke.repository.db.table;
public final class WechatVideoCommentMessageReplyModel {
    private final long createTime;
    private final String id;
    private int status;
    private long updateTime;
    private final String userId;

    public WechatVideoCommentMessageReplyModel(String p2, String p3, int p4, long p5, long p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        this.id = p2;
        this.userId = p3;
        this.status = p4;
        this.createTime = p5;
        this.updateTime = p7;
        return;
    }

    public synthetic WechatVideoCommentMessageReplyModel(String p9, String p10, int p11, long p12, long p14, int p16, kotlin.jvm.internal.DefaultConstructorMarker p17)
    {
        if ((p16 & 4) != 0) {
            p11 = 0;
        }
        if ((p16 & 8) != 0) {
            p12 = System.currentTimeMillis();
        }
        long v6;
        if ((p16 & 16) == 0) {
            v6 = p14;
        } else {
            v6 = System.currentTimeMillis();
        }
        this(p9, p10, p11, p12, v6);
        return;
    }

    public static synthetic com.yunke.repository.db.table.WechatVideoCommentMessageReplyModel copy$default(com.yunke.repository.db.table.WechatVideoCommentMessageReplyModel p0, String p1, String p2, int p3, long p4, long p6, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.userId;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.status;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.createTime;
        }
        if ((p8 & 16) != 0) {
            p6 = p0.updateTime;
        }
        return p0.copy(p1, p2, p3, p4, p6);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.userId;
    }

    public final int component3()
    {
        return this.status;
    }

    public final long component4()
    {
        return this.createTime;
    }

    public final long component5()
    {
        return this.updateTime;
    }

    public final com.yunke.repository.db.table.WechatVideoCommentMessageReplyModel copy(String p10, String p11, int p12, long p13, long p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "userId");
        return new com.yunke.repository.db.table.WechatVideoCommentMessageReplyModel(p10, p11, p12, p13, p15);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.repository.db.table.WechatVideoCommentMessageReplyModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.db.table.WechatVideoCommentMessageReplyModel) p8).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.repository.db.table.WechatVideoCommentMessageReplyModel) p8).userId)) {
                        if (this.status == ((com.yunke.repository.db.table.WechatVideoCommentMessageReplyModel) p8).status) {
                            if (this.createTime == ((com.yunke.repository.db.table.WechatVideoCommentMessageReplyModel) p8).createTime) {
                                if (this.updateTime == ((com.yunke.repository.db.table.WechatVideoCommentMessageReplyModel) p8).updateTime) {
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
            return 1;
        }
    }

    public final long getCreateTime()
    {
        return this.createTime;
    }

    public final String getId()
    {
        return this.id;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public final long getUpdateTime()
    {
        return this.updateTime;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public int hashCode()
    {
        return ((((((((this.id.hashCode() * 31) + this.userId.hashCode()) * 31) + Integer.hashCode(this.status)) * 31) + Long.hashCode(this.createTime)) * 31) + Long.hashCode(this.updateTime));
    }

    public final void setStatus(int p1)
    {
        this.status = p1;
        return;
    }

    public final void setUpdateTime(long p1)
    {
        this.updateTime = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.userId;
        int v2 = this.status;
        long v3 = this.createTime;
        long v5 = this.updateTime;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("WechatVideoCommentMessageReplyModel(id=");
        v7_1.append(v0_0);
        v7_1.append(", userId=");
        v7_1.append(v1);
        v7_1.append(", status=");
        v7_1.append(v2);
        v7_1.append(", createTime=");
        v7_1.append(v3);
        v7_1.append(", updateTime=");
        v7_1.append(v5);
        v7_1.append(")");
        return v7_1.toString();
    }
}
