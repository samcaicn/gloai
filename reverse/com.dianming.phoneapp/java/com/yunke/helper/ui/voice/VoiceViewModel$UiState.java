package com.yunke.helper.ui.voice;
public final class VoiceViewModel$UiState {
    public static final int f;
    private final com.yunke.helper.ui.voice.VoiceListState a;
    private final com.yunke.helper.ui.voice.VoiceListState b;
    private final String c;
    private final boolean d;
    private final boolean e;

    static VoiceViewModel$UiState()
    {
        return;
    }

    public VoiceViewModel$UiState()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public VoiceViewModel$UiState(com.yunke.helper.ui.voice.VoiceListState p2, com.yunke.helper.ui.voice.VoiceListState p3, String p4, boolean p5, boolean p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "myVoice");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "collectVoice");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        return;
    }

    public synthetic VoiceViewModel$UiState(com.yunke.helper.ui.voice.VoiceListState p2, com.yunke.helper.ui.voice.VoiceListState p3, String p4, boolean p5, boolean p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = com.yunke.helper.ui.voice.VoiceListState$Loading.a;
        }
        if ((p7 & 2) != 0) {
            p3 = com.yunke.helper.ui.voice.VoiceListState$Loading.a;
        }
        if ((p7 & 4) != 0) {
            p4 = 0;
        }
        if ((p7 & 8) != 0) {
            p5 = 0;
        }
        com.yunke.helper.ui.voice.VoiceListState$Loading v6_1;
        com.yunke.helper.ui.voice.VoiceViewModel$UiState v3_1;
        int v8_1;
        com.yunke.helper.ui.voice.VoiceListState$Loading v4_1;
        com.yunke.helper.ui.voice.VoiceListState$Loading v7_2;
        com.yunke.helper.ui.voice.VoiceViewModel$UiState v5_1;
        if ((p7 & 16) == 0) {
            v8_1 = p6;
            v7_2 = p5;
            v5_1 = p3;
            v6_1 = p4;
            v3_1 = this;
            v4_1 = p2;
        } else {
            v8_1 = 0;
            v6_1 = p4;
            v7_2 = p5;
            v4_1 = p2;
            v5_1 = p3;
            v3_1 = this;
        }
        v3_1(v4_1, v5_1, v6_1, v7_2, v8_1);
        return;
    }

    public static synthetic com.yunke.helper.ui.voice.VoiceViewModel$UiState g(com.yunke.helper.ui.voice.VoiceViewModel$UiState p0, com.yunke.helper.ui.voice.VoiceListState p1, com.yunke.helper.ui.voice.VoiceListState p2, String p3, boolean p4, boolean p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.e;
        }
        return p0.f(p1, p2, p3, p4, p5);
    }

    public final com.yunke.helper.ui.voice.VoiceListState a()
    {
        return this.a;
    }

    public final com.yunke.helper.ui.voice.VoiceListState b()
    {
        return this.b;
    }

    public final String c()
    {
        return this.c;
    }

    public final boolean d()
    {
        return this.d;
    }

    public final boolean e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.voice.VoiceViewModel$UiState)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.voice.VoiceViewModel$UiState) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.voice.VoiceViewModel$UiState) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.voice.VoiceViewModel$UiState) p5).c)) {
                            if (this.d == ((com.yunke.helper.ui.voice.VoiceViewModel$UiState) p5).d) {
                                if (this.e == ((com.yunke.helper.ui.voice.VoiceViewModel$UiState) p5).e) {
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
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final com.yunke.helper.ui.voice.VoiceViewModel$UiState f(com.yunke.helper.ui.voice.VoiceListState p8, com.yunke.helper.ui.voice.VoiceListState p9, String p10, boolean p11, boolean p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "myVoice");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "collectVoice");
        return new com.yunke.helper.ui.voice.VoiceViewModel$UiState(p8, p9, p10, p11, p12);
    }

    public final com.yunke.helper.ui.voice.VoiceListState h()
    {
        return this.b;
    }

    public int hashCode()
    {
        boolean v1_0;
        int v0_9 = (((this.a.hashCode() * 31) + this.b.hashCode()) * 31);
        boolean v1_5 = this.c;
        if (v1_5) {
            v1_0 = v1_5.hashCode();
        } else {
            v1_0 = 0;
        }
        boolean v1_1 = this.d;
        boolean v2 = 1;
        if (v1_1) {
            v1_1 = 1;
        }
        boolean v1_2 = this.e;
        if (!v1_2) {
            v2 = v1_2;
        }
        return (((((v0_9 + v1_0) * 31) + v1_1) * 31) + v2);
    }

    public final boolean i()
    {
        return this.e;
    }

    public final com.yunke.helper.ui.voice.VoiceListState j()
    {
        return this.a;
    }

    public final String k()
    {
        return this.c;
    }

    public final boolean l()
    {
        return this.d;
    }

    public String toString()
    {
        String v0_0 = this.a;
        com.yunke.helper.ui.voice.VoiceListState v1 = this.b;
        String v2 = this.c;
        boolean v3 = this.d;
        boolean v4 = this.e;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("UiState(myVoice=");
        v5_1.append(v0_0);
        v5_1.append(", collectVoice=");
        v5_1.append(v1);
        v5_1.append(", playingId=");
        v5_1.append(v2);
        v5_1.append(", refreshing=");
        v5_1.append(v3);
        v5_1.append(", loadingMore=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}
