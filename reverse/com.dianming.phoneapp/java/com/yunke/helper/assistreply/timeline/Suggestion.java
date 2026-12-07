package com.yunke.helper.assistreply.timeline;
public final class Suggestion {
    public static final int l;
    private final String a;
    private final String b;
    private final String c;
    private final com.yunke.helper.assistreply.aggregate.TriggerSource d;
    private final java.util.List e;
    private final boolean f;
    private final boolean g;
    private final String h;
    private final long i;
    private final com.yunke.helper.assistreply.timeline.SuggestionStatus j;
    private final java.util.List k;

    static Suggestion()
    {
        return;
    }

    public Suggestion(String p2, String p3, String p4, com.yunke.helper.assistreply.aggregate.TriggerSource p5, java.util.List p6, boolean p7, boolean p8, String p9, long p10, com.yunke.helper.assistreply.timeline.SuggestionStatus p12, java.util.List p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "sessionId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "conversationTitle");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "source");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "basisMessages");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "status");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "matchRows");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        this.h = p9;
        this.i = p10;
        this.j = p12;
        this.k = p13;
        return;
    }

    public synthetic Suggestion(String p15, String p16, String p17, com.yunke.helper.assistreply.aggregate.TriggerSource p18, java.util.List p19, boolean p20, boolean p21, String p22, long p23, com.yunke.helper.assistreply.timeline.SuggestionStatus p25, java.util.List p26, int p27, kotlin.jvm.internal.DefaultConstructorMarker p28)
    {
        java.util.List v13;
        if ((p27 & 1024) == 0) {
            v13 = p26;
        } else {
            v13 = kotlin.collections.CollectionsKt.emptyList();
        }
        this(p15, p16, p17, p18, p19, p20, p21, p22, p23, p25, v13);
        return;
    }

    public static synthetic com.yunke.helper.assistreply.timeline.Suggestion m(com.yunke.helper.assistreply.timeline.Suggestion p0, String p1, String p2, String p3, com.yunke.helper.assistreply.aggregate.TriggerSource p4, java.util.List p5, boolean p6, boolean p7, String p8, long p9, com.yunke.helper.assistreply.timeline.SuggestionStatus p11, java.util.List p12, int p13, Object p14)
    {
        if ((p13 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p13 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p13 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p13 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p13 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p13 & 32) != 0) {
            p6 = p0.f;
        }
        if ((p13 & 64) != 0) {
            p7 = p0.g;
        }
        if ((p13 & 128) != 0) {
            p8 = p0.h;
        }
        if ((p13 & 256) != 0) {
            p9 = p0.i;
        }
        if ((p13 & 512) != 0) {
            p11 = p0.j;
        }
        if ((p13 & 1024) != 0) {
            p12 = p0.k;
        }
        return p0.l(p1, p2, p3, p4, p5, p6, p7, p8, p9, p11, p12);
    }

    public final String a()
    {
        return this.a;
    }

    public final com.yunke.helper.assistreply.timeline.SuggestionStatus b()
    {
        return this.j;
    }

    public final java.util.List c()
    {
        return this.k;
    }

    public final String d()
    {
        return this.b;
    }

    public final String e()
    {
        return this.c;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.helper.assistreply.timeline.Suggestion)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.assistreply.timeline.Suggestion) p8).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.assistreply.timeline.Suggestion) p8).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.assistreply.timeline.Suggestion) p8).c)) {
                            if (this.d == ((com.yunke.helper.assistreply.timeline.Suggestion) p8).d) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.assistreply.timeline.Suggestion) p8).e)) {
                                    if (this.f == ((com.yunke.helper.assistreply.timeline.Suggestion) p8).f) {
                                        if (this.g == ((com.yunke.helper.assistreply.timeline.Suggestion) p8).g) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, ((com.yunke.helper.assistreply.timeline.Suggestion) p8).h)) {
                                                if (this.i == ((com.yunke.helper.assistreply.timeline.Suggestion) p8).i) {
                                                    if (this.j == ((com.yunke.helper.assistreply.timeline.Suggestion) p8).j) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.k, ((com.yunke.helper.assistreply.timeline.Suggestion) p8).k)) {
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
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final com.yunke.helper.assistreply.aggregate.TriggerSource f()
    {
        return this.d;
    }

    public final java.util.List g()
    {
        return this.e;
    }

    public final boolean h()
    {
        return this.f;
    }

    public int hashCode()
    {
        int v0_6 = ((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode());
        int v1_5 = this.f;
        boolean v2 = 1;
        if (v1_5 != 0) {
            v1_5 = 1;
        }
        int v1_6 = this.g;
        if (v1_6 == 0) {
            v2 = v1_6;
        }
        return ((((((((((((v0_6 * 31) + v1_5) * 31) + v2) * 31) + this.h.hashCode()) * 31) + Long.hashCode(this.i)) * 31) + this.j.hashCode()) * 31) + this.k.hashCode());
    }

    public final boolean i()
    {
        return this.g;
    }

    public final String j()
    {
        return this.h;
    }

    public final long k()
    {
        return this.i;
    }

    public final com.yunke.helper.assistreply.timeline.Suggestion l(String p15, String p16, String p17, com.yunke.helper.assistreply.aggregate.TriggerSource p18, java.util.List p19, boolean p20, boolean p21, String p22, long p23, com.yunke.helper.assistreply.timeline.SuggestionStatus p25, java.util.List p26)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "sessionId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "conversationTitle");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "source");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "basisMessages");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "status");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "matchRows");
        return new com.yunke.helper.assistreply.timeline.Suggestion(p15, p16, p17, p18, p19, p20, p21, p22, p23, p25, p26);
    }

    public final boolean n()
    {
        return this.f;
    }

    public final java.util.List o()
    {
        return this.e;
    }

    public final String p()
    {
        return this.h;
    }

    public final String q()
    {
        return this.c;
    }

    public final long r()
    {
        return this.i;
    }

    public final boolean s()
    {
        return this.g;
    }

    public final String t()
    {
        return this.a;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        com.yunke.helper.assistreply.aggregate.TriggerSource v3 = this.d;
        java.util.List v4 = this.e;
        boolean v5 = this.f;
        boolean v6 = this.g;
        String v7 = this.h;
        long v8 = this.i;
        com.yunke.helper.assistreply.timeline.SuggestionStatus v10 = this.j;
        java.util.List v11 = this.k;
        StringBuilder v12_1 = new StringBuilder();
        v12_1.append("Suggestion(id=");
        v12_1.append(v0_0);
        v12_1.append(", sessionId=");
        v12_1.append(v1);
        v12_1.append(", conversationTitle=");
        v12_1.append(v2);
        v12_1.append(", source=");
        v12_1.append(v3);
        v12_1.append(", basisMessages=");
        v12_1.append(v4);
        v12_1.append(", basisIsMulti=");
        v12_1.append(v5);
        v12_1.append(", forced=");
        v12_1.append(v6);
        v12_1.append(", content=");
        v12_1.append(v7);
        v12_1.append(", createdAt=");
        v12_1.append(v8);
        v12_1.append(", status=");
        v12_1.append(v10);
        v12_1.append(", matchRows=");
        v12_1.append(v11);
        v12_1.append(")");
        return v12_1.toString();
    }

    public final java.util.List u()
    {
        return this.k;
    }

    public final String v()
    {
        return this.b;
    }

    public final com.yunke.helper.assistreply.aggregate.TriggerSource w()
    {
        return this.d;
    }

    public final com.yunke.helper.assistreply.timeline.SuggestionStatus x()
    {
        return this.j;
    }
}
