package com.yunke.helper.ui.newMain.aiHosting.model;
public final class MultiOpenAccountUiModel {
    public static final int g;
    private final int a;
    private final String b;
    private final String c;
    private final boolean d;
    private final int e;
    private final boolean f;

    static MultiOpenAccountUiModel()
    {
        return;
    }

    public MultiOpenAccountUiModel(int p2, String p3, String p4, boolean p5, int p6, boolean p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "displayName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "avatarUrl");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel h(com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel p0, int p1, String p2, String p3, boolean p4, int p5, boolean p6, int p7, Object p8)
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

    public final boolean d()
    {
        return this.d;
    }

    public final int e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel)) {
                if (this.a == ((com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel) p5).a) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel) p5).c)) {
                            if (this.d == ((com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel) p5).d) {
                                if (this.e == ((com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel) p5).e) {
                                    if (this.f == ((com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel) p5).f) {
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

    public final com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel g(int p9, String p10, String p11, boolean p12, int p13, boolean p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "displayName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "avatarUrl");
        return new com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel(p9, p10, p11, p12, p13, p14);
    }

    public int hashCode()
    {
        int v0_1 = ((((Integer.hashCode(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode());
        boolean v1_1 = this.d;
        boolean v2 = 1;
        if (v1_1) {
            v1_1 = 1;
        }
        int v0_6 = ((((v0_1 * 31) + v1_1) * 31) + Integer.hashCode(this.e));
        boolean v1_4 = this.f;
        if (!v1_4) {
            v2 = v1_4;
        }
        return ((v0_6 * 31) + v2);
    }

    public final String i()
    {
        return this.c;
    }

    public final String j()
    {
        return this.b;
    }

    public final int k()
    {
        return this.e;
    }

    public final int l()
    {
        return this.a;
    }

    public final boolean m()
    {
        return this.d;
    }

    public final boolean n()
    {
        return this.f;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        boolean v3 = this.d;
        int v4 = this.e;
        boolean v5 = this.f;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("MultiOpenAccountUiModel(id=");
        v6_1.append(v0_0);
        v6_1.append(", displayName=");
        v6_1.append(v1);
        v6_1.append(", avatarUrl=");
        v6_1.append(v2);
        v6_1.append(", selected=");
        v6_1.append(v3);
        v6_1.append(", errorType=");
        v6_1.append(v4);
        v6_1.append(", isPlaceholder=");
        v6_1.append(v5);
        v6_1.append(")");
        return v6_1.toString();
    }
}
