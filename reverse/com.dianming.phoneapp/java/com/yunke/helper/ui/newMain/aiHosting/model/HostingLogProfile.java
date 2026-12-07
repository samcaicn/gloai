package com.yunke.helper.ui.newMain.aiHosting.model;
public final class HostingLogProfile {
    public static final int g;
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final java.util.List e;
    private final String f;

    static HostingLogProfile()
    {
        return;
    }

    public HostingLogProfile()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public HostingLogProfile(String p2, String p3, String p4, String p5, java.util.List p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "nickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "area");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "countText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "results");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "customerId");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        return;
    }

    public synthetic HostingLogProfile(String p2, String p3, String p4, String p5, java.util.List p6, String p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = "";
        }
        if ((p8 & 2) != 0) {
            p3 = "";
        }
        if ((p8 & 4) != 0) {
            p4 = "";
        }
        if ((p8 & 8) != 0) {
            p5 = "";
        }
        if ((p8 & 16) != 0) {
            p6 = kotlin.collections.CollectionsKt.emptyList();
        }
        String v8_2;
        if ((p8 & 32) == 0) {
            v8_2 = p7;
        } else {
            v8_2 = "";
        }
        this(p2, p3, p4, p5, p6, v8_2);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfile h(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfile p0, String p1, String p2, String p3, String p4, java.util.List p5, String p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.f;
        }
        return p0.g(p1, p2, p3, p4, p5, p6);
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

    public final java.util.List e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfile)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfile) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfile) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfile) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfile) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfile) p5).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfile) p5).f)) {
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

    public final String f()
    {
        return this.f;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfile g(String p9, String p10, String p11, String p12, java.util.List p13, String p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "nickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "area");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "countText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "results");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "customerId");
        return new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfile(p9, p10, p11, p12, p13, p14);
    }

    public int hashCode()
    {
        return ((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode());
    }

    public final String i()
    {
        return this.b;
    }

    public final String j()
    {
        return this.c;
    }

    public final String k()
    {
        return this.f;
    }

    public final String l()
    {
        return this.d;
    }

    public final String m()
    {
        return this.a;
    }

    public final java.util.List n()
    {
        return this.e;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        String v3 = this.d;
        java.util.List v4 = this.e;
        String v5 = this.f;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("HostingLogProfile(nickName=");
        v6_1.append(v0_0);
        v6_1.append(", area=");
        v6_1.append(v1);
        v6_1.append(", countText=");
        v6_1.append(v2);
        v6_1.append(", label=");
        v6_1.append(v3);
        v6_1.append(", results=");
        v6_1.append(v4);
        v6_1.append(", customerId=");
        v6_1.append(v5);
        v6_1.append(")");
        return v6_1.toString();
    }
}
