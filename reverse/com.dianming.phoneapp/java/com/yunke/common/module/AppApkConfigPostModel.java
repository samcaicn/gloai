package com.yunke.common.module;
public final class AppApkConfigPostModel {
    private String a;
    private String b;

    public AppApkConfigPostModel()
    {
        this(0, 0, 3, 0);
        return;
    }

    public AppApkConfigPostModel(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "appVersion");
        this.a = p2;
        this.b = p3;
        return;
    }

    public synthetic AppApkConfigPostModel(String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = "";
        }
        if ((p4 & 2) != 0) {
            p3 = "";
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.common.module.AppApkConfigPostModel d(com.yunke.common.module.AppApkConfigPostModel p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.b;
        }
        return p0.c(p1, p2);
    }

    public final String a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.b;
    }

    public final com.yunke.common.module.AppApkConfigPostModel c(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "appVersion");
        return new com.yunke.common.module.AppApkConfigPostModel(p2, p3);
    }

    public final String e()
    {
        return this.b;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.module.AppApkConfigPostModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.common.module.AppApkConfigPostModel) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.common.module.AppApkConfigPostModel) p5).b)) {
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
            return 1;
        }
    }

    public final String f()
    {
        return this.a;
    }

    public final void g(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }

    public final void h(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.a = p2;
        return;
    }

    public int hashCode()
    {
        return ((this.a.hashCode() * 31) + this.b.hashCode());
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("AppApkConfigPostModel(packageName=");
        v0_1.append(this.a);
        v0_1.append(", appVersion=");
        v0_1.append(this.b);
        v0_1.append(41);
        return v0_1.toString();
    }
}
