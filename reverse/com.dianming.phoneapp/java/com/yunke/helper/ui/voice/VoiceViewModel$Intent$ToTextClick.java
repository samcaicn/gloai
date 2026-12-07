package com.yunke.helper.ui.voice;
public final class VoiceViewModel$Intent$ToTextClick implements com.yunke.helper.ui.voice.VoiceViewModel$Intent {
    public static final int c;
    private final com.yunke.helper.ui.voice.VoiceTab a;
    private final com.yunke.helper.ui.voice.VoiceUiModel b;

    static VoiceViewModel$Intent$ToTextClick()
    {
        return;
    }

    public VoiceViewModel$Intent$ToTextClick(com.yunke.helper.ui.voice.VoiceTab p2, com.yunke.helper.ui.voice.VoiceUiModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tab");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        this.a = p2;
        this.b = p3;
        return;
    }

    public static synthetic com.yunke.helper.ui.voice.VoiceViewModel$Intent$ToTextClick d(com.yunke.helper.ui.voice.VoiceViewModel$Intent$ToTextClick p0, com.yunke.helper.ui.voice.VoiceTab p1, com.yunke.helper.ui.voice.VoiceUiModel p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.b;
        }
        return p0.c(p1, p2);
    }

    public final com.yunke.helper.ui.voice.VoiceTab a()
    {
        return this.a;
    }

    public final com.yunke.helper.ui.voice.VoiceUiModel b()
    {
        return this.b;
    }

    public final com.yunke.helper.ui.voice.VoiceViewModel$Intent$ToTextClick c(com.yunke.helper.ui.voice.VoiceTab p2, com.yunke.helper.ui.voice.VoiceUiModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tab");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        return new com.yunke.helper.ui.voice.VoiceViewModel$Intent$ToTextClick(p2, p3);
    }

    public final com.yunke.helper.ui.voice.VoiceUiModel e()
    {
        return this.b;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.voice.VoiceViewModel$Intent$ToTextClick)) {
                if (this.a == ((com.yunke.helper.ui.voice.VoiceViewModel$Intent$ToTextClick) p5).a) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.voice.VoiceViewModel$Intent$ToTextClick) p5).b)) {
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

    public final com.yunke.helper.ui.voice.VoiceTab f()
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
        com.yunke.helper.ui.voice.VoiceUiModel v1 = this.b;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("ToTextClick(tab=");
        v2_1.append(v0_0);
        v2_1.append(", item=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
