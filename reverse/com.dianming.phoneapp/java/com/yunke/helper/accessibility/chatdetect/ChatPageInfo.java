package com.yunke.helper.accessibility.chatdetect;
public final class ChatPageInfo {
    public static final int f = 8;
    private final String a;
    private final boolean b;
    private final Boolean c;
    private final java.util.List d;
    private final com.yunke.helper.accessibility.chatdetect.VisibleMessage e;

    static ChatPageInfo()
    {
        return;
    }

    public ChatPageInfo(String p2, boolean p3, Boolean p4, java.util.List p5, com.yunke.helper.accessibility.chatdetect.VisibleMessage p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "conversationTitle");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "visibleMessages");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        return;
    }

    public static synthetic com.yunke.helper.accessibility.chatdetect.ChatPageInfo g(com.yunke.helper.accessibility.chatdetect.ChatPageInfo p0, String p1, boolean p2, Boolean p3, java.util.List p4, com.yunke.helper.accessibility.chatdetect.VisibleMessage p5, int p6, Object p7)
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

    public final boolean b()
    {
        return this.b;
    }

    public final Boolean c()
    {
        return this.c;
    }

    public final java.util.List d()
    {
        return this.d;
    }

    public final com.yunke.helper.accessibility.chatdetect.VisibleMessage e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.accessibility.chatdetect.ChatPageInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.accessibility.chatdetect.ChatPageInfo) p5).a)) {
                    if (this.b == ((com.yunke.helper.accessibility.chatdetect.ChatPageInfo) p5).b) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.accessibility.chatdetect.ChatPageInfo) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.accessibility.chatdetect.ChatPageInfo) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.accessibility.chatdetect.ChatPageInfo) p5).e)) {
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

    public final com.yunke.helper.accessibility.chatdetect.ChatPageInfo f(String p8, boolean p9, Boolean p10, java.util.List p11, com.yunke.helper.accessibility.chatdetect.VisibleMessage p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "conversationTitle");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "visibleMessages");
        return new com.yunke.helper.accessibility.chatdetect.ChatPageInfo(p8, p9, p10, p11, p12);
    }

    public final String h()
    {
        return this.a;
    }

    public int hashCode()
    {
        int vtmp1 = this.a.hashCode();
        com.yunke.helper.accessibility.chatdetect.VisibleMessage v1_4 = this.b;
        if (v1_4 != null) {
            v1_4 = 1;
        }
        com.yunke.helper.accessibility.chatdetect.VisibleMessage v1_0;
        int v0_9 = (((vtmp1 * 31) + v1_4) * 31);
        com.yunke.helper.accessibility.chatdetect.VisibleMessage v1_5 = this.c;
        int v2 = 0;
        if (v1_5 != null) {
            v1_0 = v1_5.hashCode();
        } else {
            v1_0 = 0;
        }
        int v0_5 = ((((v0_9 + v1_0) * 31) + this.d.hashCode()) * 31);
        com.yunke.helper.accessibility.chatdetect.VisibleMessage v1_3 = this.e;
        if (v1_3 != null) {
            v2 = v1_3.hashCode();
        }
        return (v0_5 + v2);
    }

    public final com.yunke.helper.accessibility.chatdetect.VisibleMessage i()
    {
        return this.e;
    }

    public final java.util.List j()
    {
        return this.d;
    }

    public final Boolean k()
    {
        return this.c;
    }

    public final boolean l()
    {
        return this.b;
    }

    public String toString()
    {
        String v0_0 = this.a;
        boolean v1 = this.b;
        Boolean v2 = this.c;
        java.util.List v3 = this.d;
        com.yunke.helper.accessibility.chatdetect.VisibleMessage v4 = this.e;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("ChatPageInfo(conversationTitle=");
        v5_1.append(v0_0);
        v5_1.append(", isGroup=");
        v5_1.append(v1);
        v5_1.append(", isAtLatest=");
        v5_1.append(v2);
        v5_1.append(", visibleMessages=");
        v5_1.append(v3);
        v5_1.append(", lastMessage=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}
