package com.yunke.helper.service;
public final class AppInstanceInfo {
    public static final int f;
    private final String a;
    private final int b;
    private final String c;
    private final boolean d;
    private final String e;

    static AppInstanceInfo()
    {
        return;
    }

    public AppInstanceInfo(String p2, int p3, String p4, boolean p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "userHandle");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "instanceIdentifier");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        return;
    }

    public static synthetic com.yunke.helper.service.AppInstanceInfo g(com.yunke.helper.service.AppInstanceInfo p0, String p1, int p2, String p3, boolean p4, String p5, int p6, Object p7)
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

    public final String c()
    {
        return this.c;
    }

    public final boolean d()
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
            if ((p5 instanceof com.yunke.helper.service.AppInstanceInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.service.AppInstanceInfo) p5).a)) {
                    if (this.b == ((com.yunke.helper.service.AppInstanceInfo) p5).b) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.service.AppInstanceInfo) p5).c)) {
                            if (this.d == ((com.yunke.helper.service.AppInstanceInfo) p5).d) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.service.AppInstanceInfo) p5).e)) {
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

    public final com.yunke.helper.service.AppInstanceInfo f(String p8, int p9, String p10, boolean p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "userHandle");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "instanceIdentifier");
        return new com.yunke.helper.service.AppInstanceInfo(p8, p9, p10, p11, p12);
    }

    public final String h()
    {
        return this.e;
    }

    public int hashCode()
    {
        int v0_1 = ((((this.a.hashCode() * 31) + Integer.hashCode(this.b)) * 31) + this.c.hashCode());
        int v1_1 = this.d;
        if (v1_1 != 0) {
            v1_1 = 1;
        }
        return ((((v0_1 * 31) + v1_1) * 31) + this.e.hashCode());
    }

    public final String i()
    {
        return this.a;
    }

    public final String j()
    {
        return this.c;
    }

    public final int k()
    {
        return this.b;
    }

    public final boolean l()
    {
        return this.d;
    }

    public String toString()
    {
        String v0_0 = this.a;
        int v1 = this.b;
        String v2 = this.c;
        boolean v3 = this.d;
        String v4 = this.e;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("AppInstanceInfo(packageName=");
        v5_1.append(v0_0);
        v5_1.append(", userId=");
        v5_1.append(v1);
        v5_1.append(", userHandle=");
        v5_1.append(v2);
        v5_1.append(", isMainApp=");
        v5_1.append(v3);
        v5_1.append(", instanceIdentifier=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}
