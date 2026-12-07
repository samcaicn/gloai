package com.yunke.home.ui.liveStream.quicklive;
public final class s0$a extends com.yunke.home.ui.liveStream.quicklive.s0 {
    public final String a;
    public final int b;

    public s0$a(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "componentId");
        super(0);
        super.a = p2;
        super.b = p3;
        return;
    }

    public final String a()
    {
        return this.a;
    }

    public final int b()
    {
        return this.b;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.ui.liveStream.quicklive.s0$a)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.home.ui.liveStream.quicklive.s0$a) p5).a)) {
                    if (this.b == ((com.yunke.home.ui.liveStream.quicklive.s0$a) p5).b) {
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

    public int hashCode()
    {
        return ((this.a.hashCode() * 31) + Integer.hashCode(this.b));
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v3_1 = this.b;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("AudioOption(componentId=");
        v1_1.append(v0_0);
        v1_1.append(", duration=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
