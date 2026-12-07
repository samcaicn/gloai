package com.yunke.helper.accessibility.screenstate;
public final class ScreenStateEvent$Changed extends com.yunke.helper.accessibility.screenstate.ScreenStateEvent {
    public static final int d;
    private final String b;
    private final String c;

    static ScreenStateEvent$Changed()
    {
        return;
    }

    public ScreenStateEvent$Changed(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "packageName");
        super(0);
        super.b = p2;
        super.c = p3;
        return;
    }

    public static synthetic com.yunke.helper.accessibility.screenstate.ScreenStateEvent$Changed d(com.yunke.helper.accessibility.screenstate.ScreenStateEvent$Changed p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.b;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.c;
        }
        return p0.c(p1, p2);
    }

    public final String a()
    {
        return this.b;
    }

    public final String b()
    {
        return this.c;
    }

    public final com.yunke.helper.accessibility.screenstate.ScreenStateEvent$Changed c(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "packageName");
        return new com.yunke.helper.accessibility.screenstate.ScreenStateEvent$Changed(p2, p3);
    }

    public final String e()
    {
        return this.c;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.accessibility.screenstate.ScreenStateEvent$Changed)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.accessibility.screenstate.ScreenStateEvent$Changed) p5).b)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.accessibility.screenstate.ScreenStateEvent$Changed) p5).c)) {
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
        return this.b;
    }

    public int hashCode()
    {
        int v1_1;
        int v0_2 = (this.b.hashCode() * 31);
        int v1_0 = this.c;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        return (v0_2 + v1_1);
    }

    public String toString()
    {
        String v0_0 = this.b;
        String v1 = this.c;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("Changed(packageName=");
        v2_1.append(v0_0);
        v2_1.append(", className=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
