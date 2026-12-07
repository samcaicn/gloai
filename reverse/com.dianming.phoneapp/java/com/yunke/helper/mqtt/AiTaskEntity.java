package com.yunke.helper.mqtt;
public final class AiTaskEntity {
    public static final int l = 8;
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;
    private final String h;
    private final String i;
    private String j;
    private int k;

    static AiTaskEntity()
    {
        return;
    }

    public AiTaskEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
        return;
    }

    public AiTaskEntity(String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "taskType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "remark");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "startTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "endTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "createTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "pushType");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        this.h = p9;
        this.i = p10;
        this.j = p11;
        this.k = p12;
        return;
    }

    public synthetic AiTaskEntity(String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, int p12, int p13, kotlin.jvm.internal.DefaultConstructorMarker p14)
    {
        if ((p13 & 1) != 0) {
            p2 = "";
        }
        if ((p13 & 2) != 0) {
            p3 = "";
        }
        if ((p13 & 4) != 0) {
            p4 = "";
        }
        if ((p13 & 8) != 0) {
            p5 = "";
        }
        if ((p13 & 16) != 0) {
            p6 = "";
        }
        if ((p13 & 32) != 0) {
            p7 = "";
        }
        if ((p13 & 64) != 0) {
            p8 = "";
        }
        if ((p13 & 128) != 0) {
            p9 = "";
        }
        if ((p13 & 256) != 0) {
            p10 = "";
        }
        if ((p13 & 512) != 0) {
            p11 = "";
        }
        if ((p13 & 1024) != 0) {
            p12 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
        return;
    }

    public static synthetic com.yunke.helper.mqtt.AiTaskEntity m(com.yunke.helper.mqtt.AiTaskEntity p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, int p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p12 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p12 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p12 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p12 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p12 & 32) != 0) {
            p6 = p0.f;
        }
        if ((p12 & 64) != 0) {
            p7 = p0.g;
        }
        if ((p12 & 128) != 0) {
            p8 = p0.h;
        }
        if ((p12 & 256) != 0) {
            p9 = p0.i;
        }
        if ((p12 & 512) != 0) {
            p10 = p0.j;
        }
        if ((p12 & 1024) != 0) {
            p11 = p0.k;
        }
        return p0.l(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public final void A(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.j = p2;
        return;
    }

    public final void B(int p1)
    {
        this.k = p1;
        return;
    }

    public final String a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.j;
    }

    public final int c()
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

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.mqtt.AiTaskEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.mqtt.AiTaskEntity) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.mqtt.AiTaskEntity) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.mqtt.AiTaskEntity) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.mqtt.AiTaskEntity) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.mqtt.AiTaskEntity) p5).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.mqtt.AiTaskEntity) p5).f)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.mqtt.AiTaskEntity) p5).g)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, ((com.yunke.helper.mqtt.AiTaskEntity) p5).h)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.i, ((com.yunke.helper.mqtt.AiTaskEntity) p5).i)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.j, ((com.yunke.helper.mqtt.AiTaskEntity) p5).j)) {
                                                        if (this.k == ((com.yunke.helper.mqtt.AiTaskEntity) p5).k) {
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

    public final String f()
    {
        return this.d;
    }

    public final String g()
    {
        return this.e;
    }

    public final String h()
    {
        return this.f;
    }

    public int hashCode()
    {
        return ((((((((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode()) * 31) + this.j.hashCode()) * 31) + Integer.hashCode(this.k));
    }

    public final String i()
    {
        return this.g;
    }

    public final String j()
    {
        return this.h;
    }

    public final String k()
    {
        return this.i;
    }

    public final com.yunke.helper.mqtt.AiTaskEntity l(String p14, String p15, String p16, String p17, String p18, String p19, String p20, String p21, String p22, String p23, int p24)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "taskName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "taskType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "remark");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "startTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "endTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "createTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "pushType");
        return new com.yunke.helper.mqtt.AiTaskEntity(p14, p15, p16, p17, p18, p19, p20, p21, p22, p23, p24);
    }

    public final String n()
    {
        return this.f;
    }

    public final String o()
    {
        return this.i;
    }

    public final String p()
    {
        return this.h;
    }

    public final String q()
    {
        if (this.e.length() != 0) {
            boolean v0_6 = this.e.toLowerCase(java.util.Locale.ROOT);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            if ((!kotlin.text.StringsKt.endsWith$default(v0_6, ".png", 0, 2, 0)) && ((!kotlin.text.StringsKt.endsWith$default(v0_6, ".jpg", 0, 2, 0)) && ((!kotlin.text.StringsKt.endsWith$default(v0_6, ".jpeg", 0, 2, 0)) && ((!kotlin.text.StringsKt.endsWith$default(v0_6, ".gif", 0, 2, 0)) && ((!kotlin.text.StringsKt.endsWith$default(v0_6, ".webp", 0, 2, 0)) && (!kotlin.text.StringsKt.endsWith$default(v0_6, ".bmp", 0, 2, 0))))))) {
                if ((!kotlin.text.StringsKt.endsWith$default(v0_6, ".mp4", 0, 2, 0)) && ((!kotlin.text.StringsKt.endsWith$default(v0_6, ".avi", 0, 2, 0)) && ((!kotlin.text.StringsKt.endsWith$default(v0_6, ".mov", 0, 2, 0)) && ((!kotlin.text.StringsKt.endsWith$default(v0_6, ".mkv", 0, 2, 0)) && ((!kotlin.text.StringsKt.endsWith$default(v0_6, ".flv", 0, 2, 0)) && (!kotlin.text.StringsKt.endsWith$default(v0_6, ".wmv", 0, 2, 0))))))) {
                    return "none";
                } else {
                    return "video";
                }
            } else {
                return "image";
            }
        } else {
            return "none";
        }
    }

    public final String r()
    {
        return this.j;
    }

    public final String s()
    {
        return this.e;
    }

    public final int t()
    {
        return this.k;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        String v3 = this.d;
        String v4 = this.e;
        String v5 = this.f;
        String v6 = this.g;
        String v7 = this.h;
        String v8 = this.i;
        String v9 = this.j;
        int v10 = this.k;
        StringBuilder v11_1 = new StringBuilder();
        v11_1.append("AiTaskEntity(taskKey=");
        v11_1.append(v0_0);
        v11_1.append(", taskName=");
        v11_1.append(v1);
        v11_1.append(", userId=");
        v11_1.append(v2);
        v11_1.append(", taskType=");
        v11_1.append(v3);
        v11_1.append(", remark=");
        v11_1.append(v4);
        v11_1.append(", content=");
        v11_1.append(v5);
        v11_1.append(", startTime=");
        v11_1.append(v6);
        v11_1.append(", endTime=");
        v11_1.append(v7);
        v11_1.append(", createTime=");
        v11_1.append(v8);
        v11_1.append(", pushType=");
        v11_1.append(v9);
        v11_1.append(", retryCount=");
        v11_1.append(v10);
        v11_1.append(")");
        return v11_1.toString();
    }

    public final String u()
    {
        return this.g;
    }

    public final String v()
    {
        return this.a;
    }

    public final String w()
    {
        return this.b;
    }

    public final String x()
    {
        return this.d;
    }

    public final String y()
    {
        return this.c;
    }

    public final boolean z()
    {
        if ((this.a.length() <= 0) || ((this.c.length() <= 0) || ((this.d.length() <= 0) || ((this.g.length() <= 0) || ((this.h.length() <= 0) || (this.i.length() <= 0)))))) {
            return 0;
        } else {
            return 1;
        }
    }
}
