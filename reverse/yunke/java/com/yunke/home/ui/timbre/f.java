package com.yunke.home.ui.timbre;
public final class f {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public f()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public f(String p1, String p2, String p3, String p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public synthetic f(String p2, String p3, String p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.home.ui.timbre.f b(com.yunke.home.ui.timbre.f p0, String p1, String p2, String p3, String p4, int p5, Object p6)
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
        return p0.a(p1, p2, p3, p4);
    }

    public final com.yunke.home.ui.timbre.f a(String p1, String p2, String p3, String p4)
    {
        this = new com.yunke.home.ui.timbre.f;
        this(p1, p2, p3, p4);
        return this;
    }

    public final String c()
    {
        return this.b;
    }

    public final String d()
    {
        return this.d;
    }

    public final String e()
    {
        return this.a;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.ui.timbre.f)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.home.ui.timbre.f) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.home.ui.timbre.f) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.home.ui.timbre.f) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.home.ui.timbre.f) p5).d)) {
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

    public final String f()
    {
        return this.c;
    }

    public final com.yunke.api.home.model.PublicVoiceListRequest g()
    {
        return new com.yunke.api.home.model.PublicVoiceListRequest(0, this.a, this.b, this.c, this.d, 1, 0);
    }

    public int hashCode()
    {
        int v0_6;
        int v0_0 = this.a;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        int v2_0;
        int v0_7 = (v0_6 * 31);
        int v2_3 = this.b;
        if (v2_3 != 0) {
            v2_0 = v2_3.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_7 + v2_0) * 31);
        int v2_1 = this.c;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v0_4 = ((v0_2 + v2_2) * 31);
        String v3_1 = this.d;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_4 + v1);
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        String v5_3 = this.d;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("ChooseSpeakerFilterSelection(gender=");
        v3_1.append(v0_0);
        v3_1.append(", age=");
        v3_1.append(v1);
        v3_1.append(", language=");
        v3_1.append(v2);
        v3_1.append(", category=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
