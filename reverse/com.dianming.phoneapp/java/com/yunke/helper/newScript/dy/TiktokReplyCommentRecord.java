package com.yunke.helper.newScript.dy;
public final class TiktokReplyCommentRecord {
    public static final int f;
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;

    static TiktokReplyCommentRecord()
    {
        return;
    }

    public TiktokReplyCommentRecord(String p2, String p3, String p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "nickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "videoDesc");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "commentNick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "commentContent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "replyContent");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        return;
    }

    public static synthetic com.yunke.helper.newScript.dy.TiktokReplyCommentRecord g(com.yunke.helper.newScript.dy.TiktokReplyCommentRecord p0, String p1, String p2, String p3, String p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.e;
        }
        return p0.f(p1, p2, p3, p4, p5);
    }

    public final String a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.b;
    }

    public final String c()
    {
        return this.c;
    }

    public final String d()
    {
        return this.d;
    }

    public final String e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.newScript.dy.TiktokReplyCommentRecord)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.newScript.dy.TiktokReplyCommentRecord) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.newScript.dy.TiktokReplyCommentRecord) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.newScript.dy.TiktokReplyCommentRecord) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.newScript.dy.TiktokReplyCommentRecord) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.newScript.dy.TiktokReplyCommentRecord) p5).e)) {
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

    public final com.yunke.helper.newScript.dy.TiktokReplyCommentRecord f(String p8, String p9, String p10, String p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "nickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "videoDesc");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "commentNick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "commentContent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "replyContent");
        return new com.yunke.helper.newScript.dy.TiktokReplyCommentRecord(p8, p9, p10, p11, p12);
    }

    public final String h()
    {
        return this.d;
    }

    public int hashCode()
    {
        return ((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode());
    }

    public final String i()
    {
        return this.c;
    }

    public final String j()
    {
        return this.a;
    }

    public final String k()
    {
        return this.e;
    }

    public final String l()
    {
        return this.b;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        String v3 = this.d;
        String v4 = this.e;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("TiktokReplyCommentRecord(nickName=");
        v5_1.append(v0_0);
        v5_1.append(", videoDesc=");
        v5_1.append(v1);
        v5_1.append(", commentNick=");
        v5_1.append(v2);
        v5_1.append(", commentContent=");
        v5_1.append(v3);
        v5_1.append(", replyContent=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}
