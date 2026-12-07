package com.yunke.helper.ui.voice;
public final class VoiceListState$Content implements com.yunke.helper.ui.voice.VoiceListState {
    public static final int c = 8;
    private final java.util.List a;
    private final boolean b;

    static VoiceListState$Content()
    {
        return;
    }

    public VoiceListState$Content(java.util.List p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "items");
        this.a = p2;
        this.b = p3;
        return;
    }

    public static synthetic com.yunke.helper.ui.voice.VoiceListState$Content d(com.yunke.helper.ui.voice.VoiceListState$Content p0, java.util.List p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.b;
        }
        return p0.c(p1, p2);
    }

    public final java.util.List a()
    {
        return this.a;
    }

    public final boolean b()
    {
        return this.b;
    }

    public final com.yunke.helper.ui.voice.VoiceListState$Content c(java.util.List p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "items");
        return new com.yunke.helper.ui.voice.VoiceListState$Content(p2, p3);
    }

    public final boolean e()
    {
        return this.b;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.voice.VoiceListState$Content)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.voice.VoiceListState$Content) p5).a)) {
                    if (this.b == ((com.yunke.helper.ui.voice.VoiceListState$Content) p5).b) {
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

    public final java.util.List f()
    {
        return this.a;
    }

    public int hashCode()
    {
        int vtmp1 = this.a.hashCode();
        int v1 = this.b;
        if (v1 != 0) {
            v1 = 1;
        }
        return ((vtmp1 * 31) + v1);
    }

    public String toString()
    {
        String v0_0 = this.a;
        boolean v1 = this.b;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("Content(items=");
        v2_1.append(v0_0);
        v2_1.append(", endReached=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
