package com.yunke.helper.accessibility.chatdetect;
public final class ChatPageProbe {
    public static final int e;
    private final String a;
    private final boolean b;
    private final String c;
    private final boolean d;

    static ChatPageProbe()
    {
        return;
    }

    public ChatPageProbe(String p1, boolean p2, String p3, boolean p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public synthetic ChatPageProbe(String p1, boolean p2, String p3, boolean p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.helper.accessibility.chatdetect.ChatPageProbe f(com.yunke.helper.accessibility.chatdetect.ChatPageProbe p0, String p1, boolean p2, String p3, boolean p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.d;
        }
        return p0.e(p1, p2, p3, p4);
    }

    public final String a()
    {
        return this.a;
    }

    public final boolean b()
    {
        return this.b;
    }

    public final String c()
    {
        return this.c;
    }

    public final boolean d()
    {
        return this.d;
    }

    public final com.yunke.helper.accessibility.chatdetect.ChatPageProbe e(String p2, boolean p3, String p4, boolean p5)
    {
        return new com.yunke.helper.accessibility.chatdetect.ChatPageProbe(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.accessibility.chatdetect.ChatPageProbe)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.accessibility.chatdetect.ChatPageProbe) p5).a)) {
                    if (this.b == ((com.yunke.helper.accessibility.chatdetect.ChatPageProbe) p5).b) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.accessibility.chatdetect.ChatPageProbe) p5).c)) {
                            if (this.d == ((com.yunke.helper.accessibility.chatdetect.ChatPageProbe) p5).d) {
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

    public final boolean g()
    {
        return this.b;
    }

    public final String h()
    {
        return this.c;
    }

    public int hashCode()
    {
        int v0_6;
        int v0_0 = this.a;
        boolean v1_0 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        String v2_0 = this.b;
        boolean v3 = 1;
        if (v2_0 != null) {
            v2_0 = 1;
        }
        int v0_2 = (((v0_6 * 31) + v2_0) * 31);
        String v2_1 = this.c;
        if (v2_1 != null) {
            v1_0 = v2_1.hashCode();
        }
        boolean v1_1 = this.d;
        if (!v1_1) {
            v3 = v1_1;
        }
        return (((v0_2 + v1_0) * 31) + v3);
    }

    public final String i()
    {
        return this.a;
    }

    public final boolean j()
    {
        return this.d;
    }

    public String toString()
    {
        String v0_0 = this.a;
        boolean v1 = this.b;
        String v2 = this.c;
        boolean v3 = this.d;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("ChatPageProbe(title=");
        v4_1.append(v0_0);
        v4_1.append(", anchorsVisible=");
        v4_1.append(v1);
        v4_1.append(", rootPackage=");
        v4_1.append(v2);
        v4_1.append(", isGroup=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
