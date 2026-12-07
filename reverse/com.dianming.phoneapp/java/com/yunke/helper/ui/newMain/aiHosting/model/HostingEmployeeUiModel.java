package com.yunke.helper.ui.newMain.aiHosting.model;
public final class HostingEmployeeUiModel {
    public static final int h;
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final int f;
    private final boolean g;

    static HostingEmployeeUiModel()
    {
        return;
    }

    public HostingEmployeeUiModel(String p2, String p3, String p4, String p5, String p6, int p7, boolean p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "desc");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "avatarUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "robotType");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel i(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel p0, String p1, String p2, String p3, String p4, String p5, int p6, boolean p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.f;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.g;
        }
        return p0.h(p1, p2, p3, p4, p5, p6, p7);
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
            if ((p5 instanceof com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel) p5).e)) {
                                    if (this.f == ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel) p5).f) {
                                        if (this.g == ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel) p5).g) {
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
            return 1;
        }
    }

    public final int f()
    {
        return this.f;
    }

    public final boolean g()
    {
        return this.g;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel h(String p10, String p11, String p12, String p13, String p14, int p15, boolean p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "desc");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "avatarUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "robotType");
        return new com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel(p10, p11, p12, p13, p14, p15, p16);
    }

    public int hashCode()
    {
        int v0_8 = ((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + Integer.hashCode(this.f));
        int v1_7 = this.g;
        if (v1_7 != 0) {
            v1_7 = 1;
        }
        return ((v0_8 * 31) + v1_7);
    }

    public final String j()
    {
        return this.d;
    }

    public final String k()
    {
        return this.c;
    }

    public final String l()
    {
        return this.b;
    }

    public final int m()
    {
        return this.f;
    }

    public final String n()
    {
        return this.a;
    }

    public final String o()
    {
        return this.e;
    }

    public final boolean p()
    {
        return this.g;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        String v3 = this.d;
        String v4 = this.e;
        int v5 = this.f;
        boolean v6 = this.g;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("HostingEmployeeUiModel(robotId=");
        v7_1.append(v0_0);
        v7_1.append(", name=");
        v7_1.append(v1);
        v7_1.append(", desc=");
        v7_1.append(v2);
        v7_1.append(", avatarUrl=");
        v7_1.append(v3);
        v7_1.append(", robotType=");
        v7_1.append(v4);
        v7_1.append(", ownerType=");
        v7_1.append(v5);
        v7_1.append(", using=");
        v7_1.append(v6);
        v7_1.append(")");
        return v7_1.toString();
    }
}
