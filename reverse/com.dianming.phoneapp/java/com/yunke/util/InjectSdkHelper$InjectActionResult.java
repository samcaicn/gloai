package com.yunke.util;
public final class InjectSdkHelper$InjectActionResult {
    private final int a;
    private final boolean b;
    private final String c;
    private final String d;

    public InjectSdkHelper$InjectActionResult(int p2, boolean p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "message");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        return;
    }

    public static synthetic com.yunke.util.InjectSdkHelper$InjectActionResult f(com.yunke.util.InjectSdkHelper$InjectActionResult p0, int p1, boolean p2, String p3, String p4, int p5, Object p6)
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

    public final int a()
    {
        return this.a;
    }

    public final boolean b()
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

    public final com.yunke.util.InjectSdkHelper$InjectActionResult e(int p2, boolean p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "message");
        return new com.yunke.util.InjectSdkHelper$InjectActionResult(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.util.InjectSdkHelper$InjectActionResult)) {
                if (this.a == ((com.yunke.util.InjectSdkHelper$InjectActionResult) p5).a) {
                    if (this.b == ((com.yunke.util.InjectSdkHelper$InjectActionResult) p5).b) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.util.InjectSdkHelper$InjectActionResult) p5).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.util.InjectSdkHelper$InjectActionResult) p5).d)) {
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

    public final int g()
    {
        return this.a;
    }

    public final String h()
    {
        return this.c;
    }

    public int hashCode()
    {
        int vtmp1 = Integer.hashCode(this.a);
        int v1_3 = this.b;
        if (v1_3 != 0) {
            v1_3 = 1;
        }
        int v1_2;
        int v0_2 = (((((vtmp1 * 31) + v1_3) * 31) + this.c.hashCode()) * 31);
        int v1_1 = this.d;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (v0_2 + v1_2);
    }

    public final String i()
    {
        return this.d;
    }

    public final boolean j()
    {
        return this.b;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("InjectActionResult(actionType=");
        v0_1.append(this.a);
        v0_1.append(", success=");
        v0_1.append(this.b);
        v0_1.append(", message=");
        v0_1.append(this.c);
        v0_1.append(", packageName=");
        v0_1.append(this.d);
        v0_1.append(41);
        return v0_1.toString();
    }
}
