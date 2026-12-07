package com.yunke.helper.ui.newMain.model;
public final class CommonFunctionItem {
    public static final int f;
    private final String a;
    private final int b;
    private final int c;
    private final Class d;
    private final boolean e;

    static CommonFunctionItem()
    {
        return;
    }

    public CommonFunctionItem(String p2, int p3, int p4, Class p5, boolean p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "aClass");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        return;
    }

    public synthetic CommonFunctionItem(String p7, int p8, int p9, Class p10, boolean p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 16) != 0) {
            p11 = 0;
        }
        this(p7, p8, p9, p10, p11);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.model.CommonFunctionItem g(com.yunke.helper.ui.newMain.model.CommonFunctionItem p0, String p1, int p2, int p3, Class p4, boolean p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.e;
        }
        return p0.f(p1, p2, p3, p4, p5);
    }

    public final String a()
    {
        return this.a;
    }

    public final int b()
    {
        return this.b;
    }

    public final int c()
    {
        return this.c;
    }

    public final Class d()
    {
        return this.d;
    }

    public final boolean e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.model.CommonFunctionItem)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.model.CommonFunctionItem) p5).a)) {
                    if (this.b == ((com.yunke.helper.ui.newMain.model.CommonFunctionItem) p5).b) {
                        if (this.c == ((com.yunke.helper.ui.newMain.model.CommonFunctionItem) p5).c) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.ui.newMain.model.CommonFunctionItem) p5).d)) {
                                if (this.e == ((com.yunke.helper.ui.newMain.model.CommonFunctionItem) p5).e) {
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
            return 1;
        }
    }

    public final com.yunke.helper.ui.newMain.model.CommonFunctionItem f(String p8, int p9, int p10, Class p11, boolean p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "aClass");
        return new com.yunke.helper.ui.newMain.model.CommonFunctionItem(p8, p9, p10, p11, p12);
    }

    public final Class h()
    {
        return this.d;
    }

    public int hashCode()
    {
        int v0_3 = ((((((this.a.hashCode() * 31) + Integer.hashCode(this.b)) * 31) + Integer.hashCode(this.c)) * 31) + this.d.hashCode());
        int v1_3 = this.e;
        if (v1_3 != 0) {
            v1_3 = 1;
        }
        return ((v0_3 * 31) + v1_3);
    }

    public final int i()
    {
        return this.b;
    }

    public final String j()
    {
        return this.a;
    }

    public final boolean k()
    {
        return this.e;
    }

    public final int l()
    {
        return this.c;
    }

    public String toString()
    {
        String v0_0 = this.a;
        int v1 = this.b;
        int v2 = this.c;
        Class v3 = this.d;
        boolean v4 = this.e;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("CommonFunctionItem(name=");
        v5_1.append(v0_0);
        v5_1.append(", iconRes=");
        v5_1.append(v1);
        v5_1.append(", taskId=");
        v5_1.append(v2);
        v5_1.append(", aClass=");
        v5_1.append(v3);
        v5_1.append(", pinned=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}
