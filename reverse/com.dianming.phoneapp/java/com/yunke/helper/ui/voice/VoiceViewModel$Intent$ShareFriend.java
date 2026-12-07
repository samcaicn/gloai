package com.yunke.helper.ui.voice;
public final class VoiceViewModel$Intent$ShareFriend implements com.yunke.helper.ui.voice.VoiceViewModel$Intent {
    public static final int b;
    private final com.yunke.helper.ui.voice.VoiceUiModel a;

    static VoiceViewModel$Intent$ShareFriend()
    {
        return;
    }

    public VoiceViewModel$Intent$ShareFriend(com.yunke.helper.ui.voice.VoiceUiModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "item");
        this.a = p2;
        return;
    }

    public static synthetic com.yunke.helper.ui.voice.VoiceViewModel$Intent$ShareFriend c(com.yunke.helper.ui.voice.VoiceViewModel$Intent$ShareFriend p0, com.yunke.helper.ui.voice.VoiceUiModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.a;
        }
        return p0.b(p1);
    }

    public final com.yunke.helper.ui.voice.VoiceUiModel a()
    {
        return this.a;
    }

    public final com.yunke.helper.ui.voice.VoiceViewModel$Intent$ShareFriend b(com.yunke.helper.ui.voice.VoiceUiModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "item");
        return new com.yunke.helper.ui.voice.VoiceViewModel$Intent$ShareFriend(p2);
    }

    public final com.yunke.helper.ui.voice.VoiceUiModel d()
    {
        return this.a;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.helper.ui.voice.VoiceViewModel$Intent$ShareFriend)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.voice.VoiceViewModel$Intent$ShareFriend) p4).a)) {
                    return 1;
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
        return this.a.hashCode();
    }

    public String toString()
    {
        String v0_0 = this.a;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("ShareFriend(item=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
