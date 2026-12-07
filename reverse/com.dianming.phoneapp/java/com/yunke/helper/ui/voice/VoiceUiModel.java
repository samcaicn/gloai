package com.yunke.helper.ui.voice;
public final class VoiceUiModel {
    public static final com.yunke.helper.ui.voice.VoiceUiModel$Companion k;
    public static final int l;
    private final String a;
    private final String b;
    private final String c;
    private final boolean d;
    private final int e;
    private final String f;
    private final String g;
    private final boolean h;
    private final String i;
    private final boolean j;

    static VoiceUiModel()
    {
        com.yunke.helper.ui.voice.VoiceUiModel.k = new com.yunke.helper.ui.voice.VoiceUiModel$Companion(0);
        return;
    }

    public VoiceUiModel(String p2, String p3, String p4, boolean p5, int p6, String p7, String p8, boolean p9, String p10, boolean p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "voiceType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "voiceTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "remark");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "voicePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "voiceText");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        this.h = p9;
        this.i = p10;
        this.j = p11;
        return;
    }

    public synthetic VoiceUiModel(String p13, String p14, String p15, boolean p16, int p17, String p18, String p19, boolean p20, String p21, boolean p22, int p23, kotlin.jvm.internal.DefaultConstructorMarker p24)
    {
        boolean v11;
        if ((p23 & 512) == 0) {
            v11 = p22;
        } else {
            v11 = kotlin.jvm.internal.Intrinsics.areEqual(p14, "2");
        }
        this(p13, p14, p15, p16, p17, p18, p19, p20, p21, v11);
        return;
    }

    public static synthetic com.yunke.helper.ui.voice.VoiceUiModel l(com.yunke.helper.ui.voice.VoiceUiModel p0, String p1, String p2, String p3, boolean p4, int p5, String p6, String p7, boolean p8, String p9, boolean p10, int p11, Object p12)
    {
        if ((p11 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p11 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p11 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p11 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p11 & 16) != 0) {
            p5 = p0.e;
        }
        if ((p11 & 32) != 0) {
            p6 = p0.f;
        }
        if ((p11 & 64) != 0) {
            p7 = p0.g;
        }
        if ((p11 & 128) != 0) {
            p8 = p0.h;
        }
        if ((p11 & 256) != 0) {
            p9 = p0.i;
        }
        if ((p11 & 512) != 0) {
            p10 = p0.j;
        }
        return p0.k(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
    }

    public final String a()
    {
        return this.a;
    }

    public final boolean b()
    {
        return this.j;
    }

    public final String c()
    {
        return this.b;
    }

    public final String d()
    {
        return this.c;
    }

    public final boolean e()
    {
        return this.d;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.ui.voice.VoiceUiModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.voice.VoiceUiModel) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.ui.voice.VoiceUiModel) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.ui.voice.VoiceUiModel) p5).c)) {
                            if (this.d == ((com.yunke.helper.ui.voice.VoiceUiModel) p5).d) {
                                if (this.e == ((com.yunke.helper.ui.voice.VoiceUiModel) p5).e) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.helper.ui.voice.VoiceUiModel) p5).f)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.helper.ui.voice.VoiceUiModel) p5).g)) {
                                            if (this.h == ((com.yunke.helper.ui.voice.VoiceUiModel) p5).h) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.i, ((com.yunke.helper.ui.voice.VoiceUiModel) p5).i)) {
                                                    if (this.j == ((com.yunke.helper.ui.voice.VoiceUiModel) p5).j) {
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

    public final int f()
    {
        return this.e;
    }

    public final String g()
    {
        return this.f;
    }

    public final String h()
    {
        return this.g;
    }

    public int hashCode()
    {
        int v0_1 = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode());
        boolean v1_1 = this.d;
        boolean v2 = 1;
        if (v1_1) {
            v1_1 = 1;
        }
        int v0_11 = ((((((((v0_1 * 31) + v1_1) * 31) + Integer.hashCode(this.e)) * 31) + this.f.hashCode()) * 31) + this.g.hashCode());
        boolean v1_8 = this.h;
        if (v1_8) {
            v1_8 = 1;
        }
        int v0_15 = ((((v0_11 * 31) + v1_8) * 31) + this.i.hashCode());
        boolean v1_12 = this.j;
        if (!v1_12) {
            v2 = v1_12;
        }
        return ((v0_15 * 31) + v2);
    }

    public final boolean i()
    {
        return this.h;
    }

    public final String j()
    {
        return this.i;
    }

    public final com.yunke.helper.ui.voice.VoiceUiModel k(String p13, String p14, String p15, boolean p16, int p17, String p18, String p19, boolean p20, String p21, boolean p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "voiceType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "voiceTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "remark");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "voicePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "voiceText");
        return new com.yunke.helper.ui.voice.VoiceUiModel(p13, p14, p15, p16, p17, p18, p19, p20, p21, p22);
    }

    public final String m()
    {
        return this.a;
    }

    public final String n()
    {
        return this.f;
    }

    public final boolean o()
    {
        return this.d;
    }

    public final int p()
    {
        return this.e;
    }

    public final String q()
    {
        return this.g;
    }

    public final String r()
    {
        return this.i;
    }

    public final String s()
    {
        return this.c;
    }

    public final String t()
    {
        return this.b;
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        String v2 = this.c;
        boolean v3 = this.d;
        int v4 = this.e;
        String v5 = this.f;
        String v6 = this.g;
        boolean v7 = this.h;
        String v8 = this.i;
        boolean v9 = this.j;
        StringBuilder v10_1 = new StringBuilder();
        v10_1.append("VoiceUiModel(id=");
        v10_1.append(v0_0);
        v10_1.append(", voiceType=");
        v10_1.append(v1);
        v10_1.append(", voiceTime=");
        v10_1.append(v2);
        v10_1.append(", showDateHeader=");
        v10_1.append(v3);
        v10_1.append(", voiceLength=");
        v10_1.append(v4);
        v10_1.append(", remark=");
        v10_1.append(v5);
        v10_1.append(", voicePath=");
        v10_1.append(v6);
        v10_1.append(", isCollected=");
        v10_1.append(v7);
        v10_1.append(", voiceText=");
        v10_1.append(v8);
        v10_1.append(", isWeChatVoice=");
        v10_1.append(v9);
        v10_1.append(")");
        return v10_1.toString();
    }

    public final boolean u()
    {
        return this.h;
    }

    public final boolean v()
    {
        return this.j;
    }
}
