package com.yunke.home.ui.liveStream.quicklive;
public final class x0 {
    public final String a;
    public final String b;
    public final int c;

    public x0(String p2, String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "componentId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "layerName");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public final String a()
    {
        return this.a;
    }

    public final int b()
    {
        return this.c;
    }

    public final String c()
    {
        return this.b;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.ui.liveStream.quicklive.x0)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.home.ui.liveStream.quicklive.x0) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.home.ui.liveStream.quicklive.x0) p5).b)) {
                        if (this.c == ((com.yunke.home.ui.liveStream.quicklive.x0) p5).c) {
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

    public int hashCode()
    {
        return ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + Integer.hashCode(this.c));
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v4_3 = this.c;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("VideoLayerInfo(componentId=");
        v2_1.append(v0_0);
        v2_1.append(", layerName=");
        v2_1.append(v1);
        v2_1.append(", duration=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
