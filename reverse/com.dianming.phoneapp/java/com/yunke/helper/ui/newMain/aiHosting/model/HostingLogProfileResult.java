package com.yunke.helper.ui.newMain.aiHosting.model;
public final class HostingLogProfileResult {
    public static final int c;
    private final String a;
    private final String b;

    static HostingLogProfileResult()
    {
        return;
    }

    public HostingLogProfileResult()
    {
        this(0, 0, 3, 0);
        return;
    }

    public HostingLogProfileResult(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        this.a = p2;
        this.b = p3;
        return;
    }

    public synthetic HostingLogProfileResult(String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public static synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfileResult d(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfileResult p0, String p1, String p2, int p3, Object p4)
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

    public final com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfileResult c(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        return new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfileResult(p2, p3);
    }

    public final String e()
    {
        return this.b;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfileResult)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfileResult) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfileResult) p5).b)) {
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

    public int hashCode()
    {
        return ((this.a.hashCode() * 31) + this.b.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("HostingLogProfileResult(title=");
        v2_1.append(v0_0);
        v2_1.append(", content=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
