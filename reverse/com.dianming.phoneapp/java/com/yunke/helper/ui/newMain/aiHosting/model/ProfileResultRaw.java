package com.yunke.helper.ui.newMain.aiHosting.model;
final class ProfileResultRaw {
    private final String a;
    private final java.util.List b;

    public ProfileResultRaw()
    {
        this(0, 0, 3, 0);
        return;
    }

    public ProfileResultRaw(String p1, java.util.List p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public synthetic ProfileResultRaw(String p2, java.util.List p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = 0;
        }
        if ((p4 & 2) != 0) {
            p3 = 0;
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.aiHosting.model.ProfileResultRaw d(com.yunke.helper.ui.newMain.aiHosting.model.ProfileResultRaw p0, String p1, java.util.List p2, int p3, Object p4)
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

    public final java.util.List b()
    {
        return this.b;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.model.ProfileResultRaw c(String p2, java.util.List p3)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.model.ProfileResultRaw(p2, p3);
    }

    public final java.util.List e()
    {
        return this.b;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.newMain.aiHosting.model.ProfileResultRaw)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.aiHosting.model.ProfileResultRaw) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.newMain.aiHosting.model.ProfileResultRaw) p5).b)) {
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
        int v0_2;
        int v0_0 = this.a;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        java.util.List v2 = this.b;
        if (v2 != null) {
            v1 = v2.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        String v0_0 = this.a;
        java.util.List v1 = this.b;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("ProfileResultRaw(title=");
        v2_1.append(v0_0);
        v2_1.append(", content=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
