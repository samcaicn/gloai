package com.yunke.common.module;
public final class AppApkConfigModel {
    private int a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private boolean h;
    private com.yunke.common.module.PatchStatus i;

    public AppApkConfigModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        return;
    }

    public AppApkConfigModel(int p2, String p3, String p4, String p5, String p6, String p7, String p8, boolean p9, com.yunke.common.module.PatchStatus p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "appVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "patchVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "patchVersionStr");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "scriptUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "scriptMd5");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "patchStatus");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        this.h = p9;
        this.i = p10;
        return;
    }

    public synthetic AppApkConfigModel(int p2, String p3, String p4, String p5, String p6, String p7, String p8, boolean p9, com.yunke.common.module.PatchStatus p10, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 1) != 0) {
            p2 = 1;
        }
        if ((p11 & 2) != 0) {
            p3 = "";
        }
        if ((p11 & 4) != 0) {
            p4 = "";
        }
        if ((p11 & 8) != 0) {
            p5 = "";
        }
        if ((p11 & 16) != 0) {
            p6 = "";
        }
        if ((p11 & 32) != 0) {
            p7 = "";
        }
        if ((p11 & 64) != 0) {
            p8 = "";
        }
        if ((p11 & 128) != 0) {
            p9 = 0;
        }
        if ((p11 & 256) != 0) {
            p10 = com.yunke.common.module.PatchStatus.a;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public static synthetic com.yunke.common.module.AppApkConfigModel k(com.yunke.common.module.AppApkConfigModel p0, int p1, String p2, String p3, String p4, String p5, String p6, String p7, boolean p8, com.yunke.common.module.PatchStatus p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.f;
        }
        if ((p10 & 64) != 0) {
            p7 = p0.g;
        }
        if ((p10 & 128) != 0) {
            p8 = p0.h;
        }
        if ((p10 & 256) != 0) {
            p9 = p0.i;
        }
        return p0.j(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public final void A(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.g = p2;
        return;
    }

    public final void B(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.f = p2;
        return;
    }

    public final void C(int p1)
    {
        this.a = p1;
        return;
    }

    public final int a()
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
            if ((p5 instanceof com.yunke.common.module.AppApkConfigModel)) {
                if (this.a == ((com.yunke.common.module.AppApkConfigModel) p5).a) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.common.module.AppApkConfigModel) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.common.module.AppApkConfigModel) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.common.module.AppApkConfigModel) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.common.module.AppApkConfigModel) p5).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.common.module.AppApkConfigModel) p5).f)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.common.module.AppApkConfigModel) p5).g)) {
                                            if (this.h == ((com.yunke.common.module.AppApkConfigModel) p5).h) {
                                                if (this.i == ((com.yunke.common.module.AppApkConfigModel) p5).i) {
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

    public final boolean h()
    {
        return this.h;
    }

    public int hashCode()
    {
        int v0_11 = ((((((((((((Integer.hashCode(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode());
        int v1_9 = this.h;
        if (v1_9 != 0) {
            v1_9 = 1;
        }
        return ((((v0_11 * 31) + v1_9) * 31) + this.i.hashCode());
    }

    public final com.yunke.common.module.PatchStatus i()
    {
        return this.i;
    }

    public final com.yunke.common.module.AppApkConfigModel j(int p12, String p13, String p14, String p15, String p16, String p17, String p18, boolean p19, com.yunke.common.module.PatchStatus p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "appVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "patchVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "patchVersionStr");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "scriptUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "scriptMd5");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "patchStatus");
        return new com.yunke.common.module.AppApkConfigModel(p12, p13, p14, p15, p16, p17, p18, p19, p20);
    }

    public final String l()
    {
        return this.c;
    }

    public final String m()
    {
        return this.b;
    }

    public final com.yunke.common.module.PatchStatus n()
    {
        return this.i;
    }

    public final String o()
    {
        return this.d;
    }

    public final String p()
    {
        return this.e;
    }

    public final String q()
    {
        return this.g;
    }

    public final String r()
    {
        return this.f;
    }

    public final int s()
    {
        return this.a;
    }

    public final boolean t()
    {
        return this.h;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("AppApkConfigModel(status=");
        v0_1.append(this.a);
        v0_1.append(", packageName=");
        v0_1.append(this.b);
        v0_1.append(", appVersion=");
        v0_1.append(this.c);
        v0_1.append(", patchVersion=");
        v0_1.append(this.d);
        v0_1.append(", patchVersionStr=");
        v0_1.append(this.e);
        v0_1.append(", scriptUrl=");
        v0_1.append(this.f);
        v0_1.append(", scriptMd5=");
        v0_1.append(this.g);
        v0_1.append(", isLoad=");
        v0_1.append(this.h);
        v0_1.append(", patchStatus=");
        v0_1.append(this.i);
        v0_1.append(41);
        return v0_1.toString();
    }

    public final void u(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.c = p2;
        return;
    }

    public final void v(boolean p1)
    {
        this.h = p1;
        return;
    }

    public final void w(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }

    public final void x(com.yunke.common.module.PatchStatus p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.i = p2;
        return;
    }

    public final void y(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.d = p2;
        return;
    }

    public final void z(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.e = p2;
        return;
    }
}
