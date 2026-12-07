package com.yunke.helper.utils;
public final class FunctionConfigHelper$IntegrationConfig {
    public static final int g = 8;
    private final String a;
    private final int b;
    private final int c;
    private final Class d;
    private final java.util.List e;
    private final java.util.Map f;

    static FunctionConfigHelper$IntegrationConfig()
    {
        return;
    }

    public FunctionConfigHelper$IntegrationConfig(String p2, int p3, int p4, Class p5, java.util.List p6, java.util.Map p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "fragmentClass");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "taskIds");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "tabItemTemplates");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        return;
    }

    public static synthetic com.yunke.helper.utils.FunctionConfigHelper$IntegrationConfig h(com.yunke.helper.utils.FunctionConfigHelper$IntegrationConfig p0, String p1, int p2, int p3, Class p4, java.util.List p5, java.util.Map p6, int p7, Object p8)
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

    public final java.util.List e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.utils.FunctionConfigHelper$IntegrationConfig)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.utils.FunctionConfigHelper$IntegrationConfig) p5).a)) {
                    if (this.b == ((com.yunke.helper.utils.FunctionConfigHelper$IntegrationConfig) p5).b) {
                        if (this.c == ((com.yunke.helper.utils.FunctionConfigHelper$IntegrationConfig) p5).c) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.helper.utils.FunctionConfigHelper$IntegrationConfig) p5).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.utils.FunctionConfigHelper$IntegrationConfig) p5).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.utils.FunctionConfigHelper$IntegrationConfig) p5).f)) {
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

    public final java.util.Map f()
    {
        return this.f;
    }

    public final com.yunke.helper.utils.FunctionConfigHelper$IntegrationConfig g(String p9, int p10, int p11, Class p12, java.util.List p13, java.util.Map p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "fragmentClass");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "taskIds");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "tabItemTemplates");
        return new com.yunke.helper.utils.FunctionConfigHelper$IntegrationConfig(p9, p10, p11, p12, p13, p14);
    }

    public int hashCode()
    {
        return ((((((((((this.a.hashCode() * 31) + Integer.hashCode(this.b)) * 31) + Integer.hashCode(this.c)) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode());
    }

    public final Class i()
    {
        return this.d;
    }

    public final int j()
    {
        return this.b;
    }

    public final String k()
    {
        return this.a;
    }

    public final java.util.Map l()
    {
        return this.f;
    }

    public final java.util.List m()
    {
        return this.e;
    }

    public final int n()
    {
        return this.c;
    }

    public String toString()
    {
        String v0_0 = this.a;
        int v1 = this.b;
        int v2 = this.c;
        Class v3 = this.d;
        java.util.List v4 = this.e;
        java.util.Map v5 = this.f;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("IntegrationConfig(name=");
        v6_1.append(v0_0);
        v6_1.append(", iconId=");
        v6_1.append(v1);
        v6_1.append(", topIconId=");
        v6_1.append(v2);
        v6_1.append(", fragmentClass=");
        v6_1.append(v3);
        v6_1.append(", taskIds=");
        v6_1.append(v4);
        v6_1.append(", tabItemTemplates=");
        v6_1.append(v5);
        v6_1.append(")");
        return v6_1.toString();
    }
}
