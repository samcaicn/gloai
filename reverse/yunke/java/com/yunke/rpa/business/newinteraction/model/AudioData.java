package com.yunke.rpa.business.newinteraction.model;
public final class AudioData {
    private final Long commentBarrageId;
    private final long duration;
    private final String replyID;
    private final String url;

    public AudioData(String p2, long p3, String p5, Long p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "url");
        this.url = p2;
        this.duration = p3;
        this.replyID = p5;
        this.commentBarrageId = p6;
        return;
    }

    public synthetic AudioData(String p7, long p8, String p10, Long p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 2) != 0) {
            p8 = 0;
        }
        String v4;
        if ((p12 & 4) == 0) {
            v4 = p10;
        } else {
            v4 = 0;
        }
        Long v5;
        if ((p12 & 8) == 0) {
            v5 = p11;
        } else {
            v5 = 0;
        }
        this(p7, p8, v4, v5);
        return;
    }

    public static synthetic com.yunke.rpa.business.newinteraction.model.AudioData copy$default(com.yunke.rpa.business.newinteraction.model.AudioData p0, String p1, long p2, String p4, Long p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.url;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.duration;
        }
        if ((p6 & 4) != 0) {
            p4 = p0.replyID;
        }
        if ((p6 & 8) != 0) {
            p5 = p0.commentBarrageId;
        }
        return p0.copy(p1, p2, p4, p5);
    }

    public final String component1()
    {
        return this.url;
    }

    public final long component2()
    {
        return this.duration;
    }

    public final String component3()
    {
        return this.replyID;
    }

    public final Long component4()
    {
        return this.commentBarrageId;
    }

    public final com.yunke.rpa.business.newinteraction.model.AudioData copy(String p7, long p8, String p10, Long p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "url");
        return new com.yunke.rpa.business.newinteraction.model.AudioData(p7, p8, p10, p11);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.rpa.business.newinteraction.model.AudioData)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.rpa.business.newinteraction.model.AudioData) p8).url)) {
                    if (this.duration == ((com.yunke.rpa.business.newinteraction.model.AudioData) p8).duration) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyID, ((com.yunke.rpa.business.newinteraction.model.AudioData) p8).replyID)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.commentBarrageId, ((com.yunke.rpa.business.newinteraction.model.AudioData) p8).commentBarrageId)) {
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
            return 1;
        }
    }

    public final Long getCommentBarrageId()
    {
        return this.commentBarrageId;
    }

    public final long getDuration()
    {
        return this.duration;
    }

    public final String getReplyID()
    {
        return this.replyID;
    }

    public final String getUrl()
    {
        return this.url;
    }

    public int hashCode()
    {
        int v2_0;
        int v0_6 = com.yunke.live.business.avsync.j.a(this.duration, (this.url.hashCode() * 31), 31);
        int v2_2 = this.replyID;
        int v3 = 0;
        if (v2_2 != 0) {
            v2_0 = v2_2.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_6 + v2_0) * 31);
        Long v4_1 = this.commentBarrageId;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_2 + v3);
    }

    public String toString()
    {
        String v0_0 = this.url;
        long v1 = this.duration;
        String v3 = this.replyID;
        String v6_3 = this.commentBarrageId;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("AudioData(url=");
        v4_1.append(v0_0);
        v4_1.append(", duration=");
        v4_1.append(v1);
        v4_1.append(", replyID=");
        v4_1.append(v3);
        v4_1.append(", commentBarrageId=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
