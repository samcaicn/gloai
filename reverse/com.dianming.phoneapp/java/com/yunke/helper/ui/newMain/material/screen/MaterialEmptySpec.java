package com.yunke.helper.ui.newMain.material.screen;
final class MaterialEmptySpec {
    private final String a;
    private final String b;
    private final String c;
    private final boolean d;

    public MaterialEmptySpec(String p2, String p3, String p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "main");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        return;
    }

    public synthetic MaterialEmptySpec(String p2, String p3, String p4, boolean p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 1;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec f(com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec p0, String p1, String p2, String p3, boolean p4, int p5, Object p6)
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
        return p0.e(p1, p2, p3, p4);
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

    public final boolean d()
    {
        return this.d;
    }

    public final com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec e(String p2, String p3, String p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "main");
        return new com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec) p5).c)) {
                            if (this.d == ((com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec) p5).d) {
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

    public final String g()
    {
        return this.a;
    }

    public final String h()
    {
        return this.c;
    }

    public int hashCode()
    {
        int v1_3;
        int v0_7 = (this.a.hashCode() * 31);
        int v1_2 = this.b;
        int v2 = 0;
        if (v1_2 != 0) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        int v0_2 = ((v0_7 + v1_3) * 31);
        int v1_0 = this.c;
        if (v1_0 != 0) {
            v2 = v1_0.hashCode();
        }
        int v1_1 = this.d;
        if (v1_1 != 0) {
            v1_1 = 1;
        }
        return (((v0_2 + v2) * 31) + v1_1);
    }

    public final boolean i()
    {
        return this.d;
    }

    public final String j()
    {
        return this.b;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        boolean v3 = this.d;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("MaterialEmptySpec(main=");
        v4_1.append(v0_0);
        v4_1.append(", sub=");
        v4_1.append(v1);
        v4_1.append(", outletText=");
        v4_1.append(v2);
        v4_1.append(", showIcon=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
