package com.yunke.helper.ui.newMain.model;
public final class HomeOverview {
    public static final int c;
    private final com.yunke.helper.ui.newMain.model.HomePendingStats a;
    private final com.yunke.helper.ui.newMain.model.HomeResultStats b;

    static HomeOverview()
    {
        return;
    }

    public HomeOverview(com.yunke.helper.ui.newMain.model.HomePendingStats p2, com.yunke.helper.ui.newMain.model.HomeResultStats p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "pending");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "results");
        this.a = p2;
        this.b = p3;
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.model.HomeOverview d(com.yunke.helper.ui.newMain.model.HomeOverview p0, com.yunke.helper.ui.newMain.model.HomePendingStats p1, com.yunke.helper.ui.newMain.model.HomeResultStats p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.b;
        }
        return p0.c(p1, p2);
    }

    public final com.yunke.helper.ui.newMain.model.HomePendingStats a()
    {
        return this.a;
    }

    public final com.yunke.helper.ui.newMain.model.HomeResultStats b()
    {
        return this.b;
    }

    public final com.yunke.helper.ui.newMain.model.HomeOverview c(com.yunke.helper.ui.newMain.model.HomePendingStats p2, com.yunke.helper.ui.newMain.model.HomeResultStats p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "pending");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "results");
        return new com.yunke.helper.ui.newMain.model.HomeOverview(p2, p3);
    }

    public final com.yunke.helper.ui.newMain.model.HomePendingStats e()
    {
        return this.a;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.model.HomeOverview)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.model.HomeOverview) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.model.HomeOverview) p5).b)) {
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

    public final com.yunke.helper.ui.newMain.model.HomeResultStats f()
    {
        return this.b;
    }

    public int hashCode()
    {
        return ((this.a.hashCode() * 31) + this.b.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.a;
        com.yunke.helper.ui.newMain.model.HomeResultStats v1 = this.b;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("HomeOverview(pending=");
        v2_1.append(v0_0);
        v2_1.append(", results=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
