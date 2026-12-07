package com.yunke.helper.ui.newMain.model;
public final class CusUiModel {
    public static final int i;
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;
    private final com.yunke.helper.ui.newMain.model.CusTag h;

    static CusUiModel()
    {
        return;
    }

    public CusUiModel(String p2, String p3, String p4, String p5, String p6, String p7, String p8, com.yunke.helper.ui.newMain.model.CusTag p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "cusWxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "avatarChar");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "wxAlias");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "timeLineText");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        this.h = p9;
        return;
    }

    public synthetic CusUiModel(String p10, String p11, String p12, String p13, String p14, String p15, String p16, com.yunke.helper.ui.newMain.model.CusTag p17, int p18, kotlin.jvm.internal.DefaultConstructorMarker p19)
    {
        if ((p18 & 8) != 0) {
            p13 = 0;
        }
        this(p10, p11, p12, p13, p14, p15, p16, p17);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.model.CusUiModel j(com.yunke.helper.ui.newMain.model.CusUiModel p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, com.yunke.helper.ui.newMain.model.CusTag p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.f;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.g;
        }
        if ((p9 & 128) != 0) {
            p8 = p0.h;
        }
        return p0.i(p1, p2, p3, p4, p5, p6, p7, p8);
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
            if ((p5 instanceof com.yunke.helper.ui.newMain.model.CusUiModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.model.CusUiModel) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.model.CusUiModel) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.newMain.model.CusUiModel) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.newMain.model.CusUiModel) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.newMain.model.CusUiModel) p5).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.ui.newMain.model.CusUiModel) p5).f)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.ui.newMain.model.CusUiModel) p5).g)) {
                                            if (this.h == ((com.yunke.helper.ui.newMain.model.CusUiModel) p5).h) {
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

    public final String f()
    {
        return this.f;
    }

    public final String g()
    {
        return this.g;
    }

    public final com.yunke.helper.ui.newMain.model.CusTag h()
    {
        return this.h;
    }

    public int hashCode()
    {
        com.yunke.helper.ui.newMain.model.CusTag v1_2;
        int v0_2 = (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31);
        com.yunke.helper.ui.newMain.model.CusTag v1_1 = this.d;
        int v2 = 0;
        if (v1_1 != null) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        com.yunke.helper.ui.newMain.model.CusTag v1_8;
        int v0_10 = ((((((v0_2 + v1_2) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31);
        com.yunke.helper.ui.newMain.model.CusTag v1_7 = this.g;
        if (v1_7 != null) {
            v1_8 = v1_7.hashCode();
        } else {
            v1_8 = 0;
        }
        int v0_12 = ((v0_10 + v1_8) * 31);
        com.yunke.helper.ui.newMain.model.CusTag v1_9 = this.h;
        if (v1_9 != null) {
            v2 = v1_9.hashCode();
        }
        return (v0_12 + v2);
    }

    public final com.yunke.helper.ui.newMain.model.CusUiModel i(String p11, String p12, String p13, String p14, String p15, String p16, String p17, com.yunke.helper.ui.newMain.model.CusTag p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "cusWxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "avatarChar");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "wxAlias");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "timeLineText");
        return new com.yunke.helper.ui.newMain.model.CusUiModel(p11, p12, p13, p14, p15, p16, p17, p18);
    }

    public final String k()
    {
        return this.c;
    }

    public final String l()
    {
        return this.d;
    }

    public final String m()
    {
        return this.a;
    }

    public final String n()
    {
        return this.g;
    }

    public final String o()
    {
        return this.b;
    }

    public final com.yunke.helper.ui.newMain.model.CusTag p()
    {
        return this.h;
    }

    public final String q()
    {
        return this.f;
    }

    public final String r()
    {
        return this.e;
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
        com.yunke.helper.ui.newMain.model.CusTag v7 = this.h;
        StringBuilder v8_1 = new StringBuilder();
        v8_1.append("CusUiModel(cusWxId=");
        v8_1.append(v0_0);
        v8_1.append(", name=");
        v8_1.append(v1);
        v8_1.append(", avatarChar=");
        v8_1.append(v2);
        v8_1.append(", avatarUrl=");
        v8_1.append(v3);
        v8_1.append(", wxAlias=");
        v8_1.append(v4);
        v8_1.append(", timeLineText=");
        v8_1.append(v5);
        v8_1.append(", greetingText=");
        v8_1.append(v6);
        v8_1.append(", tag=");
        v8_1.append(v7);
        v8_1.append(")");
        return v8_1.toString();
    }
}
