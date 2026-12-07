package com.yunke.helper.utils;
public final class FunctionConfigHelper$TaskInfo {
    public static final int g = 8;
    private final int a;
    private final Class b;
    private final boolean c;
    private final boolean d;
    private final int e;
    private final boolean f;

    static FunctionConfigHelper$TaskInfo()
    {
        return;
    }

    public FunctionConfigHelper$TaskInfo()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public FunctionConfigHelper$TaskInfo(int p1, Class p2, boolean p3, boolean p4, int p5, boolean p6)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        return;
    }

    public synthetic FunctionConfigHelper$TaskInfo(int p2, Class p3, boolean p4, boolean p5, int p6, boolean p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 0;
        }
        if ((p8 & 2) != 0) {
            p3 = 0;
        }
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p6 = -1;
        }
        boolean v8_2;
        if ((p8 & 32) == 0) {
            v8_2 = p7;
        } else {
            v8_2 = 0;
        }
        this(p2, p3, p4, p5, p6, v8_2);
        return;
    }

    public static synthetic com.yunke.helper.utils.FunctionConfigHelper$TaskInfo h(com.yunke.helper.utils.FunctionConfigHelper$TaskInfo p0, int p1, Class p2, boolean p3, boolean p4, int p5, boolean p6, int p7, Object p8)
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

    public final Class b()
    {
        return this.b;
    }

    public final boolean c()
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
            if ((p5 instanceof com.yunke.helper.utils.FunctionConfigHelper$TaskInfo)) {
                if (this.a == ((com.yunke.helper.utils.FunctionConfigHelper$TaskInfo) p5).a) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.utils.FunctionConfigHelper$TaskInfo) p5).b)) {
                        if (this.c == ((com.yunke.helper.utils.FunctionConfigHelper$TaskInfo) p5).c) {
                            if (this.d == ((com.yunke.helper.utils.FunctionConfigHelper$TaskInfo) p5).d) {
                                if (this.e == ((com.yunke.helper.utils.FunctionConfigHelper$TaskInfo) p5).e) {
                                    if (this.f == ((com.yunke.helper.utils.FunctionConfigHelper$TaskInfo) p5).f) {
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

    public final com.yunke.helper.utils.FunctionConfigHelper$TaskInfo g(int p8, Class p9, boolean p10, boolean p11, int p12, boolean p13)
    {
        return new com.yunke.helper.utils.FunctionConfigHelper$TaskInfo(p8, p9, p10, p11, p12, p13);
    }

    public int hashCode()
    {
        boolean v1_6;
        int v0_9 = (Integer.hashCode(this.a) * 31);
        boolean v1_5 = this.b;
        if (v1_5) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        boolean v1_0 = this.c;
        boolean v2 = 1;
        if (v1_0) {
            v1_0 = 1;
        }
        boolean v1_1 = this.d;
        if (v1_1) {
            v1_1 = 1;
        }
        int v0_7 = (((((((v0_9 + v1_6) * 31) + v1_0) * 31) + v1_1) * 31) + Integer.hashCode(this.e));
        boolean v1_4 = this.f;
        if (!v1_4) {
            v2 = v1_4;
        }
        return ((v0_7 * 31) + v2);
    }

    public final Class i()
    {
        return this.b;
    }

    public final int j()
    {
        return this.a;
    }

    public final boolean k()
    {
        return this.c;
    }

    public final int l()
    {
        return this.e;
    }

    public final boolean m()
    {
        return this.f;
    }

    public final boolean n()
    {
        return this.d;
    }

    public String toString()
    {
        String v0_0 = this.a;
        Class v1 = this.b;
        boolean v2 = this.c;
        boolean v3 = this.d;
        int v4 = this.e;
        boolean v5 = this.f;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("TaskInfo(iconId=");
        v6_1.append(v0_0);
        v6_1.append(", activityClass=");
        v6_1.append(v1);
        v6_1.append(", istoNewPage=");
        v6_1.append(v2);
        v6_1.append(", isCheckVip=");
        v6_1.append(v3);
        v6_1.append(", isCheckQY=");
        v6_1.append(v4);
        v6_1.append(", isCheckSVip=");
        v6_1.append(v5);
        v6_1.append(")");
        return v6_1.toString();
    }
}
