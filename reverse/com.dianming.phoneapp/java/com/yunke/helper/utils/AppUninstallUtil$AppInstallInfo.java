package com.yunke.helper.utils;
public final class AppUninstallUtil$AppInstallInfo {
    public static final int d;
    private final String a;
    private final long b;
    private final String c;

    static AppUninstallUtil$AppInstallInfo()
    {
        return;
    }

    public AppUninstallUtil$AppInstallInfo(String p2, long p3, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "appName");
        this.a = p2;
        this.b = p3;
        this.c = p5;
        return;
    }

    public static synthetic com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo e(com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo p0, String p1, long p2, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p5 & 4) != 0) {
            p4 = p0.c;
        }
        return p0.d(p1, p2, p4);
    }

    public final String a()
    {
        return this.a;
    }

    public final long b()
    {
        return this.b;
    }

    public final String c()
    {
        return this.c;
    }

    public final com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo d(String p2, long p3, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "appName");
        return new com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo(p2, p3, p5);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo) p8).a)) {
                    if (this.b == ((com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo) p8).b) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo) p8).c)) {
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
            return 1;
        }
    }

    public final String f()
    {
        return this.c;
    }

    public final long g()
    {
        return this.b;
    }

    public final String h()
    {
        return this.a;
    }

    public int hashCode()
    {
        return ((((this.a.hashCode() * 31) + Long.hashCode(this.b)) * 31) + this.c.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.a;
        long v1 = this.b;
        String v3 = this.c;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("AppInstallInfo(packageName=");
        v4_1.append(v0_0);
        v4_1.append(", installTime=");
        v4_1.append(v1);
        v4_1.append(", appName=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
