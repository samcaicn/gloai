package com.yunke.helper.ui.newMain.aiHosting.model;
public final class HostingTaskChooseUiModel {
    public static final int g;
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final boolean f;

    static HostingTaskChooseUiModel()
    {
        return;
    }

    public HostingTaskChooseUiModel(String p2, String p3, String p4, String p5, String p6, boolean p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "remark");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "iconUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "taskType");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskChooseUiModel h(com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskChooseUiModel p0, String p1, String p2, String p3, String p4, String p5, boolean p6, int p7, Object p8)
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

    public final String e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskChooseUiModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskChooseUiModel) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskChooseUiModel) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskChooseUiModel) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskChooseUiModel) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskChooseUiModel) p5).e)) {
                                    if (this.f == ((com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskChooseUiModel) p5).f) {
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

    public final boolean f()
    {
        return this.f;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskChooseUiModel g(String p9, String p10, String p11, String p12, String p13, boolean p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "remark");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "iconUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "taskType");
        return new com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskChooseUiModel(p9, p10, p11, p12, p13, p14);
    }

    public int hashCode()
    {
        int v0_6 = ((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode());
        int v1_5 = this.f;
        if (v1_5 != 0) {
            v1_5 = 1;
        }
        return ((v0_6 * 31) + v1_5);
    }

    public final String i()
    {
        return this.d;
    }

    public final String j()
    {
        return this.a;
    }

    public final String k()
    {
        return this.b;
    }

    public final String l()
    {
        return this.c;
    }

    public final boolean m()
    {
        return this.f;
    }

    public final String n()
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
        boolean v5 = this.f;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("HostingTaskChooseUiModel(id=");
        v6_1.append(v0_0);
        v6_1.append(", name=");
        v6_1.append(v1);
        v6_1.append(", remark=");
        v6_1.append(v2);
        v6_1.append(", iconUrl=");
        v6_1.append(v3);
        v6_1.append(", taskType=");
        v6_1.append(v4);
        v6_1.append(", selected=");
        v6_1.append(v5);
        v6_1.append(")");
        return v6_1.toString();
    }
}
