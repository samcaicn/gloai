package com.yunke.helper.utils;
public final class AppUninstallUtil$UninstallResult {
    public static final int e;
    private final boolean a;
    private final String b;
    private final int c;
    private final int d;

    static AppUninstallUtil$UninstallResult()
    {
        return;
    }

    public AppUninstallUtil$UninstallResult(boolean p2, String p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        return;
    }

    public synthetic AppUninstallUtil$UninstallResult(boolean p2, String p3, int p4, int p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.helper.utils.AppUninstallUtil$UninstallResult f(com.yunke.helper.utils.AppUninstallUtil$UninstallResult p0, boolean p1, String p2, int p3, int p4, int p5, Object p6)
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

    public final boolean a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.b;
    }

    public final int c()
    {
        return this.c;
    }

    public final int d()
    {
        return this.d;
    }

    public final com.yunke.helper.utils.AppUninstallUtil$UninstallResult e(boolean p2, String p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        return new com.yunke.helper.utils.AppUninstallUtil$UninstallResult(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.utils.AppUninstallUtil$UninstallResult)) {
                if (this.a == ((com.yunke.helper.utils.AppUninstallUtil$UninstallResult) p5).a) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.utils.AppUninstallUtil$UninstallResult) p5).b)) {
                        if (this.c == ((com.yunke.helper.utils.AppUninstallUtil$UninstallResult) p5).c) {
                            if (this.d == ((com.yunke.helper.utils.AppUninstallUtil$UninstallResult) p5).d) {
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
        return this.d;
    }

    public final String h()
    {
        return this.b;
    }

    public int hashCode()
    {
        int v0_0 = this.a;
        if (v0_0 != 0) {
            v0_0 = 1;
        }
        return ((((((v0_0 * 31) + this.b.hashCode()) * 31) + Integer.hashCode(this.c)) * 31) + Integer.hashCode(this.d));
    }

    public final boolean i()
    {
        return this.a;
    }

    public final int j()
    {
        return this.c;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        int v2 = this.c;
        int v3 = this.d;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("UninstallResult(success=");
        v4_1.append(v0_0);
        v4_1.append(", message=");
        v4_1.append(v1);
        v4_1.append(", successCount=");
        v4_1.append(v2);
        v4_1.append(", failCount=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
